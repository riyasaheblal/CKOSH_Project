package com.kyc.model;

public class FlagLogin {

	private String userExpiryFlag;
	private String legalModuleFlag;

	public String getUserExpiryFlag() {
		return userExpiryFlag;
	}

	public void setUserExpiryFlag(String userExpiryFlag) {
		this.userExpiryFlag = userExpiryFlag;
	}

	public FlagLogin(String userExpiryFlag) {
		super();
		this.userExpiryFlag = userExpiryFlag;
	}

	public String getLegalModuleFlag() {
		return legalModuleFlag;
	}

	public void setLegalModuleFlag(String legalModuleFlag) {
		this.legalModuleFlag = legalModuleFlag;
	}
	
	
	
	
}
