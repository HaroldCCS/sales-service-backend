package com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.jpa.entity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Data
@Entity
@Table(name = "users")
public class UserJpaEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;

	private String email;

	private String passwordHash;

	private String fullName;

	private String avatarUrl;

	private String phoneCountryCode;

	private String phoneNumber;

	@CreationTimestamp
	@Column(updatable = false)
	private OffsetDateTime createdAt;

	@UpdateTimestamp
	private OffsetDateTime updatedAt;

	private boolean enabled = true;

	@ElementCollection(fetch = FetchType.EAGER)
	private List<String> roles = new ArrayList<>();

	private String activeRole;
}
