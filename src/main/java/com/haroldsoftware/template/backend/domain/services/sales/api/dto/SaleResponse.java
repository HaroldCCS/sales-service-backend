package com.haroldsoftware.template.backend.domain.services.sales.api.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import com.haroldsoftware.template.backend.domain.services.sales.domain.model.SaleStatus;

public record SaleResponse(
		String id,
		String nombreCliente,
		String vendedorId,
		String empresaId,
		String servicioId,
		BigDecimal precio,
		BigDecimal comisionVendedor,
		BigDecimal feeMensualista,
		SaleStatus estado,
		OffsetDateTime createdAt,
		OffsetDateTime updatedAt
) {
}
