package com.haroldsoftware.template.backend.domain.services.servicecatalog.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceItem;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.jpa.entity.ServiceItemJpaEntity;

@Mapper(componentModel = "spring")
public interface ServiceItemJpaMapper {
	ServiceItem toDomain(ServiceItemJpaEntity entity);

	ServiceItemJpaEntity toEntity(ServiceItem domain);
}
