package com.haroldsoftware.template.backend.domain.auth.domain.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.haroldsoftware.template.backend.domain.auth.domain.model.User;

public interface UserRepository {
	User save(User user);

	Optional<User> findByEmail(String email);

	Optional<User> findById(String id);

	Page<User> findAll(Pageable pageable);
}
