package com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.mongodb.document;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document(collection = "users")
@Data
public class UserMongoDocument {
	@Id
	private String id;

	private String email;

	private String passwordHash;

	private String fullName;

	private String avatarUrl;

	private String phoneCountryCode;

	private String phoneNumber;

	@CreatedDate
	private OffsetDateTime createdAt;

	@LastModifiedDate
	private OffsetDateTime updatedAt;

	private boolean enabled = true;

	private List<String> roles = new ArrayList<>();

	private String activeRole;
}
