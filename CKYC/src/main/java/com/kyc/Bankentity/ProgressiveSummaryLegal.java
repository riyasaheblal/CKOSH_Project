package com.kyc.Bankentity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Legal_Progressive_Summary")
public class ProgressiveSummaryLegal {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "branch", length = 45)
	private String branch;

	@Column(name = "t1_approved_count", length = 45)
	private String t1ApprovedCount;

	@Column(name = "timestamp")
	private Date timestamp;

	@Column(name = "t2_approved_Count", length = 45, nullable = false)
	private String t2ApprovedCount;

	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getT1ApprovedCount() {
		return t1ApprovedCount;
	}

	public void setT1ApprovedCount(String t1ApprovedCount) {
		this.t1ApprovedCount = t1ApprovedCount;
	}

	public Date getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Date timestamp) {
		this.timestamp = timestamp;
	}

	public String getT2ApprovedCount() {
		return t2ApprovedCount;
	}

	public void setT2ApprovedCount(String t2ApprovedCount) {
		this.t2ApprovedCount = t2ApprovedCount;
	}
	
	

}
