package com.example.performance.service;

import com.example.performance.api.dto.AggregationSpec;
import com.example.performance.api.dto.OrderBySpec;
import com.example.performance.api.dto.QueryRequest;
import com.example.performance.filter.FilterParser;
import com.example.performance.jooq.TrainTable;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jooq.Condition;
import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.SelectQuery;
import org.jooq.SortField;
import org.jooq.conf.ParamType;
import org.jooq.impl.DSL;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import tools.jackson.databind.JsonNode;

@Service
public class QueryService {
	private final DSLContext dsl;
	private final FilterParser filterParser;
	private final Scheduler blockingScheduler;
	private final DatabaseClient databaseClient;

	public QueryService(
		DSLContext dsl,
		FilterParser filterParser,
		Scheduler blockingScheduler,
		DatabaseClient databaseClient
	) {
		this.dsl = dsl;
		this.filterParser = filterParser;
		this.blockingScheduler = blockingScheduler;
		this.databaseClient = databaseClient;
	}

	public Mono<List<Map<String, Object>>> query(QueryRequest request) {
		return Mono.fromCallable(() -> {
			SelectQuery<?> query = buildQuery(request);
			return query.fetchMaps();
		}).subscribeOn(blockingScheduler);
	}

	public Mono<List<Map<String, Object>>> queryR2dbc(QueryRequest request) {
		return Mono.defer(() -> {
			SelectQuery<?> query = buildQuery(request);
			String sql = query.getSQL(ParamType.INDEXED);
			List<Object> bindValues = query.getBindValues();
			DatabaseClient.GenericExecuteSpec spec = databaseClient.sql(sql);
			for (int i = 0; i < bindValues.size(); i++) {
				Object value = bindValues.get(i);
				if (value == null) {
					spec = spec.bindNull(i, Object.class);
				} else {
					spec = spec.bind(i, value);
				}
			}
			return spec
				.map((row, metadata) -> {
					Map<String, Object> result = new LinkedHashMap<>();
					for (String column : metadata.getColumnNames()) {
						result.put(column, row.get(column));
					}
					return result;
				})
				.all()
				.collectList();
		});
	}

	private SelectQuery<?> buildQuery(QueryRequest request) {
		int limit = request.getLimit() == null ? 1000 : request.getLimit();
		int offset = request.getOffset() == null ? 0 : request.getOffset();
		List<String> ids = resolveIds(request);
		if (ids.isEmpty() && limit > 1000) {
			limit = 1000;
		}

		Condition condition = mandatoryCondition(request, ids);
		JsonNode filters = request.getFilters();
		if (filters != null && !filters.isNull()) {
			condition = condition.and(filterParser.parse(filters));
		}

		List<Field<?>> selectFields = new ArrayList<>();
		Map<String, Field<?>> selectableFields = new HashMap<>();
		Set<String> selectedNames = new HashSet<>();

		List<Field<?>> groupFields = resolveFields(request.getGroupBy());
		List<Field<?>> aggregationFields = resolveAggregations(request.getAggregations());

		if (!aggregationFields.isEmpty()) {
			addFields(selectFields, selectedNames, groupFields, selectableFields);
			addFields(selectFields, selectedNames, aggregationFields, selectableFields);
		} else {
			List<Field<?>> selected = resolveFields(request.getSelect());
			if (selected.isEmpty()) {
				if (!groupFields.isEmpty()) {
					selected = new ArrayList<>(groupFields);
				} else {
					selected = new ArrayList<>(TrainTable.ALL_FIELDS);
				}
			}
			addFields(selectFields, selectedNames, selected, selectableFields);
			if (!groupFields.isEmpty()) {
				addFields(selectFields, selectedNames, groupFields, selectableFields);
			}
		}

		if (selectFields.isEmpty()) {
			throw new IllegalArgumentException("no fields selected");
		}

		SelectQuery<?> query = dsl.selectQuery();
		query.addSelect(selectFields);
		query.addFrom(TrainTable.TRAIN);
		query.addConditions(condition);

		if (!groupFields.isEmpty()) {
			query.addGroupBy(groupFields);
		}

		SortField<?> orderBy = resolveOrderBy(request.getOrderBy(), selectableFields);
		if (orderBy != null) {
			query.addOrderBy(orderBy);
		} else {
			query.addOrderBy(TrainTable.YR_SOLD.desc(), TrainTable.MO_SOLD.desc());
		}

		query.addLimit(limit);
		query.addOffset(offset);
		return query;
	}

	private Condition mandatoryCondition(QueryRequest request, List<String> ids) {
		OffsetDateTime start = request.getDateRange().getStart();
		OffsetDateTime end = request.getDateRange().getEnd();
		if (start.isAfter(end)) {
			throw new IllegalArgumentException("dateRange.start must be before dateRange.end");
		}

		int startKey = toMonthKey(YearMonth.from(start));
		int endExclusiveKey = toExclusiveEndKey(end);
		Field<Integer> monthKey = TrainTable.YR_SOLD.mul(DSL.val(100)).add(TrainTable.MO_SOLD).cast(Integer.class);

		Condition timeCondition = monthKey.ge(DSL.val(startKey)).and(monthKey.lt(DSL.val(endExclusiveKey)));
		if (ids.isEmpty()) {
			return timeCondition;
		}
		return timeCondition.and(buildIdCondition(ids));
	}

	private List<String> resolveIds(QueryRequest request) {
		List<String> ids = request.getIds();
		if (ids != null && !ids.isEmpty()) {
			List<String> normalized = new ArrayList<>();
			for (String id : ids) {
				if (id == null || id.isBlank()) {
					throw new IllegalArgumentException("ids cannot contain blank values");
				}
				normalized.add(id);
			}
			return normalized;
		}
		String id = request.getId();
		if (id == null || id.isBlank()) {
			return List.of();
		}
		return List.of(id);
	}

