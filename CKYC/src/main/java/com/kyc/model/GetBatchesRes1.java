package com.kyc.model;

public class GetBatchesRes1 {

	private String batch;
	private String zipFileName;
	private String createdOn;
	private String updatedBy;
	private String response0Content;
	private String response1Content;
	private String textFileName;
	private String recordInBatchesFlag;

	public String getRecordInBatchesFlag() {
		return recordInBatchesFlag;
	}

	public void setRecordInBatchesFlag(String recordInBatchesFlag) {
		this.recordInBatchesFlag = recordInBatchesFlag;
	}

	public String getTextFileName() {
		return textFileName;
	}

	public void setTextFileName(String textFileName) {
		this.textFileName = textFileName;
	}

	public String getResponse1Content() {
		return response1Content;
	}

	public void setResponse1Content(String response1Content) {
		this.response1Content = response1Content;
	}

	public String getResponse0Content() {
		return response0Content;
	}

	public void setResponse0Content(String response0Content) {
		this.response0Content = response0Content;
	}

	public String getBatch() {
		return batch;
	}

	public void setBatch(String batch) {
		this.batch = batch;
	}

	public String getZipFileName() {
		return zipFileName;
	}

	public void setZipFileName(String zipFileName) {
		this.zipFileName = zipFileName;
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
