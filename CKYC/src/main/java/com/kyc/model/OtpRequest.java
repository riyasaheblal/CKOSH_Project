package com.kyc.model;


public class OtpRequest {
	private String otp;

	private String requestId;

	private String insCode;

	private String privateKeyName;

	private String cersaiPublicKey;

	private String alias;

	private String keyStorePassword;

	private String privatekeyPassword;

	private String publicIp;

	
	public String getInsCode() {
		return this.insCode;
	}

	public void setInsCode(String insCode) {
		this.insCode = insCode;
	}

	public String getPrivateKeyName() {
		return this.privateKeyName;
	}

	public void setPrivateKeyName(String privateKeyName) {
		this.privateKeyName = privateKeyName;
	}

	public String getCersaiPublicKey() {
		return this.cersaiPublicKey;
	}

	public void setCersaiPublicKey(String cersaiPublicKey) {
		this.cersaiPublicKey = cersaiPublicKey;
	}

	public String getAlias() {
		return this.alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public String getKeyStorePassword() {
		return this.keyStorePassword;
	}

	public void setKeyStorePassword(String keyStorePassword) {
		this.keyStorePassword = keyStorePassword;
	}

	public String getPrivatekeyPassword() {
		return this.privatekeyPassword;
	}

	public void setPrivatekeyPassword(String privatekeyPassword) {
		this.privatekeyPassword = privatekeyPassword;
	}

	public String getPublicIp() {
		return this.publicIp;
	}

	public void setPublicIp(String publicIp) {
		this.publicIp = publicIp;
	}

	

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public String getRequestId() {
		return this.requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public OtpRequest(String otp, String requestId, String insCode, String privateKeyName, String cersaiPublicKey,
			String alias, String keyStorePassword, String privatekeyPassword, String publicIp) {
		super();
		this.otp = otp;
		this.requestId = requestId;
		this.insCode = insCode;
		this.privateKeyName = privateKeyName;
		this.cersaiPublicKey = cersaiPublicKey;
		this.alias = alias;
		this.keyStorePassword = keyStorePassword;
		this.privatekeyPassword = privatekeyPassword;
		this.publicIp = publicIp;
	}

	
	
	
}
