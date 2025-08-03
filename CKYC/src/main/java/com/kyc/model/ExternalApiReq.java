package com.kyc.model;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class ExternalApiReq {
	
	private String insCode;
    private String fullName;
    private String dob;
    private String gender;
    private String searchData;
    private String searchByIdCode;
    private String cersaiPublicKey;
    private String privateKeyName;
    private String alias;
    private String keyStorePassword;
    private String privatekeyPassword;
    private String publicIp;
	public String getInsCode() {
		return insCode;
	}
	public void setInsCode(String insCode) {
		this.insCode = insCode;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getSearchData() {
		return searchData;
	}
	public void setSearchData(String searchData) {
		this.searchData = searchData;
	}
	public String getSearchByIdCode() {
		return searchByIdCode;
	}
	public void setSearchByIdCode(String searchByIdCode) {
		this.searchByIdCode = searchByIdCode;
	}
	
	public String getPrivateKeyName() {
		return privateKeyName;
	}
	public void setPrivateKeyName(String privateKeyName) {
		this.privateKeyName = privateKeyName;
	}
	public String getAlias() {
		return alias;
	}
	public void setAlias(String alias) {
		this.alias = alias;
	}
	public String getKeyStorePassword() {
		return keyStorePassword;
	}
	public void setKeyStorePassword(String keyStorePassword) {
		this.keyStorePassword = keyStorePassword;
	}
	public String getPrivatekeyPassword() {
		return privatekeyPassword;
	}
	public void setPrivatekeyPassword(String privatekeyPassword) {
		this.privatekeyPassword = privatekeyPassword;
	}
	
	
	public String getCersaiPublicKey() {
		return cersaiPublicKey;
	}
	public void setCersaiPublicKey(String cersaiPublicKey) {
		this.cersaiPublicKey = cersaiPublicKey;
	}
	public String getPublicIp() {
		return publicIp;
	}
	public void setPublicIp(String publicIp) {
		this.publicIp = publicIp;
	}
	public ExternalApiReq(String insCode, String fullName, String dob, String gender, String searchData,
			String searchByIdCode, String cersaiPublicKey, String privateKeyName, String alias, String keyStorePassword,
			String privatekeyPassword, String publicIp) {
		super();
		this.insCode = insCode;
		this.fullName = fullName;
		this.dob = dob;
		this.gender = gender;
		this.searchData = searchData;
		this.searchByIdCode = searchByIdCode;
		this.cersaiPublicKey = cersaiPublicKey;
		this.privateKeyName = privateKeyName;
		this.alias = alias;
		this.keyStorePassword = keyStorePassword;
		this.privatekeyPassword = privatekeyPassword;
		this.publicIp = publicIp;
	}
	public ExternalApiReq() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    

}
