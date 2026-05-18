package com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.mongodb.document;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceStatus;

import lombok.Data;

@Data
@Document(collection = "services")
public class ServiceItemMongoDocument {
	@Id
	private String id;

	private String companyId;
	private BigDecimal precio;
	private BigDecimal comisionVendedor;
	private BigDecimal feeMensualista;
	private String descripcion;
	private ServiceStatus estado;

	@CreatedDate
	private OffsetDateTime createdAt;

	@LastModifiedDate
	private OffsetDateTime updatedAt;
}
