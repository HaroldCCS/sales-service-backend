package com.haroldsoftware.template.backend.domain.auth.api.dto;

import java.util.List;

public record PermissionsResponse(
		List<String> permissions
) {
}
