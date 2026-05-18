package com.haroldsoftware.template.backend.domain.auth.api.dto;

import com.haroldsoftware.template.backend.domain.auth.domain.model.RolEnum;

public record AuthResponse(
		String accessToken,
		String refreshToken,
		RolEnum activeRole
) {
}
