package com.haroldsoftware.template.backend.domain.services.companies.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.AssignMeToCompanyRequest;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.UserCompanyAssignmentResponse;
import com.haroldsoftware.template.backend.domain.services.companies.application.service.CompanyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/companies")
@PreAuthorize("hasAnyRole('VENDEDOR','EMPRESA')")
@CrossOrigin(origins="http://localhost:5173")
public class CompanySelfController {

	private final CompanyService companyService;

	public CompanySelfController(CompanyService companyService) {
		this.companyService = companyService;
	}

	@PostMapping("/assign-me")
	public ResponseEntity<?> assignMe(Authentication authentication, @Valid @RequestBody AssignMeToCompanyRequest request) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			UserCompanyAssignmentResponse response = companyService.assignMeToCompany(claims, request);
			return ResponseEntity.ok(response);
		} catch (RuntimeException ex) {
			throw companyService.mapToHttpException(ex);
		}
	}

	@GetMapping("/my-company")
	public ResponseEntity<?> myCompany(Authentication authentication) {
		try {
			JwtClaims claims = (JwtClaims) authentication.getPrincipal();
			return ResponseEntity.ok(companyService.myCompany(claims));
		} catch (RuntimeException ex) {
			throw companyService.mapToHttpException(ex);
		}
	}
}
