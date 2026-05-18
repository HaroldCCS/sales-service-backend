package com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.mongodb.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.mongodb.document.UserCompanyAssignmentMongoDocument;

public interface UserCompanyAssignmentMongoSpringRepository extends MongoRepository<UserCompanyAssignmentMongoDocument, String> {
	Optional<UserCompanyAssignmentMongoDocument> findByUserId(String userId);

	List<UserCompanyAssignmentMongoDocument> findByCompanyId(String companyId);
}
