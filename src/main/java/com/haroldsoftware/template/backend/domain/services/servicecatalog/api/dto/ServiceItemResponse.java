package com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceStatus;

public record ServiceItemResponse(
		String id,
		String companyId,
		BigDecimal precio,
		BigDecimal comisionVendedor,
		BigDecimal feeMensualista,
		String descripcion,
		ServiceStatus estado,
		OffsetDateTime createdAt,
		OffsetDateTime updatedAt
) {
}
