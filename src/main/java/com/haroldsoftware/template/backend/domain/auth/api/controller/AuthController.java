package com.haroldsoftware.template.backend.domain.auth.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.haroldsoftware.template.backend.domain.auth.api.dto.AuthResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.ForgotPasswordRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.LoginRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.RefreshTokenRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.RegisterRequest;
import com.haroldsoftware.template.backend.domain.auth.application.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins="http://localhost:5173")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/register")
	public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
		MessageResponse response = authService.register(request);
		return ResponseEntity.ok(response);
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
		AuthResponse response = authService.login(request);
		return ResponseEntity.ok(response);
	}

	@PostMapping("/refresh-token")
	public ResponseEntity<?> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
		AuthResponse response = authService.refreshToken(request);
		return ResponseEntity.ok(response);
	}

	@PostMapping("/forgot-password")
	public ResponseEntity<?> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
		MessageResponse response = authService.forgotPassword(request);
		return ResponseEntity.ok(response);
	}
}
