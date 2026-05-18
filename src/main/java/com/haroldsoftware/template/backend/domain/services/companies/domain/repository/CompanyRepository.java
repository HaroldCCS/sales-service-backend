package com.haroldsoftware.template.backend.domain.services.companies.domain.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.haroldsoftware.template.backend.domain.services.companies.domain.model.Company;

public interface CompanyRepository {
	Company save(Company company);

	Optional<Company> findById(String id);

	Page<Company> findAll(Pageable pageable);

	void deleteById(String id);
}
