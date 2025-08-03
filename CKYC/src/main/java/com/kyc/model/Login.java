package com.kyc.model;

import org.springframework.context.annotation.Configuration;

@Configuration
public class Login {
private String loginId;
private String password;
private String bankCode;
public Login() {
	super();
	// TODO Auto-generated constructor stub
}

public String getBankCode() {
	return bankCode;
}

public void setBankCode(String bankCode) {
	this.bankCode = bankCode;
}

public Login(String loginId, String password, String bankCode) {
	super();
	this.loginId = loginId;
	this.password = password;
	this.bankCode = bankCode;
}


public String getLoginId() {
	return loginId;
}

public void setLoginId(String loginId) {
	this.loginId = loginId;
}

public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}

}
