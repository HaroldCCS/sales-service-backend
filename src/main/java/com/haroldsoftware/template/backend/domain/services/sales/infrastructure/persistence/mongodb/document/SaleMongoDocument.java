package com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.mongodb.document;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import com.haroldsoftware.template.backend.domain.services.sales.domain.model.SaleStatus;

import lombok.Data;

@Data
@Document(collection = "sales")
public class SaleMongoDocument {
	@Id
	private String id;

	private String nombreCliente;
	private String vendedorId;
	private String empresaId;
	private String servicioId;
	private BigDecimal precio;
	private BigDecimal comisionVendedor;
	private BigDecimal feeMensualista;
	private SaleStatus estado;

	@CreatedDate
	private OffsetDateTime createdAt;

	@LastModifiedDate
	private OffsetDateTime updatedAt;
}
