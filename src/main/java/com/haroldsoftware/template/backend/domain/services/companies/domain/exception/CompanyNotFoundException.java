package com.haroldsoftware.template.backend.domain.services.companies.domain.exception;

public class CompanyNotFoundException extends RuntimeException {
	public CompanyNotFoundException(String message) {
		super(message);
	}
}
