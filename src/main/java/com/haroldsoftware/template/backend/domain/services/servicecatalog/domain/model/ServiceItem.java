package com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import lombok.Data;

@Data
public class ServiceItem {
	private String id;
	private String companyId;
	private BigDecimal precio;
	private BigDecimal comisionVendedor;
	private BigDecimal feeMensualista;
	private String descripcion;
	private ServiceStatus estado;
	private OffsetDateTime createdAt;
	private OffsetDateTime updatedAt;
}
