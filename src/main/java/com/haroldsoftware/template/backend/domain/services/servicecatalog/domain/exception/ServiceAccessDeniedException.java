package com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.exception;

public class ServiceAccessDeniedException extends RuntimeException {
	public ServiceAccessDeniedException(String message) {
		super(message);
	}
}
