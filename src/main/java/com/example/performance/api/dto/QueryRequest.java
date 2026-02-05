package com.example.performance.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.Data;
import tools.jackson.databind.JsonNode;

@Data
public class QueryRequest {
	@NotBlank
	private String id;

	@Valid
	@NotNull
	private DateRange dateRange;

	private JsonNode filters;

	private List<String> select;

	private List<String> groupBy;

	private List<AggregationSpec> aggregations;

	private OrderBySpec orderBy;

	@Min(1)
	private Integer limit = 1000;

	@Min(0)
	private Integer offset = 0;
}
