package com.haroldsoftware.template.backend.domain.services.dashboard.api.dto;

import java.math.BigDecimal;

public record DashboardSummaryResponse(
		long totalCount,
		long aprobadasCount,
		long pendientesCount,
		long negadasCount,
		BigDecimal totalPrecioAprobado,
		BigDecimal totalComisionVendedorAprobado,
		BigDecimal totalFeeMensualistaAprobado
) {
}
