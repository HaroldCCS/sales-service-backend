package com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.mongodb.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.mongodb.document.SaleMongoDocument;

public interface SaleMongoSpringRepository extends MongoRepository<SaleMongoDocument, String> {
	Page<SaleMongoDocument> findByEmpresaId(String empresaId, Pageable pageable);

	Page<SaleMongoDocument> findByVendedorId(String vendedorId, Pageable pageable);
}
