package com.haroldsoftware.template.backend.domain.auth.api.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.haroldsoftware.template.backend.domain.auth.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.UpdateUserRolesRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.UpdateUserStatusRequest;
import com.haroldsoftware.template.backend.domain.auth.application.service.UserAdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/admin/users")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins="http://localhost:5173")
public class UserAdminController {

	private final UserAdminService userAdminService;

	public UserAdminController(UserAdminService userAdminService) {
		this.userAdminService = userAdminService;
	}

	@GetMapping
	public ResponseEntity<?> listUsers(Pageable pageable) {
		return ResponseEntity.ok(userAdminService.listUsers(pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getUser(@PathVariable String id) {
		return ResponseEntity.ok(userAdminService.getUser(id));
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<?> updateStatus(@PathVariable String id, @Valid @RequestBody UpdateUserStatusRequest request) {
		try {
			MessageResponse response = userAdminService.updateStatus(id, request);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw userAdminService.mapToHttpException(ex);
		}
	}

	@PutMapping("/{id}/roles")
	public ResponseEntity<?> updateRoles(@PathVariable String id, @Valid @RequestBody UpdateUserRolesRequest request) {
		try {
			MessageResponse response = userAdminService.updateRoles(id, request);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw userAdminService.mapToHttpException(ex);
		}
	}
}
