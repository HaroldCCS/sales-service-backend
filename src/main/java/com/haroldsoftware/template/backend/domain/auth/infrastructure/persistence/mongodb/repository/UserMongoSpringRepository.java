package com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.mongodb.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.haroldsoftware.template.backend.domain.auth.infrastructure.persistence.mongodb.document.UserMongoDocument;

public interface UserMongoSpringRepository extends MongoRepository<UserMongoDocument, String> {
	Optional<UserMongoDocument> findByEmail(String email);
}
