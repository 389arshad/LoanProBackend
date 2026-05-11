package com.example.demo.filter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Collections;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.util.ApiHolderClass;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoanSeekerAuthFilter extends OncePerRequestFilter {

	private Environment environment;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		environment = getEnvironment();
		String header = request.getHeader("Authorization");
		if (header != null) {
			try {
				String key = environment.getProperty("secret");
				if (key !=null) {
					String jwt = header.substring(7);
					SecretKey secretKey = Keys.hmacShaKeyFor(key.getBytes(StandardCharsets.UTF_8));
					if (secretKey != null) {
						Claims claims = Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(jwt).getPayload();
						String username = String.valueOf(claims.get("username"));
						Authentication authentication = new UsernamePasswordAuthenticationToken(username, null, Collections.EMPTY_LIST);
						SecurityContextHolder.getContext().setAuthentication(authentication);
					}
				}
			}catch (ExpiredJwtException e) {
				request.setAttribute("exception", e);
			} 
			catch (Exception e) {
				e.printStackTrace();
				throw new BadCredentialsException("Invalid Token received");
			}
			
		}
		
		filterChain.doFilter(request, response);

	}

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
		String urlString = request.getRequestURI();
		return ApiHolderClass.getApiList().stream().anyMatch((url) -> url.equalsIgnoreCase(urlString));
	}

	
}
