package com.example.vendor_retailer_management.Security.JWT;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.security.Keys;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Component
public class JwtUtil {
	
	private final SecretKey secretKey;
    private final long expirationTime;

    // 🔹 Inject values from application.properties
    public JwtUtil(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expirationTime) {

        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes());
        this.expirationTime = expirationTime;
    }
    
    public   String generateToken(String Username,String role) {
    	
    	return Jwts.builder()
    			.subject(Username)
    			.claim("role",role)
    			.issuedAt(new Date())
    			.expiration(new Date(System.currentTimeMillis() + expirationTime))
    			.signWith(secretKey)
    			.compact();
    }
	
    private Claims extractClaims(String token) {
    	
    	return Jwts.parser()
    			.verifyWith(secretKey)
    			.build()
    			.parseSignedClaims(token)
    			.getPayload();
    }
    
    public String extractUsername(String token) {
    	return extractClaims(token).getSubject();
    }
    
    public  String extractrole(String token) {
    	return extractClaims(token).get("role",String.class);
    }
    
    public  boolean isTokenExpired(String token) {
    	return extractClaims(token).getExpiration().before(new Date());
    }
    
    
    public  boolean validateToken(String token,String username) {
    	return extractUsername(token).equals(username) && !isTokenExpired(token);
    }
}
