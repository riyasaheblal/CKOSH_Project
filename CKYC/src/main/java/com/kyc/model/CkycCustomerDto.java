package com.kyc.model;

import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class CkycCustomerDto {
	 private Long customerId;
	 private Integer branchId;
	 private String fullName;
	  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
	 private Date createDate;
	 private String declineReason;
	   private Timestamp lastUpdateTime;
	   private String lastUpdateBy;
	   private String updateByMaker;
	   private String constitutionType;
	   private String errorDetails;
	   private Integer status;

	public CkycCustomerDto(Long customerId, Integer branchId, String fullName, Date createDate, String declineReason,
			Timestamp lastUpdateTime, String lastUpdateBy, String updateByMaker, String constitutionType,
			String errorDetails, Integer status) {
		super();
		this.customerId = customerId;
		this.branchId = branchId;
		this.fullName = fullName;
		this.createDate = createDate;
		this.declineReason = declineReason;
		this.lastUpdateTime = lastUpdateTime;
		this.lastUpdateBy = lastUpdateBy;
		this.updateByMaker = updateByMaker;
		this.constitutionType = constitutionType;
		this.errorDetails = errorDetails;
		this.status = status;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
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
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public String getDeclineReason() {
		return declineReason;
	}
	public void setDeclineReason(String declineReason) {
		this.declineReason = declineReason;
	}
	public Timestamp getLastUpdateTime() {
		return lastUpdateTime;
	}
	public void setLastUpdateTime(Timestamp lastUpdateTime) {
		this.lastUpdateTime = lastUpdateTime;
	}
	public String getLastUpdateBy() {
		return lastUpdateBy;
	}
	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}
	public String getUpdateByMaker() {
		return updateByMaker;
	}
	public void setUpdateByMaker(String updateByMaker) {
		this.updateByMaker = updateByMaker;
	}
	public String getConstitutionType() {
		return constitutionType;
	}
	public void setConstitutionType(String constitutionType) {
		this.constitutionType = constitutionType;
	}
	public String getErrorDetails() {
		return errorDetails;
	}
	public void setErrorDetails(String errorDetails) {
		this.errorDetails = errorDetails;
	}
	   
	   
}
