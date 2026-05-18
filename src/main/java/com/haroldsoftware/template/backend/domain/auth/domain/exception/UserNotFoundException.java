package com.haroldsoftware.template.backend.domain.auth.domain.exception;

public class UserNotFoundException extends RuntimeException {
	public UserNotFoundException(String message) {
		super(message);
	}
}
