package com.example.performance.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BenchmarkBucket {
	private LocalDate day;
	private long count;
	private BigDecimal sumAmount;
	private BigDecimal avgAmount;
	private long distinctIdCount;
}
