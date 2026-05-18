package com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto;

import java.math.BigDecimal;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ServiceItemCreateRequest(
		@NotNull String companyId,
		@NotNull BigDecimal precio,
		@NotNull BigDecimal comisionVendedor,
		@NotNull BigDecimal feeMensualista,
		@Size(max = 2000) String descripcion,
		@NotNull ServiceStatus estado
) {
}
