package com.haroldsoftware.template.backend.domain.services.companies.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.services.companies.domain.model.UserCompanyAssignment;
import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.mongodb.document.UserCompanyAssignmentMongoDocument;

@Mapper(componentModel = "spring")
public interface UserCompanyAssignmentMongoMapper {
	UserCompanyAssignment toDomain(UserCompanyAssignmentMongoDocument document);

	UserCompanyAssignmentMongoDocument toDocument(UserCompanyAssignment domain);
}
