package com.haroldsoftware.template.backend.domain.auth.api.controller;

import com.haroldsoftware.template.backend.domain.auth.domain.model.RolEnum;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.haroldsoftware.template.backend.domain.auth.api.dto.AuthResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.PermissionsResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.SwitchRoleRequest;
import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.auth.application.service.SessionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/session")
@PreAuthorize("isAuthenticated()")
@CrossOrigin(origins="http://localhost:5173")
public class SessionController {

	private final SessionService sessionService;

	public SessionController(SessionService sessionService) {
		this.sessionService = sessionService;
	}

	@GetMapping("/me")
	public ResponseEntity<?> me(Authentication authentication) {
		JwtClaims claims = (JwtClaims) authentication.getPrincipal();
		return ResponseEntity.ok(sessionService.me(claims));
	}

	@PostMapping("/switch-role")
	public ResponseEntity<?> switchRole(Authentication authentication, @Valid @RequestBody SwitchRoleRequest request) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			AuthResponse response = sessionService.switchRole(claims, RolEnum.valueOf(request.roleName()));
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw sessionService.mapToHttpException(ex);
		}
	}

	@GetMapping("/permissions")
	public ResponseEntity<?> permissions(Authentication authentication) {
		JwtClaims claims = (JwtClaims) authentication.getPrincipal();
		PermissionsResponse response = sessionService.permissions(claims);
		return ResponseEntity.ok(response);
	}
}
