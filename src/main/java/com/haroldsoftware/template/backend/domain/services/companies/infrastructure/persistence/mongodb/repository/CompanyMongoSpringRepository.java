package com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.mongodb.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.mongodb.document.CompanyMongoDocument;

public interface CompanyMongoSpringRepository extends MongoRepository<CompanyMongoDocument, String> {
}
