package com.haroldsoftware.template.backend.domain.services.dashboard.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.dashboard.application.service.DashboardService;

@RestController
@RequestMapping("/api/v1/company/dashboard")
@PreAuthorize("hasRole('EMPRESA')")
@CrossOrigin(origins="http://localhost:5173")
public class CompanyDashboardController {

	private final DashboardService dashboardService;

	public CompanyDashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}

	@GetMapping
	public ResponseEntity<?> summary(Authentication authentication) {
		JwtClaims claims = (JwtClaims) authentication.getPrincipal();
		return ResponseEntity.ok(dashboardService.companySummary(claims));
	}
}
