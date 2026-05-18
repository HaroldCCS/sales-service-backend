package com.haroldsoftware.template.backend.domain.auth.application.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.haroldsoftware.template.backend.domain.auth.api.dto.ChangePasswordRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.UpdateProfileRequest;
import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.auth.domain.exception.InvalidPasswordException;
import com.haroldsoftware.template.backend.domain.auth.domain.exception.UserNotFoundException;
import com.haroldsoftware.template.backend.domain.auth.domain.model.User;
import com.haroldsoftware.template.backend.domain.auth.domain.repository.UserRepository;

@Service
public class UserProfileService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public UserProfileService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public MessageResponse updateProfile(JwtClaims claims, UpdateProfileRequest request) {
		User user = userRepository.findById(claims.userId())
				.orElseThrow(() -> new UserNotFoundException("User not found"));

		if (request.fullName() != null) {
			user.setFullName(request.fullName());
		}
		if (request.avatarUrl() != null) {
			user.setAvatarUrl(request.avatarUrl());
		}

		userRepository.save(user);
		return new MessageResponse("OK");
	}

	public MessageResponse changePassword(JwtClaims claims, ChangePasswordRequest request) {
		User user = userRepository.findById(claims.userId())
				.orElseThrow(() -> new UserNotFoundException("User not found"));

		if (user.getPasswordHash() == null || !passwordEncoder.matches(request.currentPassword(), user.getPasswordHash())) {
			throw new InvalidPasswordException("Invalid current password");
		}

		user.setPasswordHash(passwordEncoder.encode(request.newPassword()));
		userRepository.save(user);
		return new MessageResponse("OK");
	}

	public RuntimeException mapToHttpException(RuntimeException ex) {
		if (ex instanceof UserNotFoundException) {
			return new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
		}
		if (ex instanceof InvalidPasswordException) {
			return new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
		}
		return ex;
	}
}
