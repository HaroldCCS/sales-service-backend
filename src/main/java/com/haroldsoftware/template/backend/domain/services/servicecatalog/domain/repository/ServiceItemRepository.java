package com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceItem;

public interface ServiceItemRepository {
	ServiceItem save(ServiceItem service);

	Optional<ServiceItem> findById(String id);

	Page<ServiceItem> findAll(Pageable pageable);

	Page<ServiceItem> findByCompanyId(String companyId, Pageable pageable);

	void deleteById(String id);
}
