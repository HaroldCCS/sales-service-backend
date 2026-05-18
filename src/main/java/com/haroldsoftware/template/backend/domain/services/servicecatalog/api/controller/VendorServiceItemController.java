package com.haroldsoftware.template.backend.domain.services.servicecatalog.api.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.application.service.ServiceItemService;

@RestController
@RequestMapping("/api/v1/vendor/services")
@PreAuthorize("hasRole('VENDEDOR')")
@CrossOrigin(origins="http://localhost:5173")
public class VendorServiceItemController {

	private final ServiceItemService serviceItemService;

	public VendorServiceItemController(ServiceItemService serviceItemService) {
		this.serviceItemService = serviceItemService;
	}

	@GetMapping
	public ResponseEntity<?> list(Authentication authentication, Pageable pageable) {
		JwtClaims claims = (JwtClaims) authentication.getPrincipal();
		return ResponseEntity.ok(serviceItemService.vendorList(claims, pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> get(Authentication authentication, @PathVariable String id) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			return ResponseEntity.ok(serviceItemService.vendorGet(claims, id));
		} catch (RuntimeException ex) {
			throw serviceItemService.mapToHttpException(ex);
		}
	}
}
