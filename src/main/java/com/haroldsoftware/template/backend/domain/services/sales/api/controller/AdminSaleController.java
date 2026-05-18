package com.haroldsoftware.template.backend.domain.services.sales.api.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.haroldsoftware.template.backend.domain.services.sales.application.service.SaleService;

@RestController
@RequestMapping("/api/v1/admin/sales")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins="http://localhost:5173")
public class AdminSaleController {

	private final SaleService saleService;

	public AdminSaleController(SaleService saleService) {
		this.saleService = saleService;
	}

	@GetMapping
	public ResponseEntity<?> list(Pageable pageable) {
		return ResponseEntity.ok(saleService.adminList(pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> get(@PathVariable String id) {
		return ResponseEntity.ok(saleService.adminGet(id));
	}
}
