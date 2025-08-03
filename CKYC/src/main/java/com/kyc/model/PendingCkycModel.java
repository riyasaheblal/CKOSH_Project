package com.kyc.model;

public class PendingCkycModel {
	private String customerId;
	private String branchId;
	private String fullName;
	private String mobileNo;
	private String responseOneTime;
	private String sys_referenceNo;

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

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getSys_referenceNo() {
		return sys_referenceNo;
	}

	public void setSys_referenceNo(String sys_referenceNo) {
		this.sys_referenceNo = sys_referenceNo;
	}

	public String getResponseOneTime() {
		return responseOneTime;
	}

	public void setResponseOneTime(String responseOneTime) {
		this.responseOneTime = responseOneTime;
	}

}
