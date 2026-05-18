package com.haroldsoftware.template.backend.domain.auth.domain.model;

import lombok.Data;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class User {
	private String id;
	private String email;
	private String passwordHash;
	private String fullName;
	private String avatarUrl;
	private String phoneCountryCode;
	private String phoneNumber;
	private OffsetDateTime createdAt;
	private OffsetDateTime updatedAt;
	private boolean enabled = true;
	private List<RolEnum> roles = new ArrayList<>();
	private RolEnum activeRole;
}
