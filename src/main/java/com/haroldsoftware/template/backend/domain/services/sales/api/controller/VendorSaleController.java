package com.haroldsoftware.template.backend.domain.services.sales.api.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.sales.api.dto.SaleCreateRequest;
import com.haroldsoftware.template.backend.domain.services.sales.application.service.SaleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/vendor/sales")
@PreAuthorize("hasRole('VENDEDOR')")
@CrossOrigin(origins="http://localhost:5173")
public class VendorSaleController {

	private final SaleService saleService;

	public VendorSaleController(SaleService saleService) {
		this.saleService = saleService;
	}

	@GetMapping
	public ResponseEntity<?> list(Authentication authentication, Pageable pageable) {
		JwtClaims claims = (JwtClaims) authentication.getPrincipal();
		return ResponseEntity.ok(saleService.vendorList(claims, pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> get(Authentication authentication, @PathVariable String id) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			return ResponseEntity.ok(saleService.vendorGet(claims, id));
		} catch (RuntimeException ex) {
			throw saleService.mapToHttpException(ex);
		}
	}

	@PostMapping
	public ResponseEntity<?> create(Authentication authentication, @Valid @RequestBody SaleCreateRequest request) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			return ResponseEntity.ok(saleService.vendorCreate(claims, request));
		} catch (RuntimeException ex) {
			throw saleService.mapToHttpException(ex);
		}
	}
}
