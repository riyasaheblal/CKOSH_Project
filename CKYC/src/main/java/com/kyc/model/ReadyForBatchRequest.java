package com.kyc.model;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
@Configuration
public class ReadyForBatchRequest {

	@Schema(example = "807131007096")
	public String searchId;
	@Schema(example = "01")
	public String type;
	@Schema(example = "")
	public String token;
	@Schema(example = "1")
	public int role;
	@Schema(example = "1")
	public String branchCode;
	@Schema(example = "0")
	public int start;
	@Schema(example = "10")
	public int length;
	@Schema(example = "1")
	public String batchType;
	@Schema(example = "1000")
	public int recordInBatches;
	@Schema(example = "1=Indiviual/2=Legal")
	public String button;
	//SFTPCRED
	@Schema(example = "1234")
	public String password;
	@Schema(example = "1234")
	public String confirmPwd;
	@Schema(example = "2025-02-19")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") // Specify the format here
	public String pwdExpiryDate;
	@Schema(example = "vijay@gmail.com")
	public String emailId;
	@Schema(example = "1")
	public String counter;
	@Schema(example = "1")
	public String userName;
//	@Schema(example = "Y/N")
//	public String reconnect;
	
	
	
//	public String getReconnect() {
//		return reconnect;
//	}
//	public void setReconnect(String reconnect) {
//		this.reconnect = reconnect;
//	}
	public String getSearchId() {
		return searchId;
	}
	public void setSearchId(String searchId) {
		this.searchId = searchId;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getCounter() {
		return counter;
	}
	public void setCounter(String counter) {
		this.counter = counter;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getConfirmPwd() {
		return confirmPwd;
	}
	public void setConfirmPwd(String confirmPwd) {
		this.confirmPwd = confirmPwd;
	}
	public String getPwdExpiryDate() {
		return pwdExpiryDate;
	}
	public void setPwdExpiryDate(String pwdExpiryDate) {
		this.pwdExpiryDate = pwdExpiryDate;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getButton() {
		return button;
	}
	public void setButton(String button) {
		this.button = button;
	}
	public String getBatchType() {
		return batchType;
	}
	public void setBatchType(String batchType) {
		this.batchType = batchType;
	}
	public int getRecordInBatches() {
		return recordInBatches;
	}
	public void setRecordInBatches(int recordInBatches) {
		this.recordInBatches = recordInBatches;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public int getRole() {
		return role;
	}
	public void setRole(int role) {
		this.role = role;
	}
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	public int getStart() {
		return start;
	}
	public void setStart(int start) {
		this.start = start;
	}
	public int getLength() {
		return length;
	}
	public void setLength(int length) {
		this.length = length;
	}
	public ReadyForBatchRequest() {
		super();
		// TODO Auto-generated constructor stub
	}



}
