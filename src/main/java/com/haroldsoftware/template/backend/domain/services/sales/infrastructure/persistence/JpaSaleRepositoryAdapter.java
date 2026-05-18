package com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence;

import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.haroldsoftware.template.backend.domain.services.sales.application.mapper.SaleJpaMapper;
import com.haroldsoftware.template.backend.domain.services.sales.domain.model.Sale;
import com.haroldsoftware.template.backend.domain.services.sales.domain.repository.SaleRepository;
import com.haroldsoftware.template.backend.domain.services.sales.infrastructure.persistence.jpa.repository.SaleJpaSpringRepository;

@Repository
@ConditionalOnProperty(name = "persistence.type", havingValue = "sql", matchIfMissing = true)
public class JpaSaleRepositoryAdapter implements SaleRepository {

	private final SaleJpaSpringRepository springRepository;
	private final SaleJpaMapper mapper;

	public JpaSaleRepositoryAdapter(SaleJpaSpringRepository springRepository, SaleJpaMapper mapper) {
		this.springRepository = springRepository;
		this.mapper = mapper;
	}

	@Override
	public Sale save(Sale sale) {
		var saved = springRepository.save(mapper.toEntity(sale));
		return mapper.toDomain(saved);
	}

	@Override
	public Optional<Sale> findById(String id) {
		return springRepository.findById(id).map(mapper::toDomain);
	}

	@Override
	public Page<Sale> findAll(Pageable pageable) {
		return springRepository.findAll(pageable).map(mapper::toDomain);
	}

	@Override
	public Page<Sale> findByEmpresaId(String empresaId, Pageable pageable) {
		return springRepository.findByEmpresaId(empresaId, pageable).map(mapper::toDomain);
	}

	@Override
	public Page<Sale> findByVendedorId(String vendedorId, Pageable pageable) {
		return springRepository.findByVendedorId(vendedorId, pageable).map(mapper::toDomain);
	}
}
