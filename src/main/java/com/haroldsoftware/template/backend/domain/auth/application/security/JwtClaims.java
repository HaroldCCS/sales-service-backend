package com.haroldsoftware.template.backend.domain.auth.application.security;

import java.util.List;

public record JwtClaims(
		String userId,
		String email,
		String activeRole,
		List<String> roles,
		String type
) {
}
