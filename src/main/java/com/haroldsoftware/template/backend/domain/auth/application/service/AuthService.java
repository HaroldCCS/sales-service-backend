package com.haroldsoftware.template.backend.domain.auth.application.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.haroldsoftware.template.backend.domain.auth.api.dto.AuthResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.ForgotPasswordRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.LoginRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.RefreshTokenRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.RegisterRequest;
import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.auth.application.security.JwtService;
import com.haroldsoftware.template.backend.domain.auth.domain.model.User;
import com.haroldsoftware.template.backend.domain.auth.domain.repository.UserRepository;

@Service
public class AuthService {

	private static final Logger LOG = LoggerFactory.getLogger(AuthService.class);


	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}

	public MessageResponse register(RegisterRequest request) {
		userRepository.findByEmail(request.email()).ifPresent(u -> {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
		});

		User user = new User();
		user.setEmail(request.email());
		user.setPasswordHash(passwordEncoder.encode(request.password()));
		user.setPhoneCountryCode(request.phoneCountryCode());
		user.setPhoneNumber(request.phoneNumber());
		user.setFullName(request.fullName());
		user.setEnabled(true);
		user.setRoles(request.roles());
		user.setActiveRole(request.roles().getFirst());

		userRepository.save(user);
		return new MessageResponse("OK");
	}

	public AuthResponse login(LoginRequest request) {
		User user = userRepository.findByEmail(request.email())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

		System.out.println(user.getUpdatedAt());
		if (!user.isEnabled()) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Account disabled");
		}

		if (user.getPasswordHash() == null || !passwordEncoder.matches(request.password(), user.getPasswordHash())) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
		}

		ensureRoleDefaults(user);
		User saved = userRepository.save(user);

		String accessToken = jwtService.generateAccessToken(saved);
		String refreshToken = jwtService.generateRefreshToken(saved);
		return new AuthResponse(accessToken, refreshToken, saved.getActiveRole());
	}

	public AuthResponse refreshToken(RefreshTokenRequest request) {
		JwtClaims claims;
		try {
			claims = jwtService.parse(request.refreshToken());
		} catch (Exception ex) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid refresh token");
		}

		if (!"refresh".equals(claims.type())) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid refresh token");
		}

		User user = userRepository.findById(claims.userId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid refresh token"));

		if (!user.isEnabled()) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Account disabled");
		}

		ensureRoleDefaults(user);
		User saved = userRepository.save(user);

		String newAccessToken = jwtService.generateAccessToken(saved);
		return new AuthResponse(newAccessToken, request.refreshToken(), saved.getActiveRole());
	}

	public MessageResponse forgotPassword(ForgotPasswordRequest request) {
		LOG.debug("Forgot password requested for {}", request.email());
		// Avoid leaking whether the email exists.
		return new MessageResponse("If the account exists, password reset instructions were sent.");
	}

	private void ensureRoleDefaults(User user) {
		if (user.getRoles() == null || user.getRoles().isEmpty()) {
			user.setRoles(user.getRoles());
		}
		if (user.getActiveRole() == null) {
			user.setActiveRole(user.getRoles().getFirst());
		}
	}
}
