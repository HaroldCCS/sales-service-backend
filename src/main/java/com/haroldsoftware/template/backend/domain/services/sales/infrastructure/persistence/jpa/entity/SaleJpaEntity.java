package com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.jpa.entity;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.haroldsoftware.template.backend.domain.services.sales.domain.model.SaleStatus;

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
@Table(name = "sales")
public class SaleJpaEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;

	@Column(nullable = false)
	private String nombreCliente;

	@Column(nullable = false)
	private String vendedorId;

	@Column(nullable = false)
	private String empresaId;

	@Column(nullable = false)
	private String servicioId;

	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal precio;

	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal comisionVendedor;

	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal feeMensualista;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private SaleStatus estado;

	@CreationTimestamp
	@Column(updatable = false)
	private OffsetDateTime createdAt;

	@UpdateTimestamp
	private OffsetDateTime updatedAt;
}
