package com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence;

import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;

import com.haroldsoftware.template.backend.domain.services.sales.application.mapper.SaleMongoMapper;
import com.haroldsoftware.template.backend.domain.services.sales.domain.model.Sale;
import com.haroldsoftware.template.backend.domain.services.sales.domain.repository.SaleRepository;
import com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.mongodb.repository.SaleMongoSpringRepository;

@Repository
@ConditionalOnProperty(name = "persistence.type", havingValue = "mongodb")
public class MongoSaleRepositoryAdapter implements SaleRepository {

	private final SaleMongoSpringRepository springRepository;
	private final SaleMongoMapper mapper;

	public MongoSaleRepositoryAdapter(SaleMongoSpringRepository springRepository, SaleMongoMapper mapper) {
		this.springRepository = springRepository;
		this.mapper = mapper;
	}

	@Override
	public Sale save(Sale sale) {
		var saved = springRepository.save(mapper.toDocument(sale));
		return mapper.toDomain(saved);
	}

	@Override
	public Optional<Sale> findById(String id) {
		return springRepository.findById(id).map(mapper::toDomain);
	}

	@Override
	public Page<Sale> findAll(Pageable pageable) {
		var page = springRepository.findAll(pageable);
		var content = page.getContent().stream().map(mapper::toDomain).toList();
		return PageableExecutionUtils.getPage(content, pageable, page::getTotalElements);
	}

	@Override
	public Page<Sale> findByEmpresaId(String empresaId, Pageable pageable) {
		var page = springRepository.findByEmpresaId(empresaId, pageable);
		var content = page.getContent().stream().map(mapper::toDomain).toList();
		return PageableExecutionUtils.getPage(content, pageable, page::getTotalElements);
	}

	@Override
	public Page<Sale> findByVendedorId(String vendedorId, Pageable pageable) {
		var page = springRepository.findByVendedorId(vendedorId, pageable);
		var content = page.getContent().stream().map(mapper::toDomain).toList();
		return PageableExecutionUtils.getPage(content, pageable, page::getTotalElements);
	}
}
