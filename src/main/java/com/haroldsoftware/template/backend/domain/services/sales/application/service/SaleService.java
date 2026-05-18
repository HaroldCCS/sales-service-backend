package com.haroldsoftware.template.backend.domain.services.sales.application.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.common.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.services.companies.domain.repository.UserCompanyAssignmentRepository;
import com.haroldsoftware.template.backend.domain.services.sales.api.dto.SaleCreateRequest;
import com.haroldsoftware.template.backend.domain.services.sales.api.dto.SaleResponse;
import com.haroldsoftware.template.backend.domain.services.sales.domain.exception.InvalidSaleStatusTransitionException;
import com.haroldsoftware.template.backend.domain.services.sales.domain.exception.SaleAccessDeniedException;
import com.haroldsoftware.template.backend.domain.services.sales.domain.exception.SaleNotFoundException;
import com.haroldsoftware.template.backend.domain.services.sales.domain.model.Sale;
import com.haroldsoftware.template.backend.domain.services.sales.domain.model.SaleStatus;
import com.haroldsoftware.template.backend.domain.services.sales.domain.repository.SaleRepository;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.exception.ServiceNotFoundException;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceItem;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.repository.ServiceItemRepository;

@Service
public class SaleService {

	private static final String ROLE_EMPRESA = "EMPRESA";
	private static final String ROLE_VENDEDOR = "VENDEDOR";
	private static final String SALE_NOT_FOUND = "Sale not found";
	private static final String SORT_CREATED_AT = "createdAt";

	private final SaleRepository saleRepository;
	private final ServiceItemRepository serviceItemRepository;
	private final UserCompanyAssignmentRepository assignmentRepository;

	public SaleService(SaleRepository saleRepository,
					ServiceItemRepository serviceItemRepository,
					UserCompanyAssignmentRepository assignmentRepository) {
		this.saleRepository = saleRepository;
		this.serviceItemRepository = serviceItemRepository;
		this.assignmentRepository = assignmentRepository;
	}

	public Page<SaleResponse> adminList(Pageable pageable) {
		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(SORT_CREATED_AT).descending()
		);
		return saleRepository.findAll(sortedPageable).map(this::toResponse);
	}

	public SaleResponse adminGet(String id) {
		Sale sale = saleRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, SALE_NOT_FOUND));
		return toResponse(sale);
	}

	public SaleResponse vendorCreate(JwtClaims claims, SaleCreateRequest request) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_VENDEDOR);

		ServiceItem service = serviceItemRepository.findById(request.servicioId())
				.orElseThrow(() -> new ServiceNotFoundException("Service not found"));

		if (!companyId.equals(service.getCompanyId())) {
			throw new SaleAccessDeniedException("Service does not belong to company");
		}

		Sale sale = new Sale();
		sale.setNombreCliente(request.nombreCliente());
		sale.setVendedorId(claims.userId());
		sale.setEmpresaId(companyId);
		sale.setServicioId(service.getId());
		sale.setPrecio(service.getPrecio());
		sale.setComisionVendedor(service.getComisionVendedor());
		sale.setFeeMensualista(service.getFeeMensualista());
		sale.setEstado(SaleStatus.PENDIENTE);

		Sale saved = saleRepository.save(sale);
		return toResponse(saved);
	}

	public Page<SaleResponse> vendorList(JwtClaims claims, Pageable pageable) {
		ensureRoleOrThrow(claims, ROLE_VENDEDOR);

		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(SORT_CREATED_AT).descending()
		);
		return saleRepository.findByVendedorId(claims.userId(), sortedPageable).map(this::toResponse);
	}

	public SaleResponse vendorGet(JwtClaims claims, String id) {
		ensureRoleOrThrow(claims, ROLE_VENDEDOR);
		Sale sale = saleRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, SALE_NOT_FOUND));

		if (!claims.userId().equals(sale.getVendedorId())) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Sale does not belong to vendor");
		}

		return toResponse(sale);
	}

	public Page<SaleResponse> companyList(JwtClaims claims, Pageable pageable) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_EMPRESA);

		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(SORT_CREATED_AT).descending()
		);
		return saleRepository.findByEmpresaId(companyId, sortedPageable).map(this::toResponse);
	}

	public SaleResponse companyGet(JwtClaims claims, String id) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_EMPRESA);
		Sale sale = saleRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, SALE_NOT_FOUND));

		if (!companyId.equals(sale.getEmpresaId())) {
			throw new SaleAccessDeniedException("Sale does not belong to company");
		}

		return toResponse(sale);
	}

	public MessageResponse companyApprove(JwtClaims claims, String id) {
		return companyUpdateStatus(claims, id, SaleStatus.APROBADA);
	}

	public MessageResponse companyDeny(JwtClaims claims, String id) {
		return companyUpdateStatus(claims, id, SaleStatus.NEGADA);
	}

	private MessageResponse companyUpdateStatus(JwtClaims claims, String id, SaleStatus targetStatus) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_EMPRESA);
		Sale sale = saleRepository.findById(id)
				.orElseThrow(() -> new SaleNotFoundException(SALE_NOT_FOUND));

		if (!companyId.equals(sale.getEmpresaId())) {
			throw new SaleAccessDeniedException("Sale does not belong to company");
		}

		if (sale.getEstado() != SaleStatus.PENDIENTE) {
			throw new InvalidSaleStatusTransitionException("Only PENDIENTE sales can be updated");
		}

		sale.setEstado(targetStatus);
		saleRepository.save(sale);
		return new MessageResponse("OK");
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

	private SaleResponse toResponse(Sale s) {
		return new SaleResponse(
				s.getId(),
				s.getNombreCliente(),
				s.getVendedorId(),
				s.getEmpresaId(),
				s.getServicioId(),
				s.getPrecio(),
				s.getComisionVendedor(),
				s.getFeeMensualista(),
				s.getEstado(),
				s.getCreatedAt(),
				s.getUpdatedAt()
		);
	}

	public RuntimeException mapToHttpException(RuntimeException ex) {
		if (ex instanceof SaleNotFoundException) {
			return new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
		}
		if (ex instanceof SaleAccessDeniedException) {
			return new ResponseStatusException(HttpStatus.FORBIDDEN, ex.getMessage(), ex);
		}
		if (ex instanceof InvalidSaleStatusTransitionException) {
			return new ResponseStatusException(HttpStatus.CONFLICT, ex.getMessage(), ex);
		}
		if (ex instanceof ServiceNotFoundException) {
			return new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
		}
		return ex;
	}
}
