package com.kyc.model;

import java.sql.Timestamp;
import java.util.Date;

public class PendingCkycAssignedResponse {

	private Integer rowId;
	private Integer branch;
	private String customerID;
	private String referenceNumber;
	private String assignedDate;
	private String mobileNo;
	private String name;
	private String images;

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public Integer getRowId() {
		return rowId;
	}

	public void setRowid(Integer rowId) {
		this.rowId = rowId;
	}

	public Integer getBranch() {
		return branch;
	}

	public void setBranch(Integer branch) {
		this.branch = branch;
	}

	public String getCustomerID() {
		return customerID;
	}

	public void setCustomerID(String customerID) {
		this.customerID = customerID;
	}

	public String getReferenceNumber() {
		return referenceNumber;
	}

	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	public String getAssignedDate() {
		return assignedDate;
	}

	public void setAssignedDate(String assignedDate) {
		this.assignedDate = assignedDate;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getImages() {
		return images;
	}

	public void setImages(String images) {
		this.images = images;
	}

	public void setRowId(Integer rowId) {
		this.rowId = rowId;
	}

	

}
