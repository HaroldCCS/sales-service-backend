package com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence;

import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.application.mapper.ServiceItemMongoMapper;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceItem;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.repository.ServiceItemRepository;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.infrastructure.persistence.mongodb.repository.ServiceItemMongoSpringRepository;

@Repository
@ConditionalOnProperty(name = "persistence.type", havingValue = "mongodb")
public class MongoServiceItemRepositoryAdapter implements ServiceItemRepository {

	private final ServiceItemMongoSpringRepository springRepository;
	private final ServiceItemMongoMapper mapper;

	public MongoServiceItemRepositoryAdapter(ServiceItemMongoSpringRepository springRepository, ServiceItemMongoMapper mapper) {
		this.springRepository = springRepository;
		this.mapper = mapper;
	}

	@Override
	public ServiceItem save(ServiceItem service) {
		var saved = springRepository.save(mapper.toDocument(service));
		return mapper.toDomain(saved);
	}

	@Override
	public Optional<ServiceItem> findById(String id) {
		return springRepository.findById(id).map(mapper::toDomain);
	}

	@Override
	public Page<ServiceItem> findAll(Pageable pageable) {
		var page = springRepository.findAll(pageable);
		var content = page.getContent().stream().map(mapper::toDomain).toList();
		return PageableExecutionUtils.getPage(content, pageable, page::getTotalElements);
	}

	@Override
	public Page<ServiceItem> findByCompanyId(String companyId, Pageable pageable) {
		var page = springRepository.findByCompanyId(companyId, pageable);
		var content = page.getContent().stream().map(mapper::toDomain).toList();
		return PageableExecutionUtils.getPage(content, pageable, page::getTotalElements);
	}

	@Override
	public void deleteById(String id) {
		springRepository.deleteById(id);
	}
}
