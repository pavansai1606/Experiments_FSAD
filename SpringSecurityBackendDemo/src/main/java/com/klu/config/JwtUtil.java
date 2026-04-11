package com.klu.config;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	private final String SECRET = "asjflkjklwejrkljlkajlkjlkdsajflkwejrlkjaklsdf";
	
	public Key getSignKey() {
		return Keys.hmacShaKeyFor(SECRET.getBytes());
	}
	
	public String generateToken(String username, String role) {
		return Jwts.builder()
				   .setSubject(username)
				   .claim("role", role)   //ADD THIS TO INCLUDE ROLE IN TOKEN
				   .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60)) // 1 min
				   .setIssuedAt(new Date())
				   .signWith(getSignKey(),SignatureAlgorithm.HS256)
				   .compact();
	}
	
	public String extractUsername(String token) {
		return Jwts.parser()
				   .setSigningKey(getSignKey())
				   .build()
				   .parseClaimsJws(token)
				   .getBody()
				   .getSubject();
	}
	
	public String extractRole(String token) {
	    return Jwts.parser()
	            .setSigningKey(getSignKey())
	            .build()
	            .parseClaimsJws(token)
	            .getBody()
	            .get("role", String.class);
	}
	
	public boolean validateToken(String token) {
		try {
			Jwts.parser().setSigningKey(getSignKey()).build().parseClaimsJws(token);
			return true;
		}catch(Exception e) {
			return false;
		}
	}
}





