package com.haroldsoftware.template.backend.domain.services.companies.api.dto;

import java.time.OffsetDateTime;

public record CompanyResponse(
		String id,
		String name,
		OffsetDateTime createdAt,
		OffsetDateTime updatedAt
) {
}
