package com.expense_tracker.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

	// In production, this should be in application.properties!
	// We generate a secure key for HS256 algorithm
	private final SecretKey SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

	// 1. Generate Token (User logs in -> We give them this)
	public String generateToken(String username) {
		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 Hours
				.signWith(SECRET_KEY).compact();
	}

	// 2. Extract Username (We get token -> We want to know who it is)
	public String extractUsername(String token) {
		return getClaims(token).getSubject();
	}

	// 3. Validate Token
	public boolean validateToken(String token) {
		try {
			getClaims(token); // If this fails (expired/tampered), it throws exception
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	private Claims getClaims(String token) {
		return Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody();
	}
}