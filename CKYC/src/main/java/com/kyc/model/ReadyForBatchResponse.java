package com.kyc.model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ReadyForBatchResponse {

	
	private String  id;
	private String  branch;
	private String  customerId;
	private String  name  ;
	//@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
//	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
//	private String  updateOn;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
	private Date updateOn;
	private String  updatedBy;
	
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
//	public String getUpdateOn() {
//		return updateOn;
//	}
//	public void setUpdateOn(String updateOn) {
//		this.updateOn = updateOn;
//	}
	
	
	public String getUpdatedBy() {
		return updatedBy;
	}
	public Date getUpdateOn() {
		return updateOn;
	}
	public void setUpdateOn(Date updateOn) {
		this.updateOn = updateOn;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public ReadyForBatchResponse(String iD, String branch, String customerId, String name, Date updateOn,
			String updatedBy) {
		super();
		this.id = iD;
		this.branch = branch;
		this.customerId = customerId;
		this.name = name;
		this.updateOn = updateOn;
		this.updatedBy = updatedBy;
	}
	public ReadyForBatchResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}

