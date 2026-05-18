package com.haroldsoftware.template.backend.domain.auth.application.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.haroldsoftware.template.backend.domain.auth.domain.model.RolEnum;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.haroldsoftware.template.backend.domain.auth.api.dto.AuthResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.PermissionsResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.UserMeResponse;
import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.auth.application.security.JwtService;
import com.haroldsoftware.template.backend.domain.auth.domain.exception.RoleNotAssignedException;
import com.haroldsoftware.template.backend.domain.auth.domain.exception.UserNotFoundException;
import com.haroldsoftware.template.backend.domain.auth.domain.model.User;
import com.haroldsoftware.template.backend.domain.auth.domain.repository.UserRepository;

@Service
public class SessionService {

	private final UserRepository userRepository;
	private final JwtService jwtService;

	public SessionService(UserRepository userRepository, JwtService jwtService) {
		this.userRepository = userRepository;
		this.jwtService = jwtService;
	}

	public UserMeResponse me(JwtClaims claims) {
		User user = userRepository.findById(claims.userId()).orElse(null);
		return new UserMeResponse(
				claims.userId(),
				claims.email(),
				user != null ? user.getFullName() : null,
				user != null ? user.getAvatarUrl() : null,
				user != null ? user.getPhoneCountryCode() : null,
				user != null ? user.getPhoneNumber() : null,
				user != null ? user.getCreatedAt() : null,
				user != null ? user.getUpdatedAt() : null,
				claims.activeRole(),
				claims.roles()
		);
	}

	public AuthResponse switchRole(JwtClaims claims, RolEnum roleName) {
		User user = userRepository.findById(claims.userId())
				.orElseThrow(() -> new UserNotFoundException("User not found"));

		if (user.getRoles() == null || !user.getRoles().contains(roleName)) {
			throw new RoleNotAssignedException("Role not assigned to user");
		}

		user.setActiveRole(roleName);
		User saved = userRepository.save(user);

		String accessToken = jwtService.generateAccessToken(saved);
		return new AuthResponse(accessToken, null, saved.getActiveRole());
	}

	public PermissionsResponse permissions(JwtClaims claims) {
		if (claims.activeRole() == null) {
			return new PermissionsResponse(List.of());
		}

		Map<String, List<String>> permissionsByRole = new HashMap<>();
		permissionsByRole.put(RolEnum.ADMIN.name(), List.of("USER_READ", "USER_WRITE", "ROLE_SWITCH"));
		permissionsByRole.put(RolEnum.VENDEDOR.name(), List.of());
		permissionsByRole.put(RolEnum.EMPRESA.name(), List.of());

		return new PermissionsResponse(permissionsByRole.getOrDefault(claims.activeRole(), List.of()));
	}

	public RuntimeException mapToHttpException(RuntimeException ex) {
		if (ex instanceof UserNotFoundException) {
			return new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
		}
		if (ex instanceof RoleNotAssignedException) {
			return new ResponseStatusException(HttpStatus.FORBIDDEN, ex.getMessage(), ex);
		}
		return ex;
	}
}
