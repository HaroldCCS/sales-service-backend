package com.haroldsoftware.template.backend.domain.services.sales.domain.exception;

public class InvalidSaleStatusTransitionException extends RuntimeException {
	public InvalidSaleStatusTransitionException(String message) {
		super(message);
	}
}
