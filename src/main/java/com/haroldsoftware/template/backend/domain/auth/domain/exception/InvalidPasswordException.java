package com.haroldsoftware.template.backend.domain.auth.domain.exception;

public class InvalidPasswordException extends RuntimeException {
	public InvalidPasswordException(String message) {
		super(message);
	}
}
