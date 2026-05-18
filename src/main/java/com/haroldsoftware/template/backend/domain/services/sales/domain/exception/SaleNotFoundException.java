package com.haroldsoftware.template.backend.domain.services.sales.domain.exception;

public class SaleNotFoundException extends RuntimeException {
	public SaleNotFoundException(String message) {
		super(message);
	}
}
