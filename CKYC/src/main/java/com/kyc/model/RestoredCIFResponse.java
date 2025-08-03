package com.kyc.model;

import java.sql.Timestamp;

import jakarta.persistence.Column;

public class RestoredCIFResponse {

	private String customerId;
	private Integer branchId;
	private String restoredOn;
	private String updatedBy;

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public Integer getBranchId() {
		return branchId;
	}

	public void setBranchId(Integer branchId) {
		this.branchId = branchId;
	}

	public String getRestoredOn() {
		return restoredOn;
	}

	public void setRestoredOn(String restoredOn) {
		this.restoredOn = restoredOn;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

}
