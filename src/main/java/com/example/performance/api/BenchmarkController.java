package com.example.performance.api;

import com.example.performance.api.dto.BenchmarkRequest;
import com.example.performance.api.dto.BenchmarkResponse;
import com.example.performance.service.BenchmarkService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/benchmark")
public class BenchmarkController {
	private final BenchmarkService benchmarkService;

	public BenchmarkController(BenchmarkService benchmarkService) {
		this.benchmarkService = benchmarkService;
	}

	@PostMapping
	public Mono<BenchmarkResponse> benchmark(@Valid @RequestBody BenchmarkRequest request) {
		return benchmarkService.runBenchmark(request);
	}
}
