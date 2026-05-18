package com.haroldsoftware.template.backend.domain.auth.api.dto;

import com.haroldsoftware.template.backend.domain.auth.domain.model.RolEnum;

import java.time.OffsetDateTime;
import java.util.List;

public record UserSummaryResponse(
        String id,
        String email,
        String fullName,
        String phoneCountryCode,
        String phoneNumber,
		OffsetDateTime createdAt,
		List<RolEnum> roles,
		boolean enabled
) {
}
