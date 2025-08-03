package com.kyc.model;

public class ViewCustomerDetailsRequest {

	private String token;
	private String customerId;
	private String ckycNumber;
	private int type;
	
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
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
	public int getType() {
		return type;
	}
	
}
