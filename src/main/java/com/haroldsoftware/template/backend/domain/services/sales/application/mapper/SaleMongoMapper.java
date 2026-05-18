package com.haroldsoftware.template.backend.domain.services.sales.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.services.sales.domain.model.Sale;
import com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.mongodb.document.SaleMongoDocument;

@Mapper(componentModel = "spring")
public interface SaleMongoMapper {
	Sale toDomain(SaleMongoDocument document);

	SaleMongoDocument toDocument(Sale domain);
}
