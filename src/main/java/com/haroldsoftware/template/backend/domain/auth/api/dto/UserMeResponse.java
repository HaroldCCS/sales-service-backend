package com.haroldsoftware.template.backend.domain.auth.api.dto;

import java.time.OffsetDateTime;
import java.util.List;

public record UserMeResponse(
		String id,
		String email,
		String fullName,
		String avatarUrl,
		String phoneCountryCode,
		String phoneNumber,
		OffsetDateTime createdAt,
		OffsetDateTime updatedAt,
		String activeRole,
		List<String> roles
) {
}
