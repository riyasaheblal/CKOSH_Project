package com.kyc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "ResidencyStatusMapping")
public class ResidencyStatusMapping {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "ckyc_id", nullable = false, length = 20)
	private String ckycId;
	@Column(name = "ckyc_description", nullable = false, length = 20)
	private String ckycDescription;
	@Column(name = "cbs_id", nullable = false, length = 20)
	private String cbsId;
	@Column(name = "cbs_description", nullable = false, length = 20)
	private String cbsDescription;

	// Getters and Setters
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	public String getCkycId() {
		return ckycId;
	}
	public void setCkycId(String ckycId) {
		this.ckycId = ckycId;
	}

	public String getCkycDescription() {
		return ckycDescription;
	}
	public void setCkycDescription(String ckycDescription) {
		this.ckycDescription = ckycDescription;
	}

	public String getCbsId() {
		return cbsId;
	}
	public void setCbsId(String cbsId) {
		this.cbsId = cbsId;
	}

	public String getCbsDescription() {
		return cbsDescription;
	}
	public void setCbsDescription(String cbsDescription) {
		this.cbsDescription = cbsDescription;
	}
}
