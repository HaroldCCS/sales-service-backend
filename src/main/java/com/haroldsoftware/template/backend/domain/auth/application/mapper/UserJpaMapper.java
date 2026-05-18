package com.haroldsoftware.template.backend.domain.auth.application.mapper;

import org.mapstruct.Mapper;

import com.haroldsoftware.template.backend.domain.auth.domain.model.User;
import com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.jpa.entity.UserJpaEntity;

@Mapper(componentModel = "spring")
public interface UserJpaMapper {
	User toDomain(UserJpaEntity entity);

	UserJpaEntity toEntity(User user);
}
