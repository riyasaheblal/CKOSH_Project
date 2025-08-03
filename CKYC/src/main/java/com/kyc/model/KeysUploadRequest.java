package com.kyc.model;

import org.springframework.web.multipart.MultipartFile;

public class KeysUploadRequest {

	private String token;
	//private String inCode;
	private String password;
	private MultipartFile pfxFile;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

//	public String getInCode() {
//		return inCode;
//	}
//
//	public void setInCode(String inCode) {
//		this.inCode = inCode;
//	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public MultipartFile getPfxFile() {
		return pfxFile;
	}

	public void setPfxFile(MultipartFile pfxFile) {
		this.pfxFile = pfxFile;
	}

}
