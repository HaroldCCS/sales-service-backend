package com.haroldsoftware.template.backend.domain.services.sales.domain.exception;

public class SaleAccessDeniedException extends RuntimeException {
	public SaleAccessDeniedException(String message) {
		super(message);
	}
}
