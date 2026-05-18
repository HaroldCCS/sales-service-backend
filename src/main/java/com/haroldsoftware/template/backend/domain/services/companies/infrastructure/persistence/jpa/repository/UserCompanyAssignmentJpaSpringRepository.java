package com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.jpa.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.jpa.entity.UserCompanyAssignmentJpaEntity;

public interface UserCompanyAssignmentJpaSpringRepository extends JpaRepository<UserCompanyAssignmentJpaEntity, String> {
	Optional<UserCompanyAssignmentJpaEntity> findByUserId(String userId);

	List<UserCompanyAssignmentJpaEntity> findByCompanyId(String companyId);
}
