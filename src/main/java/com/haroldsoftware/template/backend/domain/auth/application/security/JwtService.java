package com.haroldsoftware.template.backend.domain.auth.application.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.haroldsoftware.template.backend.domain.auth.domain.model.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private final SecretKey secretKey;
	private final long accessTokenExpirationMs;
	private final long refreshTokenExpirationMs;

	public JwtService(
			@Value("${jwt.secret}") String secret,
			@Value("${jwt.expiration}") long accessTokenExpirationMs,
			@Value("${jwt.refresh-expiration:2592000000}") long refreshTokenExpirationMs
	) {
		this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		this.accessTokenExpirationMs = accessTokenExpirationMs;
		this.refreshTokenExpirationMs = refreshTokenExpirationMs;
	}

	public String generateAccessToken(User user) {
		return generateToken(user, accessTokenExpirationMs, "access");
	}

	public String generateRefreshToken(User user) {
		return generateToken(user, refreshTokenExpirationMs, "refresh");
	}

	public JwtClaims parse(String token) {
		Claims claims = Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload();
		String userId = claims.getSubject();
		String email = claims.get("email", String.class);
		String activeRole = claims.get("active_role", String.class);
		String type = claims.get("type", String.class);
		@SuppressWarnings("unchecked")
		List<String> roles = (List<String>) claims.get("roles");
		return new JwtClaims(userId, email, activeRole, roles != null ? roles : List.of(), type);
	}

	private String generateToken(User user, long expirationMs, String type) {
		Date now = new Date();
		Date exp = new Date(now.getTime() + expirationMs);

		return Jwts.builder()
				.subject(user.getId())
				.claim("type", type)
				.claim("email", user.getEmail())
				.claim("roles", user.getRoles())
				.claim("active_role", user.getActiveRole())
				.issuedAt(now)
				.expiration(exp)
				.signWith(secretKey, Jwts.SIG.HS256)
				.compact();
	}
}
