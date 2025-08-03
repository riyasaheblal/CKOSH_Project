package com.kyc.model;

public class BranchSummaryReportResponse {
	
	private String branchCode;
	private String branchName;
	private String pendingNewRecords;
	private String deletedCif;
	private String pendingForApproval;
	private String ckycProcessing;
	private String batchGenerated;
	private String failedReord;
	private String ckycNumberAssigned;
	private String awaitingCkycNumber;
	
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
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
	public String getFailedReord() {
		return failedReord;
	}
	public void setFailedReord(String failedReord) {
		this.failedReord = failedReord;
	}
	public String getCkycNumberAssigned() {
		return ckycNumberAssigned;
	}
	public void setCkycNumberAssigned(String ckycNumberAssigned) {
		this.ckycNumberAssigned = ckycNumberAssigned;
	}
	public String getAwaitingCkycNumber() {
		return awaitingCkycNumber;
	}
	public void setAwaitingCkycNumber(String awaitingCkycNumber) {
		this.awaitingCkycNumber = awaitingCkycNumber;
	}
	
	@Override
	public String toString() {
		return "BranchSummaryReportResponse [branchCode=" + branchCode + ", branchName=" + branchName
				+ ", pendingNewRecords=" + pendingNewRecords + ", deletedCif=" + deletedCif + ", pendingForApproval="
				+ pendingForApproval + ", ckycProcessing=" + ckycProcessing + ", batchGenerated=" + batchGenerated
				+ ", failedReord=" + failedReord + ", ckycNumberAssigned=" + ckycNumberAssigned
				+ ", awaitingCkycNumber=" + awaitingCkycNumber + "]";
	}
	
	
	
	
	
	

}
