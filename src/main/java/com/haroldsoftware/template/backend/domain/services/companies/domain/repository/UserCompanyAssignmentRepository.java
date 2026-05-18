package com.haroldsoftware.template.backend.domain.services.companies.domain.repository;

import java.util.List;
import java.util.Optional;

import com.haroldsoftware.template.backend.domain.services.companies.domain.model.UserCompanyAssignment;

public interface UserCompanyAssignmentRepository {
	UserCompanyAssignment save(UserCompanyAssignment assignment);

	Optional<UserCompanyAssignment> findByUserId(String userId);

	List<UserCompanyAssignment> findByCompanyId(String companyId);

	void deleteById(String id);
}
