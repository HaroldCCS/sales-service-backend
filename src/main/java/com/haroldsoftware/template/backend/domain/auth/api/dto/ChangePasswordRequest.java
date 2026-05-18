package com.haroldsoftware.template.backend.domain.auth.api.dto;

import jakarta.validation.constraints.NotBlank;

public record ChangePasswordRequest(
		@NotBlank String currentPassword,
		@NotBlank String newPassword
) {
}
