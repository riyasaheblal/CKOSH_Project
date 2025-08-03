package com.kyc.model;

public class LapsedRecordResponse {

	private Integer rowId;
	private Integer branchId;
	private String customerID;
	private String name;
	private String batchNo;
	private String batchProcessingDate;
	private String errorMessage;

	public String getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	

	public Integer getRowId() {
		return rowId;
	}

	public void setRowId(Integer rowId) {
		this.rowId = rowId;
	}

	public Integer getBranchId() {
		return branchId;
	}

	public void setBranchId(Integer branchId) {
		this.branchId = branchId;
	}

	public String getCustomerID() {
		return customerID;
	}

	public void setCustomerID(String customerID) {
		this.customerID = customerID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBatchProcessingDate() {
		return batchProcessingDate;
	}

	public void setBatchProcessingDate(String batchProcessingDate) {
		this.batchProcessingDate = batchProcessingDate;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public LapsedRecordResponse(Integer branchId, String customerID, String name, String batchNo,
			 String errorMessage,String batchProcessingDate) {
		
		this.branchId = branchId;
		this.customerID = customerID;
		this.name = name;
		this.batchNo = batchNo;
		this.errorMessage = errorMessage;

		this.batchProcessingDate = batchProcessingDate;
	}

	public LapsedRecordResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

}
