package com.example.performance.api.dto;

import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import lombok.Data;

@Data
public class DateRange {
	public OffsetDateTime getStart() {
		return start;
	}

	public OffsetDateTime getEnd() {
		return end;
	}

	@NotNull
	private OffsetDateTime start;

	@NotNull
	private OffsetDateTime end;
}
