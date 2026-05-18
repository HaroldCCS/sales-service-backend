package com.haroldsoftware.template.backend.domain.auth.api.dto;

import com.haroldsoftware.template.backend.domain.auth.domain.model.RolEnum;
import jakarta.validation.constraints.NotBlank;

public record SwitchRoleRequest(
		@NotBlank(message = "El nombre del rol no puede estar vacío")
		String roleName
) {
}
