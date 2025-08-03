package com.kyc.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class BranchRequest {

	@Schema(example = "3514162")
	private String branchName;
	@Schema(example = "74")
	private String branchId;
	@Schema(example = "4")
	private String existingBranchId;
	@Schema(example = "44")
	private String cersaiId;
	@Schema(example = "")
	private String token;
	
	
	
	public String getExistingBranchId() {
		return existingBranchId;
	}
	public void setExistingBranchId(String existingBranchId) {
		this.existingBranchId = existingBranchId;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getBranchId() {
		return branchId;
	}
	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}
	public String getCersaiId() {
		return cersaiId;
	}
	public void setCersaiId(String cersaiId) {
		this.cersaiId = cersaiId;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
	
}