	private Condition buildIdCondition(List<String> ids) {
		Condition combined = null;
		for (String id : ids) {
			Condition next = TrainTable.ID.eq(DSL.val(id, TrainTable.ID.getDataType()));
			combined = combined == null ? next : combined.or(next);
		}
		return combined == null ? DSL.noCondition() : combined;
	}

	private int toExclusiveEndKey(OffsetDateTime end) {
		YearMonth endMonth = YearMonth.from(end);
		boolean isStartOfMonth = end.getDayOfMonth() == 1 && end.toLocalTime().equals(LocalTime.MIDNIGHT);
		YearMonth exclusive = isStartOfMonth ? endMonth : endMonth.plusMonths(1);
		return toMonthKey(exclusive);
	}

	private int toMonthKey(YearMonth yearMonth) {
		return (yearMonth.getYear() * 100) + yearMonth.getMonthValue();
	}

	private List<Field<?>> resolveFields(List<String> names) {
		List<Field<?>> fields = new ArrayList<>();
		if (names == null || names.isEmpty()) {
			return fields;
		}
		for (String name : names) {
			Field<?> field = resolveField(name);
			fields.add(field);
		}
		return fields;
	}

	private List<Field<?>> resolveAggregations(List<AggregationSpec> aggregations) {
		List<Field<?>> fields = new ArrayList<>();
		if (aggregations == null || aggregations.isEmpty()) {
			return fields;
		}
		for (AggregationSpec spec : aggregations) {
			Field<?> aggregation = buildAggregationField(spec);
			fields.add(aggregation);
		}
		return fields;
	}

	private Field<?> buildAggregationField(AggregationSpec spec) {
		if (spec == null || spec.getOp() == null || spec.getOp().isBlank()) {
			throw new IllegalArgumentException("aggregation op is required");
		}
		String op = spec.getOp().toLowerCase();
		String alias = spec.getAlias();
		Field<?> field = spec.getField() == null || spec.getField().isBlank() ? null : resolveField(spec.getField());
		Field<?> aggregation = switch (op) {
			case "count" -> field == null ? DSL.count() : DSL.count(field);
			case "sum" -> DSL.sum(requireNumericField(field, "sum")).cast(BigDecimal.class);
			case "avg" -> DSL.avg(requireNumericField(field, "avg")).cast(BigDecimal.class);
			case "min" -> DSL.min(requireField(field, "min"));
			case "max" -> DSL.max(requireField(field, "max"));
			case "count_distinct" -> requireFieldDistinct(field);
			default -> throw new IllegalArgumentException("unsupported aggregation: " + op);
		};
		String resolvedAlias = (alias == null || alias.isBlank()) ? defaultAlias(op, field) : alias;
		return aggregation.as(resolvedAlias);
	}

	private Field<?> requireField(Field<?> field, String op) {
		if (field == null) {
			throw new IllegalArgumentException(op + " aggregation requires field");
		}
		return field;
	}

	private Field<? extends Number> requireNumericField(Field<?> field, String op) {
		if (field == null) {
			throw new IllegalArgumentException(op + " aggregation requires field");
		}
		Class<?> type = field.getDataType().getType();
		if (!Number.class.isAssignableFrom(type)) {
			throw new IllegalArgumentException(op + " aggregation requires numeric field");
		}
		return (Field<? extends Number>) field;
	}

	private Field<?> requireFieldDistinct(Field<?> field) {
		if (field == null) {
			throw new IllegalArgumentException("count_distinct aggregation requires field");
		}
		return DSL.countDistinct(field);
	}

	private String defaultAlias(String op, Field<?> field) {
		if ("count".equals(op) && field == null) {
			return "count";
		}
		String fieldName = field == null ? "value" : field.getName();
		return op + "_" + fieldName;
	}

	private Field<?> resolveField(String name) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("field is required");
		}
		Field<?> field = TrainTable.getField(name);
		if (field == null) {
			throw new IllegalArgumentException("unknown field: " + name);
		}
		return field;
	}

	private SortField<?> resolveOrderBy(OrderBySpec orderBy, Map<String, Field<?>> selectableFields) {
		if (orderBy == null) {
			return null;
		}
		String fieldName = orderBy.getField();
		if (fieldName == null || fieldName.isBlank()) {
			throw new IllegalArgumentException("orderBy.field is required");
		}
		Field<?> field = selectableFields.get(fieldName);
		if (field == null) {
			field = selectableFields.get(fieldName.toLowerCase());
		}
		if (field == null) {
			field = resolveField(fieldName);
		}
		String direction = orderBy.getDirection() == null ? "asc" : orderBy.getDirection().toLowerCase();
		return "desc".equals(direction) ? field.desc() : field.asc();
	}

	private void addFieldOnce(
		List<Field<?>> target,
		Set<String> selectedNames,
		Field<?> field,
		Map<String, Field<?>> selectableFields
	) {
		String name = field.getName();
		if (selectedNames.add(name.toLowerCase())) {
			target.add(field);
		}
		trackSelectable(selectableFields, name, field);
	}

	private void addFields(
		List<Field<?>> target,
		Set<String> selectedNames,
		List<Field<?>> fields,
		Map<String, Field<?>> selectableFields
	) {
		for (Field<?> field : fields) {
			addFieldOnce(target, selectedNames, field, selectableFields);
		}
	}

	private void trackSelectable(Map<String, Field<?>> selectableFields, String name, Field<?> field) {
		if (name == null || name.isBlank()) {
			return;
		}
		selectableFields.put(name, field);
		selectableFields.put(name.toLowerCase(), field);
	}
}
