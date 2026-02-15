package com.example.performance.api;

import com.example.performance.api.dto.QueryRequest;
import com.example.performance.service.QueryService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/query")
public class QueryController {
	private final QueryService queryService;

	public QueryController(QueryService queryService) {
		this.queryService = queryService;
	}

	@PostMapping
	public Mono<List<Map<String, Object>>> query(@Valid @RequestBody QueryRequest request) {
		return queryService.query(request);
	}
}
