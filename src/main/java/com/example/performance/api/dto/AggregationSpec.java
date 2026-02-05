package com.example.performance.api.dto;

import lombok.Data;

@Data
public class AggregationSpec {
	private String op;
	private String field;
	private String alias;
}
