package com.haroldsoftware.template.backend.domain.services.companies.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.services.companies.domain.model.Company;
import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.jpa.entity.CompanyJpaEntity;

@Mapper(componentModel = "spring")
public interface CompanyJpaMapper {
	Company toDomain(CompanyJpaEntity entity);

	CompanyJpaEntity toEntity(Company domain);
}
