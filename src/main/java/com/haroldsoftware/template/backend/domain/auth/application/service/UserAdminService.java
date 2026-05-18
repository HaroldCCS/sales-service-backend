package com.haroldsoftware.template.backend.domain.auth.application.service;

import java.util.List;

import com.haroldsoftware.template.backend.domain.auth.domain.model.RolEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.haroldsoftware.template.backend.domain.auth.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.UpdateUserRolesRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.UpdateUserStatusRequest;
import com.haroldsoftware.template.backend.domain.auth.api.dto.UserDetailResponse;
import com.haroldsoftware.template.backend.domain.auth.api.dto.UserSummaryResponse;
import com.haroldsoftware.template.backend.domain.auth.domain.exception.UserNotFoundException;
import com.haroldsoftware.template.backend.domain.auth.domain.model.User;
import com.haroldsoftware.template.backend.domain.auth.domain.repository.UserRepository;

@Service
public class UserAdminService {

	private final UserRepository userRepository;

	public UserAdminService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public Page<UserSummaryResponse> listUsers(Pageable pageable) {
		// 1. Creamos un nuevo PageRequest basado en el pageable original pero con Sort
		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by("createdAt").descending() // .descending() para los más recientes primero
		);

		// 2. Usamos el sortedPageable en el repositorio
		return userRepository.findAll(sortedPageable)
				.map(u -> new UserSummaryResponse(
						u.getId(),
						u.getEmail(),
						u.getFullName(),
						u.getPhoneCountryCode(),
						u.getPhoneNumber(),
						u.getCreatedAt(),
						u.getRoles(),
						u.isEnabled()
				));
	}

	public UserDetailResponse getUser(String id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

		List<RolEnum> roles = user.getRoles() != null ? user.getRoles() : List.of();
		return new UserDetailResponse(
				user.getId(),
				user.getEmail(),
				user.getFullName(),
				user.getAvatarUrl(),
				user.getPhoneCountryCode(),
				user.getPhoneNumber(),
				user.getCreatedAt(),
				user.getUpdatedAt(),
				user.isEnabled(),
				roles
		);
	}

	public MessageResponse updateStatus(String id, UpdateUserStatusRequest request) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new UserNotFoundException("User not found"));
		user.setEnabled(request.enabled());
		userRepository.save(user);
		return new MessageResponse("OK");
	}

	public MessageResponse updateRoles(String id, UpdateUserRolesRequest request) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new UserNotFoundException("User not found"));

		user.setRoles(request.roles());
		if (user.getActiveRole() != null && !request.roles().contains(user.getActiveRole())) {
			user.setActiveRole(request.roles().isEmpty() ? null : request.roles().get(0));
		}

		userRepository.save(user);
		return new MessageResponse("OK");
	}

	public RuntimeException mapToHttpException(RuntimeException ex) {
		if (ex instanceof UserNotFoundException) {
			return new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
		}
		return ex;
	}
}
