package com.example.performance.service;

import com.example.performance.api.dto.BenchmarkBucket;
import com.example.performance.api.dto.BenchmarkRequest;
import com.example.performance.api.dto.BenchmarkResponse;
import com.example.performance.filter.FilterParser;
import com.example.performance.jooq.TrainTable;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import org.jooq.Condition;
import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.Record6;
import org.jooq.Result;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import tools.jackson.databind.JsonNode;

@Service
public class BenchmarkService {
	private final DSLContext dsl;
	private final FilterParser filterParser;
	private final Scheduler blockingScheduler;

	public BenchmarkService(DSLContext dsl, FilterParser filterParser, Scheduler blockingScheduler) {
		this.dsl = dsl;
		this.filterParser = filterParser;
		this.blockingScheduler = blockingScheduler;
	}

	public Mono<BenchmarkResponse> runBenchmark(BenchmarkRequest request) {
		return Mono.fromCallable(() -> {
			int limit = request.getLimit() == null ? 1000 : request.getLimit();
			int offset = request.getOffset() == null ? 0 : request.getOffset();
			OffsetDateTime start = request.getDateRange().getStart();
			OffsetDateTime end = request.getDateRange().getEnd();
			if (start.isAfter(end)) {
				throw new IllegalArgumentException("dateRange.start must be before or equal to dateRange.end");
			}

			int startKey = toMonthKey(start);
			int endKey = toMonthKey(end);
			Field<Integer> monthKey = TrainTable.YR_SOLD.mul(DSL.val(100)).add(TrainTable.MO_SOLD).cast(Integer.class);

			Condition condition = TrainTable.ID.eq(DSL.val(request.getId(), TrainTable.ID.getDataType()))
				.and(monthKey.between(DSL.val(startKey), DSL.val(endKey)));

			JsonNode filters = request.getFilters();
			if (filters != null && !filters.isNull()) {
				condition = condition.and(filterParser.parse(filters));
			}

			Field<Long> count = DSL.count().cast(Long.class).as("row_count");
			Field<BigDecimal> sum = DSL.sum(TrainTable.SALE_PRICE).cast(BigDecimal.class).as("sum_amount");
			Field<BigDecimal> avg = DSL.avg(TrainTable.SALE_PRICE).cast(BigDecimal.class).as("avg_amount");
			Field<Long> distinct = DSL.countDistinct(TrainTable.ID).cast(Long.class).as("distinct_id_count");

			Result<Record6<Long, Long, Long, BigDecimal, BigDecimal, Long>> records = dsl.select(
					TrainTable.YR_SOLD,
					TrainTable.MO_SOLD,
					count,
					sum,
					avg,
					distinct
				)
				.from(TrainTable.TRAIN)
				.where(condition)
				.groupBy(TrainTable.YR_SOLD, TrainTable.MO_SOLD)
				.orderBy(TrainTable.YR_SOLD.asc(), TrainTable.MO_SOLD.asc())
				.limit(limit)
				.offset(offset)
				.fetch();

			List<BenchmarkBucket> buckets = new ArrayList<>(records.size());
			for (Record6<Long, Long, Long, BigDecimal, BigDecimal, Long> record : records) {
				Long year = record.get(TrainTable.YR_SOLD);
				Long month = record.get(TrainTable.MO_SOLD);
				YearMonth yearMonth = YearMonth.of(year.intValue(), month.intValue());
				buckets.add(new BenchmarkBucket(
					yearMonth.atDay(1),
					valueOrZero(record.get(count)),
					valueOrZero(record.get(sum)),
					valueOrZero(record.get(avg)),
					valueOrZero(record.get(distinct))
				));
			}

			return new BenchmarkResponse(buckets);
		}).subscribeOn(blockingScheduler);
	}

	private int toMonthKey(OffsetDateTime time) {
		return (time.getYear() * 100) + time.getMonthValue();
	}

	private long valueOrZero(Long value) {
		return value == null ? 0L : value;
	}

	private BigDecimal valueOrZero(BigDecimal value) {
		return value == null ? BigDecimal.ZERO : value;
	}
}
