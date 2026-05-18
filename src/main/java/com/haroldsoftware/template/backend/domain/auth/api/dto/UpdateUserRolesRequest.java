package com.haroldsoftware.template.backend.domain.auth.api.dto;

import java.util.List;

import com.haroldsoftware.template.backend.domain.auth.domain.model.RolEnum;
import jakarta.validation.constraints.NotEmpty;

public record UpdateUserRolesRequest(
		@NotEmpty List<RolEnum> roles
) {
}
