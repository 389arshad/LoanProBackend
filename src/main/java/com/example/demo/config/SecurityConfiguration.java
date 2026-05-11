package com.example.demo.config;

import java.util.Collection;
import java.util.List;

import org.hibernate.engine.internal.Collections;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import com.example.demo.entrtPoinClass.JwtTokenEntryPoint;
import com.example.demo.filter.LoanSeekerAuthFilter;
import com.example.demo.util.ApiHolderClass;

@Profile("dev")
@Configuration
public class SecurityConfiguration {

	@Autowired
	private JwtTokenEntryPoint jtwEntryPoint;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
		httpSecurity.authorizeHttpRequests(httpConfig -> httpConfig.requestMatchers(ApiHolderClass.getApiList().toArray(new String[0])).permitAll()
																   .anyRequest().authenticated())
																   .exceptionHandling(Exception -> Exception.authenticationEntryPoint(jtwEntryPoint))
																   .addFilterBefore(new LoanSeekerAuthFilter(), BasicAuthenticationFilter.class)
																   .csrf(csrfConfig -> csrfConfig.disable());
		httpSecurity.cors(corsConfig -> corsConfig.configurationSource(request -> {
			CorsConfiguration config = new CorsConfiguration();
			config.setAllowedOrigins(List.of("http://localhost:5173"));
			config.setAllowCredentials(true);
			config.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
			config.setAllowedHeaders(java.util.Collections.singletonList("*"));
			config.setMaxAge(3600L);  
			
			return config;
		}));
		
		httpSecurity.httpBasic(httpBasic ->  httpBasic.disable());
		httpSecurity.formLogin(httpConfig -> httpConfig.disable());
		
		return httpSecurity.build();
	}
	
	@Bean
	public PasswordEncoder getPasswordEncoder() {
		return PasswordEncoderFactories.createDelegatingPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager getAuthenticationManager(UserDetailsService userDetailsService) {
		AuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
		AuthenticationManager authenticationManager = new ProviderManager(provider);
		return authenticationManager;
	}
	
	@Bean
	public ModelMapper getModelMapper() {
		return new ModelMapper();
	}
	
//	@Bean
//	public CorsConfigurationSource corsConfigurationSource() {
//		CorsConfiguration configuration = new CorsConfiguration();
//		configuration.setAllowedOrigins(List.of("http://localhost:"));
//		configuration.setAllowedHeaders(java.util.Collections.singletonList("*"));
//		configuration.setAllowedMethods(java.util.Collections.singletonList("*"));
//		configuration.setAllowCredentials(true);
//		configuration.setMaxAge(3600L);
//		
//		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//		source.registerCorsConfiguration("/**", configuration);
//		return source;
//	}
}
