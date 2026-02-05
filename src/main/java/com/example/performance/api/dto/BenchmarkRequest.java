package com.example.performance.api.dto;

import tools.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class BenchmarkRequest {
	@NotBlank
	private String id;

	@Valid
	@NotNull
	private DateRange dateRange;

	private JsonNode filters;

	public Integer getLimit() {
		return limit;
	}

	public void setLimit(Integer limit) {
		this.limit = limit;
	}

	public Integer getOffset() {
		return offset;
	}

	public void setOffset(Integer offset) {
		this.offset = offset;
	}

	public DateRange getDateRange() {
		return dateRange;
	}

	public void setDateRange(DateRange dateRange) {
		this.dateRange = dateRange;
	}

	public JsonNode getFilters() {
		return filters;
	}

	public void setFilters(JsonNode filters) {
		this.filters = filters;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Min(1)
	private Integer limit = 1000;

	@Min(0)
	private Integer offset = 0;
}
