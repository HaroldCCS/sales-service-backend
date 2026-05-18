package com.haroldsoftware.template.backend.domain.services.servicecatalog.application.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.common.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.services.companies.domain.repository.CompanyRepository;
import com.haroldsoftware.template.backend.domain.services.companies.domain.repository.UserCompanyAssignmentRepository;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto.ServiceItemCreateForMyCompanyRequest;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto.ServiceItemCreateRequest;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto.ServiceItemResponse;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.api.dto.ServiceItemUpdateRequest;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.exception.ServiceAccessDeniedException;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.exception.ServiceNotFoundException;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.model.ServiceItem;
import com.haroldsoftware.template.backend.domain.services.servicecatalog.domain.repository.ServiceItemRepository;

@Service
public class ServiceItemService {

	private static final String ROLE_EMPRESA = "EMPRESA";
	private static final String ROLE_VENDEDOR = "VENDEDOR";
	private static final String SERVICE_NOT_FOUND = "Service not found";
	private static final String SORT_CREATED_AT = "createdAt";

	private final ServiceItemRepository serviceItemRepository;
	private final CompanyRepository companyRepository;
	private final UserCompanyAssignmentRepository assignmentRepository;

	public ServiceItemService(ServiceItemRepository serviceItemRepository,
							CompanyRepository companyRepository,
							UserCompanyAssignmentRepository assignmentRepository) {
		this.serviceItemRepository = serviceItemRepository;
		this.companyRepository = companyRepository;
		this.assignmentRepository = assignmentRepository;
	}

	public Page<ServiceItemResponse> adminList(Pageable pageable) {
		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(SORT_CREATED_AT).descending()
		);
		return serviceItemRepository.findAll(sortedPageable)
				.map(this::toResponse);
	}

	public ServiceItemResponse adminGet(String id) {
		ServiceItem service = serviceItemRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, SERVICE_NOT_FOUND));
		return toResponse(service);
	}

	public ServiceItemResponse adminCreate(ServiceItemCreateRequest request) {
		companyRepository.findById(request.companyId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company not found"));

		ServiceItem service = new ServiceItem();
		service.setCompanyId(request.companyId());
		service.setPrecio(request.precio());
		service.setComisionVendedor(request.comisionVendedor());
		service.setFeeMensualista(request.feeMensualista());
		service.setDescripcion(request.descripcion());
		service.setEstado(request.estado());

		ServiceItem saved = serviceItemRepository.save(service);
		return toResponse(saved);
	}

	public MessageResponse adminUpdate(String id, ServiceItemUpdateRequest request) {
		ServiceItem service = serviceItemRepository.findById(id)
				.orElseThrow(() -> new ServiceNotFoundException(SERVICE_NOT_FOUND));

		service.setPrecio(request.precio());
		service.setComisionVendedor(request.comisionVendedor());
		service.setFeeMensualista(request.feeMensualista());
		service.setDescripcion(request.descripcion());
		service.setEstado(request.estado());

		serviceItemRepository.save(service);
		return new MessageResponse("OK");
	}

	public MessageResponse adminDelete(String id) {
		serviceItemRepository.findById(id)
				.orElseThrow(() -> new ServiceNotFoundException(SERVICE_NOT_FOUND));
		serviceItemRepository.deleteById(id);
		return new MessageResponse("OK");
	}

	public Page<ServiceItemResponse> companyList(JwtClaims claims, Pageable pageable) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_EMPRESA);

		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(SORT_CREATED_AT).descending()
		);

		return serviceItemRepository.findByCompanyId(companyId, sortedPageable)
				.map(this::toResponse);
	}

	public ServiceItemResponse companyCreate(JwtClaims claims, ServiceItemCreateForMyCompanyRequest request) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_EMPRESA);

		ServiceItem service = new ServiceItem();
		service.setCompanyId(companyId);
		service.setPrecio(request.precio());
		service.setComisionVendedor(request.comisionVendedor());
		service.setFeeMensualista(request.feeMensualista());
		service.setDescripcion(request.descripcion());
		service.setEstado(request.estado());

		ServiceItem saved = serviceItemRepository.save(service);
		return toResponse(saved);
	}

	public MessageResponse companyUpdate(JwtClaims claims, String id, ServiceItemUpdateRequest request) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_EMPRESA);
		ServiceItem service = serviceItemRepository.findById(id)
				.orElseThrow(() -> new ServiceNotFoundException(SERVICE_NOT_FOUND));

		if (!companyId.equals(service.getCompanyId())) {
			throw new ServiceAccessDeniedException("Service does not belong to company");
		}

		service.setPrecio(request.precio());
		service.setComisionVendedor(request.comisionVendedor());
		service.setFeeMensualista(request.feeMensualista());
		service.setDescripcion(request.descripcion());
		service.setEstado(request.estado());

		serviceItemRepository.save(service);
		return new MessageResponse("OK");
	}

	public MessageResponse companyDelete(JwtClaims claims, String id) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_EMPRESA);
		ServiceItem service = serviceItemRepository.findById(id)
				.orElseThrow(() -> new ServiceNotFoundException(SERVICE_NOT_FOUND));

		if (!companyId.equals(service.getCompanyId())) {
			throw new ServiceAccessDeniedException("Service does not belong to company");
		}

		serviceItemRepository.deleteById(id);
		return new MessageResponse("OK");
	}

	public Page<ServiceItemResponse> vendorList(JwtClaims claims, Pageable pageable) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_VENDEDOR);

		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by(SORT_CREATED_AT).descending()
		);

		return serviceItemRepository.findByCompanyId(companyId, sortedPageable)
				.map(this::toResponse);
	}

	public ServiceItemResponse vendorGet(JwtClaims claims, String id) {
		String companyId = resolveCompanyIdOrThrow(claims, ROLE_VENDEDOR);
		ServiceItem service = serviceItemRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, SERVICE_NOT_FOUND));

		if (!companyId.equals(service.getCompanyId())) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Service does not belong to company");
		}

		return toResponse(service);
	}

	private String resolveCompanyIdOrThrow(JwtClaims claims, String requiredRole) {
		if (claims == null || claims.userId() == null) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized");
		}

		String activeRole = claims.activeRole();
		if (activeRole == null || !requiredRole.equalsIgnoreCase(activeRole)) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Role not allowed");
		}

		var assignment = assignmentRepository.findByUserId(claims.userId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User is not assigned to a company"));

		if (!requiredRole.equalsIgnoreCase(assignment.getRole())) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User role does not match assignment role");
		}

		return assignment.getCompanyId();
	}

	private ServiceItemResponse toResponse(ServiceItem s) {
		return new ServiceItemResponse(
				s.getId(),
				s.getCompanyId(),
				s.getPrecio(),
				s.getComisionVendedor(),
				s.getFeeMensualista(),
				s.getDescripcion(),
				s.getEstado(),
				s.getCreatedAt(),
				s.getUpdatedAt()
		);
	}

	public RuntimeException mapToHttpException(RuntimeException ex) {
		if (ex instanceof ServiceNotFoundException) {
			return new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
		}
		if (ex instanceof ServiceAccessDeniedException) {
			return new ResponseStatusException(HttpStatus.FORBIDDEN, ex.getMessage(), ex);
		}
		return ex;
	}
}
