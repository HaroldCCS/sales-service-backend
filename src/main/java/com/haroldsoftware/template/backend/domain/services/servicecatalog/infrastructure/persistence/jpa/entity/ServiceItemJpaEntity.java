package com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.jpa.entity;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "services")
public class ServiceItemJpaEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;

	@Column(nullable = false)
	private String companyId;

	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal precio;

	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal comisionVendedor;

	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal feeMensualista;

	@Column(length = 2000)
	private String descripcion;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ServiceStatus estado;

	@CreationTimestamp
	@Column(updatable = false)
	private OffsetDateTime createdAt;

	@UpdateTimestamp
	private OffsetDateTime updatedAt;
}
