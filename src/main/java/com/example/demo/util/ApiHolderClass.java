package com.example.demo.util;

import java.util.List;

public class ApiHolderClass {

	public static List<String> getApiList(){
		return List.of("/api/v1/login", "/api/v1/register/loanProvider", "/api/v1/register/loanSeeker");
	}
}
