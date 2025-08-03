package com.kyc.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ViewCustDetailsResponse {
	
	// follow strictly camel casing for declaring fields because the are going to be shown as it is in front end.
	// for eg..., customerId --> Customer Id, resedentialAddressLine1 ---> Residential Address Line1
	
	private String customerId;
	private String fullName;
	private String status;
	private String customerType;
	private String branch;
	private String ckycNo;
	private String batchNo;
	private String linkedCustomer;
	private String mobileNo;
	
	private String residentialAddressLine1;
	private String residentialAddressLine2;
	private String residentialAddressLine3;
	private String residentialAddressPinCode;
	
	private String correspondingAddressLine1;
	private String correspondingAddressLine2;
	private String correspondingAddressLine3;
	private String correspondingAddressPinCode;
	
	private String lastUpdatedBy;
	private String lastUpdatedOn;

	private String responseOneTime;
	private String periodicResponse;
	private String ammendDate;
	private String createDate;
	
	
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getCustomerType() {
		return customerType;
	}
	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getCkycNo() {
		return ckycNo;
	}
	public void setCkycNo(String ckycNo) {
		this.ckycNo = ckycNo;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public String getLinkedCustomer() {
		return linkedCustomer;
	}
	public void setLinkedCustomer(String linkedCustomer) {
		this.linkedCustomer = linkedCustomer;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	
	public String getResedentialAddressLine1() {
		return residentialAddressLine1;
	}
	public void setResedentialAddressLine1(String resedentialAddressLine1) {
		this.residentialAddressLine1 = resedentialAddressLine1;
	}
	public String getResedentialAddressLine2() {
		return residentialAddressLine2;
	}
	public void setResedentialAddressLine2(String resedentialAddressLine2) {
		this.residentialAddressLine2 = resedentialAddressLine2;
	}
	public String getResedentialAddressLine3() {
		return residentialAddressLine3;
	}
	public void setResedentialAddressLine3(String resedentialAddressLine3) {
		this.residentialAddressLine3 = resedentialAddressLine3;
	}
	public String getResedentialAddressPinCode() {
		return residentialAddressPinCode;
	}
	public void setResedentialAddressPinCode(String resedentialAddressPinCode) {
		this.residentialAddressPinCode = resedentialAddressPinCode;
	}
	public String getCorrespondingAddressLine1() {
		return correspondingAddressLine1;
	}
	public void setCorrespondingAddressLine1(String correspondingAddressLine1) {
		this.correspondingAddressLine1 = correspondingAddressLine1;
	}
	public String getCorrespondingAddressLine2() {
		return correspondingAddressLine2;
	}
	public void setCorrespondingAddressLine2(String correspondingAddressLine2) {
		this.correspondingAddressLine2 = correspondingAddressLine2;
	}
	public String getCorrespondingAddressLine3() {
		return correspondingAddressLine3;
	}
	public void setCorrespondingAddressLine3(String correspondingAddressLine3) {
		this.correspondingAddressLine3 = correspondingAddressLine3;
	}
	public String getCorrespondingAddressPinCode() {
		return correspondingAddressPinCode;
	}
	public void setCorrespondingAddressPinCode(String correspondingAddressPinCode) {
		this.correspondingAddressPinCode = correspondingAddressPinCode;
	}
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	public String getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	public void setLastUpdatedOn(String lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
	public String getResponseOneTime() {
		return responseOneTime;
	}
	public void setResponseOneTime(String responseOneTime) {
		this.responseOneTime = responseOneTime;
	}
	public String getPeriodicResponse() {
		return periodicResponse;
	}
	public void setPeriodicResponse(String periodicResponse) {
		this.periodicResponse = periodicResponse;
	}
	public String getAmmendDate() {
		return ammendDate;
	}
	public void setAmmendDate(String ammendDate) {
		this.ammendDate = ammendDate;
	}
	public String getCreateDate() {
		return createDate;
	}
	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}
	
}
