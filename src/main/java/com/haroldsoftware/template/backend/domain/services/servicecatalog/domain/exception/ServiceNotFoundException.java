package com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.exception;

public class ServiceNotFoundException extends RuntimeException {
	public ServiceNotFoundException(String message) {
		super(message);
	}
}
