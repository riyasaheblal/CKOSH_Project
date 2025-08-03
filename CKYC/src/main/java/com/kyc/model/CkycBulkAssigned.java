package com.kyc.model;

import java.sql.Timestamp;
import java.util.List;

public class CkycBulkAssigned {

	private String toDate;
	private String fromDate;
	private List<BranchInfo> branchId;
	private String token;
	private String type;
	private String entity;
	private String all;
	
	
	
	
	
	
	public String getAll() {
		return all;
	}
	public void setAll(String all) {
		this.all = all;
	}
	public String getEntity() {
		return entity;
	}
	public void setEntity(String entity) {
		this.entity = entity;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public List<BranchInfo> getBranchId() {
		return branchId;
	}
	public void setBranchId(List<BranchInfo> branchId) {
		this.branchId = branchId;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}

	
	
	
}
