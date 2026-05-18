package com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence;

import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;

import com.haroldsoftware.template.backend.domain.auth.application.mapper.UserMongoMapper;
import com.haroldsoftware.template.backend.domain.auth.domain.model.User;
import com.haroldsoftware.template.backend.domain.auth.domain.repository.UserRepository;
import com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.mongodb.repository.UserMongoSpringRepository;

@Repository
@ConditionalOnProperty(name = "persistence.type", havingValue = "mongodb")
public class MongoUserRepositoryAdapter implements UserRepository {

	private final UserMongoSpringRepository springRepository;
	private final UserMongoMapper mapper;

	public MongoUserRepositoryAdapter(UserMongoSpringRepository springRepository, UserMongoMapper mapper) {
		this.springRepository = springRepository;
		this.mapper = mapper;
	}

	@Override
	public User save(User user) {
		var saved = springRepository.save(mapper.toDocument(user));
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
		var page = springRepository.findAll(pageable);
		var content = page.getContent().stream().map(mapper::toDomain).toList();
		return PageableExecutionUtils.getPage(content, pageable, page::getTotalElements);
	}
}
