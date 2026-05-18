package com.haroldsoftware.template.backend.domain.services.companies.api.dto;

import jakarta.validation.constraints.NotBlank;

public record AssignMeToCompanyRequest(
		@NotBlank String companyId
) {
}
