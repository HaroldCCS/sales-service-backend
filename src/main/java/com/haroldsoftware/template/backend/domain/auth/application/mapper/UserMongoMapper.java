package com.haroldsoftware.template.backend.domain.auth.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.auth.domain.model.User;
import com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.mongodb.document.UserMongoDocument;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMongoMapper {
	@Mapping(source = "createdAt", target = "createdAt")
	@Mapping(source = "updatedAt", target = "updatedAt")
	User toDomain(UserMongoDocument document);

	@Mapping(source = "createdAt", target = "createdAt")
	@Mapping(source = "updatedAt", target = "updatedAt")
	UserMongoDocument toDocument(User user);
}
