package com.haroldsoftware.template.backend.domain.services.companies.api.dto;

import com.haroldsoftware.template.backend.domain.auth.domain.model.User;

import java.time.OffsetDateTime;
import java.util.List;

public record CompanyDetailResponse(
		String id,
		String name,
		OffsetDateTime createdAt,
		OffsetDateTime updatedAt,
		List<User> usuariosRolEmpresa,
		List<User> usuariosRolVendedor
) {
}
