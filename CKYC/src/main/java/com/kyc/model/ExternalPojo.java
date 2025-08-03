package com.kyc.model;

import org.springframework.stereotype.Component;

@Component
public class ExternalPojo {
	
	private String insCode;
    private String fullName;
    private String dob;
    private String gender;
    private String searchData;
    private String searchByIdCode;
    private String token;
    
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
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
    
    

}
