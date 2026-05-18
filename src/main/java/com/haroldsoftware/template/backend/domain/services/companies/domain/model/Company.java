package com.haroldsoftware.template.backend.domain.services.companies.domain.model;

import java.time.OffsetDateTime;

import lombok.Data;

@Data
public class Company {
	private String id;
	private String name;
	private OffsetDateTime createdAt;
	private OffsetDateTime updatedAt;
}
