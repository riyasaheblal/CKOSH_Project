package com.kyc.model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class LegalFailedCIFResponse {
	private Long customerId;
	private Integer branchId;
	private String fullname;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
	private Date amendDate;
	private String error;
	
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public Integer getBranchId() {
		return branchId;
	}
	public void setBranchId(Integer branchId) {
		this.branchId = branchId;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public Date getAmendDate() {
		return amendDate;
	}
	public void setAmendDate(Date amendDate) {
		this.amendDate = amendDate;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	
	
	


}
