package com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence;

import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.haroldsoftware.template.backend.domain.services.companies.application.mapper.CompanyJpaMapper;
import com.haroldsoftware.template.backend.domain.services.companies.domain.model.Company;
import com.haroldsoftware.template.backend.domain.services.companies.domain.repository.CompanyRepository;
import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.jpa.repository.CompanyJpaSpringRepository;

@Repository
@ConditionalOnProperty(name = "persistence.type", havingValue = "sql", matchIfMissing = true)
public class JpaCompanyRepositoryAdapter implements CompanyRepository {

	private final CompanyJpaSpringRepository springRepository;
	private final CompanyJpaMapper mapper;

	public JpaCompanyRepositoryAdapter(CompanyJpaSpringRepository springRepository, CompanyJpaMapper mapper) {
		this.springRepository = springRepository;
		this.mapper = mapper;
	}

	@Override
	public Company save(Company company) {
		var saved = springRepository.save(mapper.toEntity(company));
		return mapper.toDomain(saved);
	}

	@Override
	public Optional<Company> findById(String id) {
		return springRepository.findById(id).map(mapper::toDomain);
	}

	@Override
	public Page<Company> findAll(Pageable pageable) {
		return springRepository.findAll(pageable).map(mapper::toDomain);
	}

	@Override
	public void deleteById(String id) {
		springRepository.deleteById(id);
	}
}
