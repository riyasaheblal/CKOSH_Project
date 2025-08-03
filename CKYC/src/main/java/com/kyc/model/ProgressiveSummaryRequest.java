package com.kyc.model;

import java.util.List;

public class ProgressiveSummaryRequest {

	private String token;
	private List<ProgressiveInfo> branchInfo;
	private String type;
	private int start;
	private int length;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public List<ProgressiveInfo> getBranchInfo() {
		return branchInfo;
	}

	public void setBranchInfo(List<ProgressiveInfo> branchInfo) {
		this.branchInfo = branchInfo;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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
