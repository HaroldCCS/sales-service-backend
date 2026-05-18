package com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence;

import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.application.mapper.ServiceItemJpaMapper;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceItem;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.repository.ServiceItemRepository;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.jpa.repository.ServiceItemJpaSpringRepository;

@Repository
@ConditionalOnProperty(name = "persistence.type", havingValue = "sql", matchIfMissing = true)
public class JpaServiceItemRepositoryAdapter implements ServiceItemRepository {

	private final ServiceItemJpaSpringRepository springRepository;
	private final ServiceItemJpaMapper mapper;

	public JpaServiceItemRepositoryAdapter(ServiceItemJpaSpringRepository springRepository, ServiceItemJpaMapper mapper) {
		this.springRepository = springRepository;
		this.mapper = mapper;
	}

	@Override
	public ServiceItem save(ServiceItem service) {
		var saved = springRepository.save(mapper.toEntity(service));
		return mapper.toDomain(saved);
	}

	@Override
	public Optional<ServiceItem> findById(String id) {
		return springRepository.findById(id).map(mapper::toDomain);
	}

	@Override
	public Page<ServiceItem> findAll(Pageable pageable) {
		return springRepository.findAll(pageable).map(mapper::toDomain);
	}

	@Override
	public Page<ServiceItem> findByCompanyId(String companyId, Pageable pageable) {
		return springRepository.findByCompanyId(companyId, pageable).map(mapper::toDomain);
	}

	@Override
	public void deleteById(String id) {
		springRepository.deleteById(id);
	}
}
