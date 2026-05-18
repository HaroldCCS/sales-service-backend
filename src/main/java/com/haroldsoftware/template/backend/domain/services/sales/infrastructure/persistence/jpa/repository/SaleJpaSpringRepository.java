package com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.jpa.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.jpa.entity.SaleJpaEntity;

public interface SaleJpaSpringRepository extends JpaRepository<SaleJpaEntity, String> {
	Page<SaleJpaEntity> findByEmpresaId(String empresaId, Pageable pageable);

	Page<SaleJpaEntity> findByVendedorId(String vendedorId, Pageable pageable);
}
