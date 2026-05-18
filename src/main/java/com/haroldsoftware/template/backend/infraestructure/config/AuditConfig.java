package com.haroldsoftware.template.backend.infraestructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.auditing.DateTimeProvider;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Optional;

@Configuration
@EnableMongoAuditing(dateTimeProviderRef = "bogotaDateTimeProvider")
public class AuditConfig {

    @Bean
    public DateTimeProvider bogotaDateTimeProvider() {
        return () -> Optional.of(OffsetDateTime.now(ZoneId.of("America/Bogota")));
    }
}