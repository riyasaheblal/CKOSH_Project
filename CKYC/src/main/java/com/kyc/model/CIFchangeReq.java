package com.kyc.model;

public class CIFchangeReq {

	private String token;
	private String type;
	private String customerId;
	private String oldBranch;
	private String newBranch;
	private String role;
	
	public CIFchangeReq() {}

	public CIFchangeReq(String token, String type, String customerId, String oldBranch, String newBranch, String role) {
		super();
		this.token = token;
		this.type = type;
		this.customerId = customerId;
		this.oldBranch = oldBranch;
		this.newBranch = newBranch;
		this.role = role;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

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

	public String getOldBranch() {
		return oldBranch;
	}

	public void setOldBranch(String oldBranch) {
		this.oldBranch = oldBranch;
	}

	public String getNewBranch() {
		return newBranch;
	}

	public void setNewBranch(String newBranch) {
		this.newBranch = newBranch;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

}
