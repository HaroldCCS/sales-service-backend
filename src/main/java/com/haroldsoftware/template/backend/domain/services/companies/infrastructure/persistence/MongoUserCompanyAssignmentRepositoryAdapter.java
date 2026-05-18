package com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import com.haroldsoftware.template.backend.domain.services.companies.application.mapper.UserCompanyAssignmentMongoMapper;
import com.haroldsoftware.template.backend.domain.services.companies.domain.model.UserCompanyAssignment;
import com.haroldsoftware.template.backend.domain.services.companies.domain.repository.UserCompanyAssignmentRepository;
import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.mongodb.repository.UserCompanyAssignmentMongoSpringRepository;

@Repository
@ConditionalOnProperty(name = "persistence.type", havingValue = "mongodb")
public class MongoUserCompanyAssignmentRepositoryAdapter implements UserCompanyAssignmentRepository {

	private final UserCompanyAssignmentMongoSpringRepository springRepository;
	private final UserCompanyAssignmentMongoMapper mapper;

	public MongoUserCompanyAssignmentRepositoryAdapter(UserCompanyAssignmentMongoSpringRepository springRepository,
													 UserCompanyAssignmentMongoMapper mapper) {
		this.springRepository = springRepository;
		this.mapper = mapper;
	}

	@Override
	public UserCompanyAssignment save(UserCompanyAssignment assignment) {
		var saved = springRepository.save(mapper.toDocument(assignment));
		return mapper.toDomain(saved);
	}

	@Override
	public Optional<UserCompanyAssignment> findByUserId(String userId) {
		return springRepository.findByUserId(userId).map(mapper::toDomain);
	}

	@Override
	public List<UserCompanyAssignment> findByCompanyId(String companyId) {
		return springRepository.findByCompanyId(companyId).stream().map(mapper::toDomain).toList();
	}

	@Override
	public void deleteById(String id) {
		springRepository.deleteById(id);
	}
}
