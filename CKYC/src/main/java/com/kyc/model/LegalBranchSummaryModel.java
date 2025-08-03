package com.kyc.model;

public class LegalBranchSummaryModel {
	private String branchId;
	private String branchName;
	private String pendingNewRecords;
	private String deletedCIF;
	private String pendingforApproval;
	private String cKYCProcessing;
	private String batchGenerated;
	private String failedRecord;
	private String cKYCNumberAssigned;
	private String awaiting_CKYCNumber;

	public String getBranchId() {
		return branchId;
	}

	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getPendingNewRecords() {
		return pendingNewRecords;
	}

	public void setPendingNewRecords(String pendingNewRecords) {
		this.pendingNewRecords = pendingNewRecords;
	}

	public String getDeletedCIF() {
		return deletedCIF;
	}

	public void setDeletedCIF(String deletedCIF) {
		this.deletedCIF = deletedCIF;
	}

	public String getPendingforApproval() {
		return pendingforApproval;
	}

	public void setPendingforApproval(String pendingforApproval) {
		this.pendingforApproval = pendingforApproval;
	}

	public String getcKYCProcessing() {
		return cKYCProcessing;
	}

	public void setcKYCProcessing(String cKYCProcessing) {
		this.cKYCProcessing = cKYCProcessing;
	}

	public String getBatchGenerated() {
		return batchGenerated;
	}

	public void setBatchGenerated(String batchGenerated) {
		this.batchGenerated = batchGenerated;
	}

	public String getFailedRecord() {
		return failedRecord;
	}

	public void setFailedRecord(String failedRecord) {
		this.failedRecord = failedRecord;
	}

	public String getcKYCNumberAssigned() {
		return cKYCNumberAssigned;
	}

	public void setcKYCNumberAssigned(String cKYCNumberAssigned) {
		this.cKYCNumberAssigned = cKYCNumberAssigned;
	}

	public String getAwaiting_CKYCNumber() {
		return awaiting_CKYCNumber;
	}

	public void setAwaiting_CKYCNumber(String awaiting_CKYCNumber) {
		this.awaiting_CKYCNumber = awaiting_CKYCNumber;
	}

}
