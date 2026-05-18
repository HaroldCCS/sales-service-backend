package com.haroldsoftware.template.backend.domain.services.servicecatalog.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceItem;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.mongodb.document.ServiceItemMongoDocument;

@Mapper(componentModel = "spring")
public interface ServiceItemMongoMapper {
	ServiceItem toDomain(ServiceItemMongoDocument document);

	ServiceItemMongoDocument toDocument(ServiceItem domain);
}
