package com.haroldsoftware.template.backend.domain.auth.api.dto;

import com.haroldsoftware.template.backend.domain.auth.domain.model.RolEnum;

import java.time.OffsetDateTime;
import java.util.List;

public record UserDetailResponse(
		String id,
		String email,
		String fullName,
		String avatarUrl,
		String phoneCountryCode,
		String phoneNumber,
		OffsetDateTime createdAt,
		OffsetDateTime updatedAt,
		boolean enabled,
		List<RolEnum> roles
) {
}
