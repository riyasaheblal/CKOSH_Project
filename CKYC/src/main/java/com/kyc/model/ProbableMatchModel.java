package com.kyc.model;

public class ProbableMatchModel {
	private String id;
	private String customerId;
	private String branchId;
	private String fullName;
	private String periodicResponseUploadDate;
	private String sys_referenceNo;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getBranchId() {
		return branchId;
	}

	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getPeriodicResponseUploadDate() {
		return periodicResponseUploadDate;
	}

	public void setPeriodicResponseUploadDate(String periodicResponseUploadDate) {
		this.periodicResponseUploadDate = periodicResponseUploadDate;
	}

	public String getSys_referenceNo() {
		return sys_referenceNo;
	}

	public void setSys_referenceNo(String sys_referenceNo) {
		this.sys_referenceNo = sys_referenceNo;
	}

}
