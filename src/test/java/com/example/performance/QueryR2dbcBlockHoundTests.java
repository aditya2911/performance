package com.example.performance;

import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
@ContextConfiguration(initializers = BlockHoundInitializer.class)
@EnabledIfSystemProperty(named = "clickhouse.tests", matches = "true")
class QueryR2dbcBlockHoundTests {
	@Autowired
	private WebTestClient webTestClient;

	@Test
	void queryR2dbcResponds() throws Exception {
		ClassPathResource resource = new ClassPathResource("example-query-request.json");
		String payload = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

		webTestClient.post()
			.uri("/api/query-r2dbc")
			.contentType(MediaType.APPLICATION_JSON)
			.bodyValue(payload)
			.exchange()
			.expectStatus().isOk();
	}
}
