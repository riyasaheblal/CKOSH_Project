package com.kyc.model;

public class ProgressiveSummaryReportResponse {

	private Integer id;
	private String branch;
	private String t1_approved_count;
	private String t2_approved_Count;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getT1_approved_count() {
		return t1_approved_count;
	}

	public void setT1_approved_count(String t1_approved_count) {
		this.t1_approved_count = t1_approved_count;
	}

	public String getT2_approved_Count() {
		return t2_approved_Count;
	}

	public void setT2_approved_Count(String t2_approved_Count) {
		this.t2_approved_Count = t2_approved_Count;
	}

}
