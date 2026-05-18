package com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.jpa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.jpa.entity.UserJpaEntity;

public interface UserJpaSpringRepository extends JpaRepository<UserJpaEntity, String> {
	Optional<UserJpaEntity> findByEmail(String email);
}
