package com.haroldsoftware.template.backend.domain.auth.api.dto;

import com.haroldsoftware.template.backend.domain.auth.domain.model.RolEnum;
import jakarta.validation.constraints.*;

import java.util.List;

public record RegisterRequest(
		@Email @NotBlank String email,
		@NotBlank String password,
		@NotBlank @Pattern(regexp = "\\d+") @Size(max = 4) String phoneCountryCode,
		@NotBlank @Pattern(regexp = "\\d+") @Size(max = 20) String phoneNumber,
		String fullName,

		@NotEmpty(message = "El usuario debe tener al menos un rol")
		List<RolEnum> roles
) {
}
