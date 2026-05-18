package com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.jpa.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.jpa.entity.ServiceItemJpaEntity;

public interface ServiceItemJpaSpringRepository extends JpaRepository<ServiceItemJpaEntity, String> {
	Page<ServiceItemJpaEntity> findByCompanyId(String companyId, Pageable pageable);
}
