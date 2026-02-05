package com.example.performance.api.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BenchmarkResponse {
	private List<BenchmarkBucket> buckets;
}
