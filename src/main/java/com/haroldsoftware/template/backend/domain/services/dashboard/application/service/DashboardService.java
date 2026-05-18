package com.haroldsoftware.template.backend.domain.services.dashboard.application.service;

import java.math.BigDecimal;

import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.companies.domain.repository.UserCompanyAssignmentRepository;
import com.haroldsoftware.template.backend.domain.services.dashboard.api.dto.DashboardSummaryResponse;
import com.haroldsoftware.template.backend.domain.services.sales.domain.model.Sale;
import com.haroldsoftware.template.backend.domain.services.sales.domain.model.SaleStatus;
import com.haroldsoftware.template.backend.domain.services.sales.domain.repository.SaleRepository;

@Service
public class DashboardService {

	private static final String ROLE_EMPRESA = "EMPRESA";
	private static final String ROLE_VENDEDOR = "VENDEDOR";

	private final SaleRepository saleRepository;
	private final UserCompanyAssignmentRepository assignmentRepository;

	public DashboardService(SaleRepository saleRepository, UserCompanyAssignmentRepository assignmentRepository) {
		this.saleRepository = saleRepository;
		this.assignmentRepository = assignmentRepository;
	}

	public DashboardSummaryResponse adminSummary() {
		var sales = saleRepository.findAll(Pageable.unpaged()).getContent();
		return summarize(sales);
	}

	public DashboardSummaryResponse companySummary(JwtClaims claims) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_EMPRESA);
		var sales = saleRepository.findByEmpresaId(companyId, Pageable.unpaged()).getContent();
		return summarize(sales);
	}

	public DashboardSummaryResponse vendorSummary(JwtClaims claims) {
		ensureRoleOrThrow(claims, ROLE_VENDEDOR);
		var sales = saleRepository.findByVendedorId(claims.userId(), Pageable.unpaged()).getContent();
		return summarize(sales);
	}

	private DashboardSummaryResponse summarize(java.util.List<Sale> sales) {
		long total = sales.size();
		long aprobadas = sales.stream().filter(s -> s.getEstado() == SaleStatus.APROBADA).count();
		long pendientes = sales.stream().filter(s -> s.getEstado() == SaleStatus.PENDIENTE).count();
		long negadas = sales.stream().filter(s -> s.getEstado() == SaleStatus.NEGADA).count();

		BigDecimal totalPrecio = sales.stream()
				.filter(s -> s.getEstado() == SaleStatus.APROBADA)
				.map(Sale::getPrecio)
				.filter(v -> v != null)
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		BigDecimal totalComision = sales.stream()
				.filter(s -> s.getEstado() == SaleStatus.APROBADA)
				.map(Sale::getComisionVendedor)
				.filter(v -> v != null)
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		BigDecimal totalFee = sales.stream()
				.filter(s -> s.getEstado() == SaleStatus.APROBADA)
				.map(Sale::getFeeMensualista)
				.filter(v -> v != null)
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		return new DashboardSummaryResponse(total, aprobadas, pendientes, negadas, totalPrecio, totalComision, totalFee);
	}

	private String resolveCompanyIdOrThrow(JwtClaims claims, String requiredRole) {
		ensureRoleOrThrow(claims, requiredRole);

		var assignment = assignmentRepository.findByUserId(claims.userId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User is not assigned to a company"));

		if (!requiredRole.equalsIgnoreCase(assignment.getRole())) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User role does not match assignment role");
		}

		return assignment.getCompanyId();
	}

	private void ensureRoleOrThrow(JwtClaims claims, String requiredRole) {
		if (claims == null || claims.userId() == null) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized");
		}
		if (claims.activeRole() == null || !requiredRole.equalsIgnoreCase(claims.activeRole())) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Role not allowed");
		}
	}
}
