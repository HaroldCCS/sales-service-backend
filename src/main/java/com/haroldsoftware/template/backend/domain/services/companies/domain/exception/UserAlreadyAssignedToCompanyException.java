package com.haroldsoftware.template.backend.domain.services.companies.domain.exception;

public class UserAlreadyAssignedToCompanyException extends RuntimeException {
	public UserAlreadyAssignedToCompanyException(String message) {
		super(message);
	}
}
