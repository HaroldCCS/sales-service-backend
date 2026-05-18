package com.haroldsoftware.template.backend.domain.services.companies.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CompanyUpdateRequest(
		@NotBlank @Size(max = 200) String name
) {
}
