package com.haroldsoftware.template.backend.domain.services.sales.api.dto;

import jakarta.validation.constraints.NotBlank;

public record SaleCreateRequest(
		@NotBlank String nombreCliente,
		@NotBlank String servicioId
) {
}
