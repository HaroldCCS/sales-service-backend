package com.haroldsoftware.template.backend.domain.auth.api.dto;

import jakarta.validation.constraints.Size;

public record UpdateProfileRequest(
		@Size(max = 200) String fullName,
		@Size(max = 500) String avatarUrl
) {
}
