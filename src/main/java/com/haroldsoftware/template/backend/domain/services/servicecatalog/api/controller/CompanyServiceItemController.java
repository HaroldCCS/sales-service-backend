package com.haroldsoftware.template.backend.domain.services.servicecatalog.api.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.common.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto.ServiceItemCreateForMyCompanyRequest;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto.ServiceItemUpdateRequest;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.application.service.ServiceItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/company/services")
@PreAuthorize("hasRole('EMPRESA')")
@CrossOrigin(origins="http://localhost:5173")
public class CompanyServiceItemController {

	private final ServiceItemService serviceItemService;

	public CompanyServiceItemController(ServiceItemService serviceItemService) {
		this.serviceItemService = serviceItemService;
	}

	@GetMapping
	public ResponseEntity<?> list(Authentication authentication, Pageable pageable) {
		JwtClaims claims = (JwtClaims) authentication.getPrincipal();
		return ResponseEntity.ok(serviceItemService.companyList(claims, pageable));
	}

	@PostMapping
	public ResponseEntity<?> create(Authentication authentication, @Valid @RequestBody ServiceItemCreateForMyCompanyRequest request) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			return ResponseEntity.ok(serviceItemService.companyCreate(claims, request));
		} catch (RuntimeException ex) {
			throw serviceItemService.mapToHttpException(ex);
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update(Authentication authentication, @PathVariable String id,
											  @Valid @RequestBody ServiceItemUpdateRequest request) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			MessageResponse response = serviceItemService.companyUpdate(claims, id, request);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw serviceItemService.mapToHttpException(ex);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(Authentication authentication, @PathVariable String id) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			MessageResponse response = serviceItemService.companyDelete(claims, id);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw serviceItemService.mapToHttpException(ex);
		}
	}
}
