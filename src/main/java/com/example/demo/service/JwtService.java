package com.example.demo.service;

import java.time.Duration;
import java.time.Instant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;

@Service
public class JwtService {

	private final JwtEncoder jwtEncoder;
	private final JwtDecoder jwtDecoder;
	private final String issuer;
	private final Duration expiration;

	public JwtService(
			JwtEncoder jwtEncoder,
			JwtDecoder jwtDecoder,
			@Value("${spring.application.name}") String issuer,
			@Value("${app.security.jwt.expiration:15m}") Duration expiration) {
		if (expiration.isZero() || expiration.isNegative()) {
			throw new IllegalArgumentException("JWT expiration must be positive");
		}
		this.jwtEncoder = jwtEncoder;
		this.jwtDecoder = jwtDecoder;
		this.issuer = issuer;
		this.expiration = expiration;
	}

	public String generateToken(User user) {
		Instant issuedAt = Instant.now();
		JwtClaimsSet claims = JwtClaimsSet.builder()
				.issuer(issuer)
				.issuedAt(issuedAt)
				.expiresAt(issuedAt.plus(expiration))
				.subject(user.getEmail())
				.claim("userId", user.getId())
				.claim("name", user.getName())
				.build();
		JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
		return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
	}

	public Jwt validateToken(String token) {
		return jwtDecoder.decode(token);
	}
}
