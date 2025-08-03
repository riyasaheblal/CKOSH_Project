package com.kyc.model;

import java.sql.Timestamp;
import java.util.Date;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kyc.Bankentity.CKYC_Customer;

@Configuration
public class PendingRecordsResponse {
	private Integer rowId;
	private Integer branch;
	private String customerId;
	private String data;
	private String images;
	//@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "IST")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
	private Date cifCreationDate;
	private String name;
	//@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "IST")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
	private Timestamp updateOn;
	private String updatedBy;
	private String error;
	private String updatedByMaker;
	private String declinedReason;
	private String relatedCustomers;
	private String attachmentdetailstatus;
	
	
	
	
	
	

	public String getAttachmentdetailstatus() {
		return attachmentdetailstatus;
	}

	public void setAttachmentdetailstatus(String attachmentdetailstatus) {
		this.attachmentdetailstatus = attachmentdetailstatus;
	}

	public String getRelatedCustomers() {
		return relatedCustomers;
	}

	public void setRelatedCustomers(String relatedCustomers) {
		this.relatedCustomers = relatedCustomers;
	}

	public Integer getRowId() {
		return rowId;
	}

	public void setRowId(Integer rowId) {
		this.rowId = rowId;
	}

	public Integer getBranch() {
		return branch;
	}

	public void setBranch(Integer integer) {
		this.branch = integer;
	}
 

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getImages() {
		return images;
	}

	public void setImages(String images) {
		this.images = images;
	}

	public Date getCifCreationDate() {
		return cifCreationDate;
	}

	public void setCifCreationDate(Date cifCreationDate) {
		this.cifCreationDate = cifCreationDate;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Timestamp getUpdateOn() {
		return updateOn;
	}

	public void setUpdateOn(Timestamp updateOn) {
		this.updateOn = updateOn;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getUpdatedByMaker() {
		return updatedByMaker;
	}

	public void setUpdatedByMaker(String updatedByMaker) {
		this.updatedByMaker = updatedByMaker;
	}

	public String getDeclinedReason() {
		return declinedReason;
	}

	public void setDeclinedReason(String declinedReason) {
		this.declinedReason = declinedReason;
	}

}
