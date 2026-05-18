package com.haroldsoftware.template.backend.domain.services.companies.infrastructure.persistence.mongodb.document;

import java.time.OffsetDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "user_company_assignments")
public class UserCompanyAssignmentMongoDocument {
	@Id
	private String id;

	@Indexed(unique = true)
	private String userId;

	private String role;

	private String companyId;

	@CreatedDate
	private OffsetDateTime createdAt;

	@LastModifiedDate
	private OffsetDateTime updatedAt;
}
