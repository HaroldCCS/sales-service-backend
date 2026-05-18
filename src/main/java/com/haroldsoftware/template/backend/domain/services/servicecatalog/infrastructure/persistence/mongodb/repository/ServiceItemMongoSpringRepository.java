package com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.mongodb.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.mongodb.document.ServiceItemMongoDocument;

public interface ServiceItemMongoSpringRepository extends MongoRepository<ServiceItemMongoDocument, String> {
	Page<ServiceItemMongoDocument> findByCompanyId(String companyId, Pageable pageable);
}
