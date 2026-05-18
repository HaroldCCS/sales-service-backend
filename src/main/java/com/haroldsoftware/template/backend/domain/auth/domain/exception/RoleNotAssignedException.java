package com.haroldsoftware.template.backend.domain.auth.domain.exception;

public class RoleNotAssignedException extends RuntimeException {
	public RoleNotAssignedException(String message) {
		super(message);
	}
}
