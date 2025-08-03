package com.kyc.model;

import java.util.List;

import org.springframework.context.annotation.Configuration;

@Configuration
public class BranchSummaryRequest {

	private String token;
	private List<BranchInfo> branchInfo;
	
	//private String branchId;
	//private String branchName;
	private String type;
	private int start;
	private int length;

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

	public List<BranchInfo> getBranchInfo() {
		return branchInfo;
	}

	public void setBranchInfo(List<BranchInfo> branchInfo) {
		this.branchInfo = branchInfo;
	}

	

}
