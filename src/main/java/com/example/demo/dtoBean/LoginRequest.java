package com.example.demo.dtoBean;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LoginRequest {

	@Email
	@NotBlank(message = "Email is required")
	private String email;
	
	@NotBlank(message = "Password can not be empty")
	@Size(min = 8, max = 200, message = "Password must be greater than 8 characters long")
	private String password;
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
}
