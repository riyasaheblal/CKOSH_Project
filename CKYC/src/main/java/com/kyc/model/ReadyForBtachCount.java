package com.kyc.model;

import java.util.List;

public class ReadyForBtachCount {
	private int totalCount;
	private List<ReadyForBatchResponse> data;
	private String indBatchCreationFlag;
	private String leBatchCreationFlag;
	private String sftpExpiryDate;
	private String sftpExpiryMsg;
	private String legalBatchCreationFlag;
	
	
	
	
	
	
	
	
	
	public String getLegalBatchCreationFlag() {
		return legalBatchCreationFlag;
	}
	public void setLegalBatchCreationFlag(String legalBatchCreationFlag) {
		this.legalBatchCreationFlag = legalBatchCreationFlag;
	}
	public String getIndBatchCreationFlag() {
		return indBatchCreationFlag;
	}
	public void setIndBatchCreationFlag(String indBatchCreationFlag) {
		this.indBatchCreationFlag = indBatchCreationFlag;
	}

	public String getLeBatchCreationFlag() {
		return leBatchCreationFlag;
	}
	public void setLeBatchCreationFlag(String leBatchCreationFlag) {
		this.leBatchCreationFlag = leBatchCreationFlag;
	}
	public String getSftpExpiryDate() {
		return sftpExpiryDate;
	}
	public void setSftpExpiryDate(String sftpExpiryDate) {
		this.sftpExpiryDate = sftpExpiryDate;
	}
	public String getSftpExpiryMsg() {
		return sftpExpiryMsg;
	}
	public void setSftpExpiryMsg(String sftpExpiryMsg) {
		this.sftpExpiryMsg = sftpExpiryMsg;
	}
	public int getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}
	public List<ReadyForBatchResponse> getData() {
		return data;
	}
	public void setData(List<ReadyForBatchResponse> data) {
		this.data = data;
	}
	
	
	
	
}
