package com.kyc.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class Resetpassword {

	
	
	@Schema(example = "1234")
	private String userId;
	@Schema(example = "")
	private String token;
	@Schema(example = "")
    private String mobileNumber;
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	
	
	
	
}
