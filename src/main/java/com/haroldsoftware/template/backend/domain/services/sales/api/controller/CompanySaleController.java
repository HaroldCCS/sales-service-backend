package com.haroldsoftware.template.backend.domain.services.sales.api.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.common.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.services.sales.application.service.SaleService;

@RestController
@RequestMapping("/api/v1/company/sales")
@PreAuthorize("hasRole('EMPRESA')")
@CrossOrigin(origins="http://localhost:5173")
public class CompanySaleController {

	private final SaleService saleService;

	public CompanySaleController(SaleService saleService) {
		this.saleService = saleService;
	}

	@GetMapping
	public ResponseEntity<?> list(Authentication authentication, Pageable pageable) {
		JwtClaims claims = (JwtClaims) authentication.getPrincipal();
		return ResponseEntity.ok(saleService.companyList(claims, pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> get(Authentication authentication, @PathVariable String id) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			return ResponseEntity.ok(saleService.companyGet(claims, id));
		} catch (RuntimeException ex) {
			throw saleService.mapToHttpException(ex);
		}
	}

	@PostMapping("/{id}/approve")
	public ResponseEntity<?> approve(Authentication authentication, @PathVariable String id) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			MessageResponse response = saleService.companyApprove(claims, id);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw saleService.mapToHttpException(ex);
		}
	}

	@PostMapping("/{id}/deny")
	public ResponseEntity<?> deny(Authentication authentication, @PathVariable String id) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			MessageResponse response = saleService.companyDeny(claims, id);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw saleService.mapToHttpException(ex);
		}
	}
}
