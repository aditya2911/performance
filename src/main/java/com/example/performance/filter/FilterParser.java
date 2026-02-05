package com.example.performance.filter;

import com.example.performance.jooq.TrainTable;
import tools.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.jooq.Comparator;
import org.jooq.Condition;
import org.jooq.DataType;
import org.jooq.Field;
import org.jooq.impl.DSL;
import org.jooq.impl.SQLDataType;
import org.springframework.stereotype.Component;

@Component
public class FilterParser {
	public Condition parse(JsonNode node) {
		if (node == null || node.isNull()) {
			throw new FilterParseException("filters must be a JSON object");
		}
		if (!node.isObject()) {
			throw new FilterParseException("filters must be a JSON object");
		}
		return parseNode(node);
	}

	private Condition parseNode(JsonNode node) {
		boolean hasAnd = node.has("and");
		boolean hasOr = node.has("or");
		if (hasAnd && hasOr) {
			Condition andCondition = parseLogical(node.get("and"), true);
			Condition orCondition = parseLogical(node.get("or"), false);
			return andCondition.and(orCondition);
		}
		if (hasAnd) {
			return parseLogical(node.get("and"), true);
		}
		if (hasOr) {
			return parseLogical(node.get("or"), false);
		}
		return parsePredicate(node);
	}

	private Condition parseLogical(JsonNode arrayNode, boolean isAnd) {
		if (arrayNode == null || !arrayNode.isArray()) {
			throw new FilterParseException("logical operator must contain an array");
		}
		Condition combined = null;
		for (JsonNode child : arrayNode) {
			Condition next = parseNode(child);
			if (combined == null) {
				combined = next;
			} else {
				combined = isAnd ? combined.and(next) : combined.or(next);
			}
		}
		if (combined == null) {
			throw new FilterParseException("logical operator array cannot be empty");
		}
		return combined;
	}

	private Condition parsePredicate(JsonNode node) {
		JsonNode fieldNode = node.get("field");
		JsonNode opNode = node.get("op");
		if (fieldNode == null || opNode == null) {
			throw new FilterParseException("predicate must include field and op");
		}
		String fieldName = fieldNode.asText(null);
		if (fieldName == null || fieldName.isBlank()) {
			throw new FilterParseException("field is required");
		}
		Field<?> field = TrainTable.getField(fieldName);
		if (field == null) {
			throw new FilterParseException("unknown field: " + fieldName);
		}
		String op = opNode.asText("").toLowerCase();
		return switch (op) {
			case "eq" -> eq(field, node.get("value"));
			case "neq" -> neq(field, node.get("value"));
			case "gt" -> compare(field, node.get("value"), Comparison.GT);
			case "gte" -> compare(field, node.get("value"), Comparison.GTE);
			case "lt" -> compare(field, node.get("value"), Comparison.LT);
			case "lte" -> compare(field, node.get("value"), Comparison.LTE);
			case "between" -> between(field, node);
			case "in" -> in(field, node);
			case "like" -> like(field, node.get("value"));
			default -> throw new FilterParseException("unsupported operator: " + op);
		};
	}

	private Condition eq(Field<?> field, JsonNode valueNode) {
		if (valueNode == null || valueNode.isMissingNode()) {
			throw new FilterParseException("eq requires value");
		}
		if (valueNode.isNull()) {
			return field.isNull();
		}
		Object value = parseValue(valueNode, field.getDataType());
		return field.compare(Comparator.EQUALS, DSL.val(value, (DataType) field.getDataType()));
	}

	private Condition neq(Field<?> field, JsonNode valueNode) {
		if (valueNode == null || valueNode.isMissingNode()) {
			throw new FilterParseException("neq requires value");
		}
		if (valueNode.isNull()) {
			return field.isNotNull();
		}
		Object value = parseValue(valueNode, field.getDataType());
		return field.compare(Comparator.NOT_EQUALS, DSL.val(value, (DataType) field.getDataType()));
	}

