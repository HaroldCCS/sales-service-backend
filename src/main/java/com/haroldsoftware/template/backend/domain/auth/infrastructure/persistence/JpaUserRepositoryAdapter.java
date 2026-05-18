package com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence;

import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.haroldsoftware.template.backend.domain.auth.application.mapper.UserJpaMapper;
import com.haroldsoftware.template.backend.domain.auth.domain.model.User;
import com.haroldsoftware.template.backend.domain.auth.domain.repository.UserRepository;
import com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.jpa.repository.UserJpaSpringRepository;

@Repository
@ConditionalOnProperty(name = "persistence.type", havingValue = "sql", matchIfMissing = true)
public class JpaUserRepositoryAdapter implements UserRepository {

	private final UserJpaSpringRepository springRepository;
	private final UserJpaMapper mapper;

	public JpaUserRepositoryAdapter(UserJpaSpringRepository springRepository, UserJpaMapper mapper) {
		this.springRepository = springRepository;
		this.mapper = mapper;
	}

	@Override
	public User save(User user) {
		var saved = springRepository.save(mapper.toEntity(user));
		return mapper.toDomain(saved);
	}

	@Override
	public Optional<User> findByEmail(String email) {
		return springRepository.findByEmail(email).map(mapper::toDomain);
	}

	@Override
	public Optional<User> findById(String id) {
		return springRepository.findById(id).map(mapper::toDomain);
	}

	@Override
	public Page<User> findAll(Pageable pageable) {
		return springRepository.findAll(pageable).map(mapper::toDomain);
	}
}
