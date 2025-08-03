package com.kyc.model;

import org.springframework.stereotype.Component;

@Component
public class ExternalDownloadRequest {
	
	private String ckycNo;
	private String authFactorType;
	private String AuthFactor;
	private String insCode;
	private String privateKeyName;
	private String cersaiPublicKey;
	private String alias;
	private String keyStorePassword;
	private String privatekeyPassword;
	private String publicIp;
	
	
	public String getKeyStorePassword() {
		return keyStorePassword;
	}
	public void setKeyStorePassword(String keyStorePassword) {
		this.keyStorePassword = keyStorePassword;
	}
	public String getPublicIp() {
		return publicIp;
	}
	public void setPublicIp(String publicIp) {
		this.publicIp = publicIp;
	}
	public String getPrivateKeyName() {
		return privateKeyName;
	}
	public void setPrivateKeyName(String privateKeyName) {
		this.privateKeyName = privateKeyName;
	}
	public String getCersaiPublicKey() {
		return cersaiPublicKey;
	}
	public void setCersaiPublicKey(String cersaiPublicKey) {
		this.cersaiPublicKey = cersaiPublicKey;
	}
	public String getAlias() {
		return alias;
	}
	public void setAlias(String alias) {
		this.alias = alias;
	}
	public String getPrivatekeyPassword() {
		return privatekeyPassword;
	}
	public void setPrivatekeyPassword(String privatekeyPassword) {
		this.privatekeyPassword = privatekeyPassword;
	}

	public String getInsCode() {
		return insCode;
	}
	public void setInsCode(String insCode) {
		this.insCode = insCode;
	}
	public String getCkycNo() {
		return ckycNo;
	}
	public void setCkycNo(String ckycNo) {
		this.ckycNo = ckycNo;
	}
	public String getAuthFactorType() {
		return authFactorType;
	}
	public void setAuthFactorType(String authFactorType) {
		this.authFactorType = authFactorType;
	}
	public String getAuthFactor() {
		return AuthFactor;
	}
	public void setAuthFactor(String authFactor) {
		AuthFactor = authFactor;
	}
	public ExternalDownloadRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ExternalDownloadRequest(String ckycNo, String authFactorType, String authFactor, String insCode,
			String privateKeyName, String cersaiPublicKey, String alias, String keyStorePassword,
			String privatekeyPassword, String publicIp) {
		super();
		this.ckycNo = ckycNo;
		this.authFactorType = authFactorType;
		AuthFactor = authFactor;
		this.insCode = insCode;
		this.privateKeyName = privateKeyName;
		this.cersaiPublicKey = cersaiPublicKey;
		this.alias = alias;
		this.keyStorePassword = keyStorePassword;
		this.privatekeyPassword = privatekeyPassword;
		this.publicIp = publicIp;
	}
	
	
	
}
