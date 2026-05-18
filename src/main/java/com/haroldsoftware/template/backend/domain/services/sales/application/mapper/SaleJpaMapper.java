package com.haroldsoftware.template.backend.domain.services.sales.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.services.sales.domain.model.Sale;
import com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.jpa.entity.SaleJpaEntity;

@Mapper(componentModel = "spring")
public interface SaleJpaMapper {
	Sale toDomain(SaleJpaEntity entity);

	SaleJpaEntity toEntity(Sale domain);
}
