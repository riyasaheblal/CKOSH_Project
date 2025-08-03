package com.kyc.model;

import org.springframework.stereotype.Component;

@Component
public class GetBatchesRes {
	private String  batch;
	private String  zipFiles;
	private String  createdOn;
	private String  updatedBy;
	private String responseProcessed;
	private String responseUploaded;
	
	public String getResponseProcessed() {
		return responseProcessed;
	}
	public void setResponseProcessed(String responseProcessed) {
		this.responseProcessed = responseProcessed;
	}
	public String getResponseUploaded() {
		return responseUploaded;
	}
	public void setResponseUploaded(String responseUploaded) {
		this.responseUploaded = responseUploaded;
	}
	public String getBatch() {
		return batch;
	}
	public void setBatch(String batch) {
		this.batch = batch;
	}
	public String getZipFiles() {
		return zipFiles;
	}
	public void setZipFiles(String zipFiles) {
		this.zipFiles = zipFiles;
	}
	public String getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	
	
	
}
