package com.kyc.model;


import jakarta.persistence.*;

//@Entity
@Table(name = "OTP_SMS_Config")
public class CkycNumberSmsUpdate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "Bank_Name")
    private String bankName;

//    @Column(name = "API_Endpoint")
//    private String apiEndpoint;

    @Column(name = "Username")
    private String username;

    @Column(name = "Password")
    private String password;

    @Column(name = "Sender_Id")
    private String senderId;

    @Column(name = "Login_Template_Id")
    private String loginTemplateId;

    @Column(name = "Bank_Brand_Name")
    private String bankBrandName;

    @Column(name = "Reset_Template_Id")
    private String restTemplateId;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getSenderId() {
		return senderId;
	}

	public void setSenderId(String senderId) {
		this.senderId = senderId;
	}

	public String getLoginTemplateId() {
		return loginTemplateId;
	}

	public void setLoginTemplateId(String loginTemplateId) {
		this.loginTemplateId = loginTemplateId;
	}

	public String getBankBrandName() {
		return bankBrandName;
	}

	public void setBankBrandName(String bankBrandName) {
		this.bankBrandName = bankBrandName;
	}

	public String getRestTemplateId() {
		return restTemplateId;
	}

	public void setRestTemplateId(String restTemplateId) {
		this.restTemplateId = restTemplateId;
	}

    
    
  
}
