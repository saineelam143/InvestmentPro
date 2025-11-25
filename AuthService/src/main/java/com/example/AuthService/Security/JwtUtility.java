package com.example.AuthService.Security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.example.AuthService.Entities.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtility {
	
	private  final String secret ="my-secret-key-that-is-long-enough-9181927";
	private final SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
	private final long EXPIRATION_TIME = 1000*60*60;// 1 hour;
	
	public String generateToken(User user)
	{
		return Jwts.builder()
				.subject(user.getUserName())
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
				.signWith(key,Jwts.SIG.HS256)
	            .compact();
	}
}