	private Condition compare(Field<?> field, JsonNode valueNode, Comparison comparison) {
		if (valueNode == null || valueNode.isMissingNode() || valueNode.isNull()) {
			throw new FilterParseException(comparison.name().toLowerCase() + " requires value");
		}
		Object value = parseValue(valueNode, field.getDataType());
 		return switch (comparison) {

			case GT -> field.compare(Comparator.GREATER, DSL.val(value, (DataType) field.getDataType()));
			case GTE -> field.compare(Comparator.GREATER_OR_EQUAL, DSL.val(value, (DataType) field.getDataType()));
			case LT -> field.compare(Comparator.LESS, DSL.val(value, (DataType) field.getDataType()));
			case LTE ->field.compare(Comparator.LESS_OR_EQUAL, DSL.val(value, (DataType) field.getDataType()));
		};
	}

	private Condition between(Field<?> field, JsonNode node) {
		JsonNode valuesNode = node.get("values");
		if (valuesNode == null || valuesNode.isMissingNode()) {
			valuesNode = node.get("value");
		}
		JsonNode fromNode = node.get("from");
		JsonNode toNode = node.get("to");
		JsonNode startNode = null;
		JsonNode endNode = null;
		if (valuesNode != null && valuesNode.isArray() && valuesNode.size() == 2) {
			startNode = valuesNode.get(0);
			endNode = valuesNode.get(1);
		} else if (fromNode != null && toNode != null) {
			startNode = fromNode;
			endNode = toNode;
		} else {
			throw new FilterParseException("between requires values array of size 2 or from/to");
		}
		if (startNode.isNull() || endNode.isNull()) {
			throw new FilterParseException("between values cannot be null");
		}
		Object startValue = parseValue(startNode, field.getDataType());
		Object endValue = parseValue(endNode, field.getDataType());
		return betweenTyped(field, startValue, endValue);
	}

	private Condition in(Field<?> field, JsonNode node) {
		JsonNode valuesNode = node.get("values");
		if (valuesNode == null || valuesNode.isMissingNode()) {
			valuesNode = node.get("value");
		}
		if (valuesNode == null) {
			throw new FilterParseException("in requires values array");
		}
		if (!valuesNode.isArray()) {
			throw new FilterParseException("in requires values array");
		}
		if (valuesNode.size() == 0) {
			throw new FilterParseException("in values cannot be empty");
		}
		List<Object> values = new ArrayList<>();
		for (JsonNode valueNode : valuesNode) {
			if (valueNode.isNull()) {
				throw new FilterParseException("in values cannot be null");
			}
			values.add(parseValue(valueNode, field.getDataType()));
		}
		if (values.isEmpty()) {
			throw new FilterParseException("in values cannot be empty");
		}
		Condition combined = null;
		for (Object value : values) {
			Condition next = field.compare(Comparator.EQUALS, DSL.val(value, (DataType) field.getDataType()));
			combined = combined == null ? next : combined.or(next);
		}
		return combined;
	}

	private Condition like(Field<?> field, JsonNode valueNode) {
		if (valueNode == null || valueNode.isMissingNode() || valueNode.isNull()) {
			throw new FilterParseException("like requires value");
		}
		String value = valueNode.asText();
		Field<String> stringField = field.cast(String.class);
		return stringField.like(DSL.val(value, SQLDataType.VARCHAR));
	}

	private Object parseValue(JsonNode node, DataType<?> dataType) {
		Class<?> targetType = dataType.getType();
		if (targetType == String.class) {
			return node.asText();
		}
		if (targetType == Long.class) {
			return node.isNumber() ? node.asLong() : Long.parseLong(node.asText());
		}
		if (targetType == Integer.class) {
			return node.isNumber() ? node.asInt() : Integer.parseInt(node.asText());
		}
		if (targetType == Double.class) {
			return node.isNumber() ? node.asDouble() : Double.parseDouble(node.asText());
		}
		if (targetType == BigDecimal.class) {
			return node.isNumber() ? node.decimalValue() : new BigDecimal(node.asText());
		}
		return node.asText();
	}

	private Condition betweenTyped(Field<?> field, Object startValue, Object endValue) {
		DataType<?> dataType = field.getDataType();
		return  ((Field<Object>) field).between(
				DSL.val(startValue, (DataType<Object>) field.getDataType()),
				DSL.val(endValue, (DataType<Object>) field.getDataType()));
	}

	private enum Comparison {
		GT,
		GTE,
		LT,
		LTE
	}
}
