package com.haroldsoftware.template.backend.domain.services.sales.domain.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import lombok.Data;

@Data
public class Sale {
	private String id;
	private String nombreCliente;
	private String vendedorId;
	private String empresaId;
	private String servicioId;
	private BigDecimal precio;
	private BigDecimal comisionVendedor;
	private BigDecimal feeMensualista;
	private SaleStatus estado;
	private OffsetDateTime createdAt;
	private OffsetDateTime updatedAt;
}
