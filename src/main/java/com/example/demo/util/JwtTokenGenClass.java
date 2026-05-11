package com.example.demo.util;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenGenClass {

	@Autowired
	private Environment environment;
	
	public String getJwtToken(Authentication authentication) {
		
		String secret = environment.getProperty("secret");
		
		User fetchedUser = (User) authentication.getPrincipal();
		
		SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		
		String jwt = Jwts.builder().issuer("LoanPro").subject("JWT-TOKEN")
						 .claim("username", fetchedUser.getUsername())
						 .claim("authority", fetchedUser.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(",")))
						 .issuedAt(new Date())
						 .expiration(new Date((new Date()).getTime()+ (60*1000*60*24)))
						 .signWith(key)
						 .compact();
					
		
		return jwt;
	}
}
