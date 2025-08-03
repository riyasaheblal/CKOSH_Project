package com.kyc.model;

public class BranchSummaryReportModel {

	private String branchId;
	private String branchName;
	private String pendingNewRecords;
	private String deletedCif;
	private String pendingForApproval;
	private String ckycProcessing;
	private String batchGenerated;
	private String failedRecord;
	private String Awaiting_CKYCNumber;
    private String ckycNumberAssigned;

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

	public String getDeletedCif() {
		return deletedCif;
	}

	public void setDeletedCif(String deletedCif) {
		this.deletedCif = deletedCif;
	}

	public String getPendingForApproval() {
		return pendingForApproval;
	}

	public void setPendingForApproval(String pendingForApproval) {
		this.pendingForApproval = pendingForApproval;
	}

	public String getCkycProcessing() {
		return ckycProcessing;
	}

	public void setCkycProcessing(String ckycProcessing) {
		this.ckycProcessing = ckycProcessing;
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

	public String getCkycNumberAssigned() {
		return ckycNumberAssigned;
	}

	public void setCkycNumberAssigned(String ckycNumberAssigned) {
		this.ckycNumberAssigned = ckycNumberAssigned;
	}

	public String getAwaiting_CKYCNumber() {
		return Awaiting_CKYCNumber;
	}

	public void setAwaiting_CKYCNumber(String awaiting_CKYCNumber) {
		Awaiting_CKYCNumber = awaiting_CKYCNumber;
	}

	
}
