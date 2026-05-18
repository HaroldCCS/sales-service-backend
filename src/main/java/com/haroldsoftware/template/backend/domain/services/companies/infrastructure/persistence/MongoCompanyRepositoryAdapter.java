package com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence;

import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;

import com.haroldsoftware.template.backend.domain.services.companies.application.mapper.CompanyMongoMapper;
import com.haroldsoftware.template.backend.domain.services.companies.domain.model.Company;
import com.haroldsoftware.template.backend.domain.services.companies.domain.repository.CompanyRepository;
import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.mongodb.repository.CompanyMongoSpringRepository;

@Repository
@ConditionalOnProperty(name = "persistence.type", havingValue = "mongodb")
public class MongoCompanyRepositoryAdapter implements CompanyRepository {

	private final CompanyMongoSpringRepository springRepository;
	private final CompanyMongoMapper mapper;

	public MongoCompanyRepositoryAdapter(CompanyMongoSpringRepository springRepository, CompanyMongoMapper mapper) {
		this.springRepository = springRepository;
		this.mapper = mapper;
	}

	@Override
	public Company save(Company company) {
		var saved = springRepository.save(mapper.toDocument(company));
		return mapper.toDomain(saved);
	}

	@Override
	public Optional<Company> findById(String id) {
		return springRepository.findById(id).map(mapper::toDomain);
	}

	@Override
	public Page<Company> findAll(Pageable pageable) {
		var page = springRepository.findAll(pageable);
		var content = page.getContent().stream().map(mapper::toDomain).toList();
		return PageableExecutionUtils.getPage(content, pageable, page::getTotalElements);
	}

	@Override
	public void deleteById(String id) {
		springRepository.deleteById(id);
	}
}
