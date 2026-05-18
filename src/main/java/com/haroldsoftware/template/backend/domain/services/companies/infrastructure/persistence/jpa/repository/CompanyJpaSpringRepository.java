package com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.jpa.entity.CompanyJpaEntity;

public interface CompanyJpaSpringRepository extends JpaRepository<CompanyJpaEntity, String> {
}
