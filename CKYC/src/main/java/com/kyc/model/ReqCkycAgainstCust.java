package com.kyc.model;

import io.swagger.v3.oas.annotations.media.Schema;

//created by riya
public class ReqCkycAgainstCust {

	
	@Schema(example = "123456789")
	private String customerId;
	@Schema(example = "13236708902345")
	private String ckycNumber;
	@Schema(example = "")
	private String token;
	@Schema(example = "1/2")
	private String type;
	
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getCkycNumber() {
		return ckycNumber;
	}
	public void setCkycNumber(String ckycNumber) {
		this.ckycNumber = ckycNumber;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
	
}
