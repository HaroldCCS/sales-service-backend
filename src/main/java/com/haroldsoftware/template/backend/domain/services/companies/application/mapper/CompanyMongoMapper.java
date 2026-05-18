package com.haroldsoftware.template.backend.domain.services.companies.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.services.companies.domain.model.Company;
import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.mongodb.document.CompanyMongoDocument;

@Mapper(componentModel = "spring")
public interface CompanyMongoMapper {
	Company toDomain(CompanyMongoDocument document);

	CompanyMongoDocument toDocument(Company domain);
}
