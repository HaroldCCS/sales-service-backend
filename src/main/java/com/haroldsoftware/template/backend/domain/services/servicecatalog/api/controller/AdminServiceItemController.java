package com.haroldsoftware.template.backend.domain.services.servicecatalog.api.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.haroldsoftware.template.backend.domain.services.common.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto.ServiceItemCreateRequest;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto.ServiceItemUpdateRequest;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.application.service.ServiceItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/admin/services")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins="http://localhost:5173")
public class AdminServiceItemController {

	private final ServiceItemService serviceItemService;

	public AdminServiceItemController(ServiceItemService serviceItemService) {
		this.serviceItemService = serviceItemService;
	}

	@GetMapping
	public ResponseEntity<?> list(Pageable pageable) {
		return ResponseEntity.ok(serviceItemService.adminList(pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> get(@PathVariable String id) {
		return ResponseEntity.ok(serviceItemService.adminGet(id));
	}

	@PostMapping
	public ResponseEntity<?> create(@Valid @RequestBody ServiceItemCreateRequest request) {
		return ResponseEntity.ok(serviceItemService.adminCreate(request));
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody ServiceItemUpdateRequest request) {
		try {
			MessageResponse response = serviceItemService.adminUpdate(id, request);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw serviceItemService.mapToHttpException(ex);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable String id) {
		try {
			MessageResponse response = serviceItemService.adminDelete(id);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw serviceItemService.mapToHttpException(ex);
		}
	}
}
