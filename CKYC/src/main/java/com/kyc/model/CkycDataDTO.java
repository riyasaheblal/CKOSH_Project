package com.kyc.model;

public class CkycDataDTO {

	private String branchId;
	private String customerId;
	
	private String firstName;
	private String middleName;
	private String lastName;
	private String ckycDataCol1;
	private String errorDetails;

	public String getBranchId() {
		return branchId;
	}

	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getCkycDataCol1() {
		return ckycDataCol1;
	}

	public void setCkycDataCol1(String ckycDataCol1) {
		this.ckycDataCol1 = ckycDataCol1;
	}

	public String getErrorDetails() {
		return errorDetails;
	}

	public void setErrorDetails(String errorDetails) {
		this.errorDetails = errorDetails;
	}

}
