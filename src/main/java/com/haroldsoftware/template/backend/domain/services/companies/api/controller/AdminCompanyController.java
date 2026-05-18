package com.haroldsoftware.template.backend.domain.services.companies.api.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.haroldsoftware.template.backend.domain.services.common.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.CompanyCreateRequest;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.CompanyUpdateRequest;
import com.haroldsoftware.template.backend.domain.services.companies.application.service.CompanyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/admin/companies")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins="http://localhost:5173")
public class AdminCompanyController {

	private final CompanyService companyService;

	public AdminCompanyController(CompanyService companyService) {
		this.companyService = companyService;
	}

	@GetMapping
	public ResponseEntity<?> listCompanies(Pageable pageable) {
		return ResponseEntity.ok(companyService.listCompanies(pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getCompany(@PathVariable String id) {
		return ResponseEntity.ok(companyService.getCompany(id));
	}

	@GetMapping("/{id}/detail")
	public ResponseEntity<?> getCompanyDetail(@PathVariable String id) {
		return ResponseEntity.ok(companyService.getCompanyDetail(id));
	}

	@PostMapping
	public ResponseEntity<?> createCompany(@Valid @RequestBody CompanyCreateRequest request) {
		return ResponseEntity.ok(companyService.createCompany(request));
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateCompany(@PathVariable String id, @Valid @RequestBody CompanyUpdateRequest request) {
		try {
			MessageResponse response = companyService.updateCompany(id, request);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw companyService.mapToHttpException(ex);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCompany(@PathVariable String id) {
		try {
			MessageResponse response = companyService.deleteCompany(id);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw companyService.mapToHttpException(ex);
		}
	}
}
