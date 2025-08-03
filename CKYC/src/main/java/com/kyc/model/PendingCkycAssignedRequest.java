package com.kyc.model;

import org.springframework.context.annotation.Configuration;

@Configuration
public class PendingCkycAssignedRequest {

	private String type;
	private String searchId;
	private String token;
	private String action;
	private String startDate;
	private String endDate;
	private int start;
	private int length;
	private String branchId;
	
	

	public String getBranchId() {
		return branchId;
	}

	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getSearchId() {
		return searchId;
	}

	public void setSearchId(String searchId) {
		this.searchId = searchId;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEnd_Date(String endDate) {
		this.endDate = endDate;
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

	@Override
	public String toString() {
		return "PendingCkycAssignedRequest [type=" + type + ", searchid=" + searchId + ", token=" + token + ", action="
				+ action + ", start_Date=" + startDate + ", end_Date=" + endDate + ", start=" + start + ", length="
				+ length + ", branchId=" +branchId + "]";
	}
	
	

}
