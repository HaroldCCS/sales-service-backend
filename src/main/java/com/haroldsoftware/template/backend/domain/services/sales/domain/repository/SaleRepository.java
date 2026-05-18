package com.haroldsoftware.template.backend.domain.services.sales.domain.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.haroldsoftware.template.backend.domain.services.sales.domain.model.Sale;

public interface SaleRepository {
	Sale save(Sale sale);

	Optional<Sale> findById(String id);

	Page<Sale> findAll(Pageable pageable);

	Page<Sale> findByEmpresaId(String empresaId, Pageable pageable);

	Page<Sale> findByVendedorId(String vendedorId, Pageable pageable);
}
