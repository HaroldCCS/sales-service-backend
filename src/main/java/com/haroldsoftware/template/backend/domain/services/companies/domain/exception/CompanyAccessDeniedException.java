package com.haroldsoftware.template.backend.domain.services.companies.domain.exception;

public class CompanyAccessDeniedException extends RuntimeException {
	public CompanyAccessDeniedException(String message) {
		super(message);
	}
}
