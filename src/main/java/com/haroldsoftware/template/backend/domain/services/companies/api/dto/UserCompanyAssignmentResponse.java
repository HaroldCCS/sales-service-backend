package com.haroldsoftware.template.backend.domain.services.companies.api.dto;

import java.time.OffsetDateTime;

public record UserCompanyAssignmentResponse(
		String id,
		String userId,
		String role,
		String companyId,
		OffsetDateTime createdAt,
		OffsetDateTime updatedAt
) {
}
