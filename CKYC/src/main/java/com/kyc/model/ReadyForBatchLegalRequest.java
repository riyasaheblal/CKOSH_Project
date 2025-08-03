package com.kyc.model;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;

@Configuration
public class ReadyForBatchLegalRequest {
	@Schema(example = "")
	public String token;
	@Schema(example = "1=Admin/40=maker")
	public int role;
	@Schema(example = "182")
	public String branchCode;
	@Schema(example = "0")
	public int start;
	@Schema(example = "10")
	public int length;
	@Schema(example = "01")
	public String type;
	@Schema(example = "1234")
	public String searchId;
	
	
	
	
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
	
	
}
