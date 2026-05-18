package com.haroldsoftware.template.backend.domain.services.companies.application.service;

import java.util.List;
import java.util.Optional;

import com.haroldsoftware.template.backend.domain.auth.domain.model.User;
import com.haroldsoftware.template.backend.domain.auth.domain.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.haroldsoftware.template.backend.domain.auth.application.security.JwtClaims;
import com.haroldsoftware.template.backend.domain.services.common.api.dto.MessageResponse;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.AssignMeToCompanyRequest;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.CompanyCreateRequest;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.CompanyDetailResponse;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.CompanyResponse;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.CompanyUpdateRequest;
import com.haroldsoftware.template.backend.domain.services.companies.api.dto.UserCompanyAssignmentResponse;
import com.haroldsoftware.template.backend.domain.services.companies.domain.exception.CompanyAccessDeniedException;
import com.haroldsoftware.template.backend.domain.services.companies.domain.exception.CompanyNotFoundException;
import com.haroldsoftware.template.backend.domain.services.companies.domain.exception.UserAlreadyAssignedToCompanyException;
import com.haroldsoftware.template.backend.domain.services.companies.domain.model.Company;
import com.haroldsoftware.template.backend.domain.services.companies.domain.model.UserCompanyAssignment;
import com.haroldsoftware.template.backend.domain.services.companies.domain.repository.CompanyRepository;
import com.haroldsoftware.template.backend.domain.services.companies.domain.repository.UserCompanyAssignmentRepository;

@Service
public class CompanyService {

	private static final String COMPANY_NOT_FOUND = "Company not found";
	private static final String ROLE_EMPRESA = "EMPRESA";
	private static final String ROLE_VENDEDOR = "VENDEDOR";

	private final CompanyRepository companyRepository;
	private final UserCompanyAssignmentRepository assignmentRepository;
	private final UserRepository userRepository;

	public CompanyService(CompanyRepository companyRepository, UserCompanyAssignmentRepository assignmentRepository, UserRepository userRepository) {
		this.companyRepository = companyRepository;
		this.assignmentRepository = assignmentRepository;
		this.userRepository = userRepository;
	}

	public Page<CompanyResponse> listCompanies(Pageable pageable) {
		Pageable sortedPageable = PageRequest.of(
				pageable.getPageNumber(),
				pageable.getPageSize(),
				Sort.by("createdAt").descending()
		);

		return companyRepository.findAll(sortedPageable)
				.map(c -> new CompanyResponse(c.getId(), c.getName(), c.getCreatedAt(), c.getUpdatedAt()));
	}

	public CompanyResponse getCompany(String id) {
		Company company = companyRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, COMPANY_NOT_FOUND));
		return new CompanyResponse(company.getId(), company.getName(), company.getCreatedAt(), company.getUpdatedAt());
	}

	public CompanyDetailResponse getCompanyDetail(String id) {
		Company company = companyRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, COMPANY_NOT_FOUND));

		var assignments = assignmentRepository.findByCompanyId(id);

		List<User> empresaUsers = assignments.stream()
				.filter(a -> ROLE_EMPRESA.equalsIgnoreCase(a.getRole()))
				.map(UserCompanyAssignment::getUserId)
				.map(userRepository::findById) // Retorna Stream<Optional<User>>
				.flatMap(Optional::stream)     // Convierte a Stream<User> filtrando los vacíos
				.toList();

		List<User> vendedorUsers = assignments.stream()
				.filter(a -> ROLE_VENDEDOR.equalsIgnoreCase(a.getRole()))
				.map(UserCompanyAssignment::getUserId)
				.map(userRepository::findById) // Retorna Stream<Optional<User>>
				.flatMap(Optional::stream)     // Convierte a Stream<User> filtrando los vacíos
				.toList();

		return new CompanyDetailResponse(
				company.getId(),
				company.getName(),
				company.getCreatedAt(),
				company.getUpdatedAt(),
				empresaUsers,
				vendedorUsers
		);
	}

	public CompanyResponse createCompany(CompanyCreateRequest request) {
		Company company = new Company();
		company.setName(request.name());
		Company saved = companyRepository.save(company);
		return new CompanyResponse(saved.getId(), saved.getName(), saved.getCreatedAt(), saved.getUpdatedAt());
	}

	public MessageResponse updateCompany(String id, CompanyUpdateRequest request) {
		Company company = companyRepository.findById(id)
				.orElseThrow(() -> new CompanyNotFoundException(COMPANY_NOT_FOUND));
		company.setName(request.name());
		companyRepository.save(company);
		return new MessageResponse("OK");
	}

	public MessageResponse deleteCompany(String id) {
		companyRepository.findById(id)
				.orElseThrow(() -> new CompanyNotFoundException(COMPANY_NOT_FOUND));
		companyRepository.deleteById(id);
		return new MessageResponse("OK");
	}

	public UserCompanyAssignmentResponse assignMeToCompany(JwtClaims claims, AssignMeToCompanyRequest request) {
		if (claims == null || claims.userId() == null) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized");
		}

		String activeRole = claims.activeRole();
		if (!(ROLE_VENDEDOR.equalsIgnoreCase(activeRole) || ROLE_EMPRESA.equalsIgnoreCase(activeRole))) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Role not allowed");
		}

		companyRepository.findById(request.companyId())
				.orElseThrow(() -> new CompanyNotFoundException(COMPANY_NOT_FOUND));

		assignmentRepository.findByUserId(claims.userId()).ifPresent(a -> {
			throw new UserAlreadyAssignedToCompanyException("User already assigned to a company");
		});

		UserCompanyAssignment assignment = new UserCompanyAssignment();
		assignment.setUserId(claims.userId());
		assignment.setCompanyId(request.companyId());
		assignment.setRole(activeRole.toUpperCase());

		UserCompanyAssignment saved = assignmentRepository.save(assignment);
		return new UserCompanyAssignmentResponse(
				saved.getId(),
				saved.getUserId(),
				saved.getRole(),
				saved.getCompanyId(),
				saved.getCreatedAt(),
				saved.getUpdatedAt()
		);
	}

	public CompanyDetailResponse myCompany(JwtClaims claims) {
		if (claims == null || claims.userId() == null) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized");
		}

		UserCompanyAssignment assignment = assignmentRepository.findByUserId(claims.userId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User is not assigned to a company"));

		String activeRole = claims.activeRole();
		if (!(ROLE_VENDEDOR.equalsIgnoreCase(activeRole) || ROLE_EMPRESA.equalsIgnoreCase(activeRole))) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Role not allowed");
		}

		if (!assignment.getRole().equalsIgnoreCase(activeRole)) {
			throw new CompanyAccessDeniedException("User role does not match assignment role");
		}

		return getCompanyDetail(assignment.getCompanyId());
	}

	public RuntimeException mapToHttpException(RuntimeException ex) {
		if (ex instanceof CompanyNotFoundException) {
			return new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
		}
		if (ex instanceof UserAlreadyAssignedToCompanyException) {
			return new ResponseStatusException(HttpStatus.CONFLICT, ex.getMessage(), ex);
		}
		if (ex instanceof CompanyAccessDeniedException) {
			return new ResponseStatusException(HttpStatus.FORBIDDEN, ex.getMessage(), ex);
		}
		return ex;
	}
}
