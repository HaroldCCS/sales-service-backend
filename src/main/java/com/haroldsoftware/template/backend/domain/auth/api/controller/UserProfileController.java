package com.haroldsoftware.template.backend.domain.auth.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.haroldsoftware.template.backend.domain.auth.api.dto.ChangePasswordRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.UpdateProfileRequest;
import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.auth.application.service.UserProfileService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/profile")
@PreAuthorize("isAuthenticated()")
@CrossOrigin(origins="http://localhost:5173")
public class UserProfileController {

	private final UserProfileService userProfileService;

	public UserProfileController(UserProfileService userProfileService) {
		this.userProfileService = userProfileService;
	}

	@PatchMapping("/update")
	public ResponseEntity<?> updateProfile(Authentication authentication, @Valid @RequestBody UpdateProfileRequest request) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			MessageResponse response = userProfileService.updateProfile(claims, request);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw userProfileService.mapToHttpException(ex);
		}
	}

	@PatchMapping("/change-password")
	public ResponseEntity<?> changePassword(Authentication authentication, @Valid @RequestBody ChangePasswordRequest request) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			MessageResponse response = userProfileService.changePassword(claims, request);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw userProfileService.mapToHttpException(ex);
		}
	}
}
