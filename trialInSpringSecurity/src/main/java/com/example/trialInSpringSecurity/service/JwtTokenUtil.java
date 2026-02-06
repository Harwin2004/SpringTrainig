package com.example.trialInSpringSecurity.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtTokenUtil {

	String secret = "mySuperSecretKey1234567890123456";
	SecretKey superSecretKey = Keys.hmacShaKeyFor(secret.getBytes());
	
	String generateToken(String username) {
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
				.signWith(superSecretKey)
				.compact();
	}

	public String getUserName(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(superSecretKey)
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
	}

	public boolean validateToken(String token) {
	    try {
	        Jwts.parserBuilder()
	            .setSigningKey(superSecretKey)
	            .build()
	            .parseClaimsJws(token); // ✅ correct method for signed JWT
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}
}
