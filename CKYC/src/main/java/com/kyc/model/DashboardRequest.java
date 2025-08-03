package com.kyc.model;

import org.springframework.context.annotation.Configuration;

@Configuration
public class DashboardRequest {

	private String token;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
	
	
}
