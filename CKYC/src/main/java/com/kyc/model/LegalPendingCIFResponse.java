package com.kyc.model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class LegalPendingCIFResponse {

	private Long customerId;
	private Integer branchId;
	private String fullname;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
	private Date ciFCreationDate;
//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
//	private Date updatedOn;
	//private String updatedBy;
	private String error;
	//private String updatedByMaker;
	private String declineReason;
	private String relatedCustomer;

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

	public Date getCiFCreationDate() {
		return ciFCreationDate;
	}

	public void setCiFCreationDate(Date ciFCreationDate) {
		this.ciFCreationDate = ciFCreationDate;
	}

//	public Date getUpdatedOn() {
//		return updatedOn;
//	}
//
//	public void setUpdatedOn(Date updatedOn) {
//		this.updatedOn = updatedOn;
//	}
//
//	public String getUpdatedBy() {
//		return updatedBy;
//	}
//
//	public void setUpdatedBy(String updatedBy) {
//		this.updatedBy = updatedBy;
//	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

//	public String getUpdatedByMaker() {
//		return updatedByMaker;
//	}
//
//	public void setUpdatedByMaker(String updatedByMaker) {
//		this.updatedByMaker = updatedByMaker;
//	}

	public String getDeclineReason() {
		return declineReason;
	}

	public void setDeclineReason(String declineReason) {
		this.declineReason = declineReason;
	}

	public String getRelatedCustomer() {
		return relatedCustomer;
	}

	public void setRelatedCustomer(String relatedCustomer) {
		this.relatedCustomer = relatedCustomer;
	}

}
