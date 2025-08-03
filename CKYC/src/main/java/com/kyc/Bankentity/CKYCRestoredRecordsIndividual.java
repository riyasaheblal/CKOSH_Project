package com.kyc.Bankentity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CKYC_Restored_Records_Individual")
public class CKYCRestoredRecordsIndividual {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Integer id;

	@Column(name = "customer_id", length = 255)
	private String customerId;

	@Column(name = "branch_id")
	private Integer branchId;

	@Column(name = "restored_on")
	private Timestamp restoredOn;

	@Column(name = "updated_by", length = 255)
	private String updatedBy;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public Integer getBranchId() {
		return branchId;
	}

	public void setBranchId(Integer branchId) {
		this.branchId = branchId;
	}

	public Timestamp getRestoredOn() {
		return restoredOn;
	}

	public void setRestoredOn(Timestamp restoredOn) {
		this.restoredOn = restoredOn;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

}
