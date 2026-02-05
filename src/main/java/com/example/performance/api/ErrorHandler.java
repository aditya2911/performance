package com.example.performance.api;

import com.example.performance.api.dto.ErrorResponse;
import com.example.performance.filter.FilterParseException;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {
	@ExceptionHandler(FilterParseException.class)
	public ResponseEntity<ErrorResponse> handleFilterParse(FilterParseException ex) {
		return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
		String message = ex.getBindingResult().getAllErrors().isEmpty()
			? "validation failed"
			: ex.getBindingResult().getAllErrors().get(0).getDefaultMessage();
		return ResponseEntity.badRequest().body(new ErrorResponse(message));
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex) {
		return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage()));
	}

	@ExceptionHandler(HttpMessageConversionException.class)
	public ResponseEntity<ErrorResponse> handleConversion(HttpMessageConversionException ex) {
		return ResponseEntity.badRequest().body(new ErrorResponse("invalid request payload"));
	}
}
