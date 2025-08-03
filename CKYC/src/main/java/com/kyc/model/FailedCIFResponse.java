package com.kyc.model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class FailedCIFResponse {
	private Long customerId;
	private Integer branchId;
	private String fullname;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
	private Date ammendDate;
//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
//	private Date statge1Response;
	private String error;

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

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

	public Date getAmmendDate() {
		return ammendDate;
	}

	public void setAmmendDate(Date ammendDate) {
		this.ammendDate = ammendDate;
	}

//	public Date getStatge1Response() {
//		return statge1Response;
//	}
//
//	public void setStatge1Response(Date statge1Response) {
//		this.statge1Response = statge1Response;
//	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

}
