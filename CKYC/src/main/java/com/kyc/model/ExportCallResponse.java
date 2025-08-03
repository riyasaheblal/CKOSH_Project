package com.kyc.model;

import java.sql.Date;

public class ExportCallResponse {
	private String pendency;
	private String failed;
	private String deleted;
	private String restored;
	private String branchSummary;
	private String progressiveSummary;
	private String ckycAssigned;
	private String legalPendency;
	private String legalFailed;
	private String legalDeleted;
	private String legalRestored;
	private String legalBranchSummary;
	private String legalProgressiveSummary;
	private String legalCkycAssigned;

	public String getPendency() {
		return pendency;
	}

	public void setPendency(String pendency) {
		this.pendency = pendency;
	}

	public String getFailed() {
		return failed;
	}

	public void setFailed(String failed) {
		this.failed = failed;
	}

	public String getDeleted() {
		return deleted;
	}

	public void setDeleted(String deleted) {
		this.deleted = deleted;
	}

	public String getRestored() {
		return restored;
	}

	public void setRestored(String restored) {
		this.restored = restored;
	}

	public String getBranchSummary() {
		return branchSummary;
	}

	public void setBranchSummary(String branchSummary) {
		this.branchSummary = branchSummary;
	}

	public String getProgressiveSummary() {
		return progressiveSummary;
	}

	public void setProgressiveSummary(String progressiveSummary) {
		this.progressiveSummary = progressiveSummary;
	}

	public String getCkycAssigned() {
		return ckycAssigned;
	}

	public void setCkycAssigned(String ckycAssigned) {
		this.ckycAssigned = ckycAssigned;
	}

	public String getLegalPendency() {
		return legalPendency;
	}

	public void setLegalPendency(String legalPendency) {
		this.legalPendency = legalPendency;
	}

	public String getLegalFailed() {
		return legalFailed;
	}

	public void setLegalFailed(String legalFailed) {
		this.legalFailed = legalFailed;
	}

	public String getLegalDeleted() {
		return legalDeleted;
	}

	public void setLegalDeleted(String legalDeleted) {
		this.legalDeleted = legalDeleted;
	}

	public String getLegalRestored() {
		return legalRestored;
	}

	public void setLegalRestored(String legalRestored) {
		this.legalRestored = legalRestored;
	}

	public String getLegalBranchSummary() {
		return legalBranchSummary;
	}

	public void setLegalBranchSummary(String legalBranchSummary) {
		this.legalBranchSummary = legalBranchSummary;
	}

	public String getLegalProgressiveSummary() {
		return legalProgressiveSummary;
	}

	public void setLegalProgressiveSummary(String legalProgressiveSummary) {
		this.legalProgressiveSummary = legalProgressiveSummary;
	}

	public String getLegalCkycAssigned() {
		return legalCkycAssigned;
	}

	public void setLegalCkycAssigned(String legalCkycAssigned) {
		this.legalCkycAssigned = legalCkycAssigned;
	}

}
