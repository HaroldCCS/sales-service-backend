package com.haroldsoftware.template.backend.domain.services.companies.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.services.companies.domain.model.UserCompanyAssignment;
import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.jpa.entity.UserCompanyAssignmentJpaEntity;

@Mapper(componentModel = "spring")
public interface UserCompanyAssignmentJpaMapper {
	UserCompanyAssignment toDomain(UserCompanyAssignmentJpaEntity entity);

	UserCompanyAssignmentJpaEntity toEntity(UserCompanyAssignment domain);
}
