package com.example.performance.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

@Configuration
public class BlockingSchedulersConfig {
	@Bean(destroyMethod = "dispose")
	public Scheduler blockingScheduler() {
		int threadCap = Math.max(4, Runtime.getRuntime().availableProcessors() * 2);
		int queueCap = 10_000;
		return Schedulers.newBoundedElastic(threadCap, queueCap, "blocking-jooq");
	}
}
