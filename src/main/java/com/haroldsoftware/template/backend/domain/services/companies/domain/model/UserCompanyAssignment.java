package com.haroldsoftware.template.backend.domain.services.companies.domain.model;

import java.time.OffsetDateTime;

import lombok.Data;

@Data
public class UserCompanyAssignment {
	private String id;
	private String userId;
	private String role;
	private String companyId;
	private OffsetDateTime createdAt;
	private OffsetDateTime updatedAt;
}
