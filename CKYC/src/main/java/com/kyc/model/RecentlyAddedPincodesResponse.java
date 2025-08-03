package com.kyc.model;

import java.util.Date;

public class RecentlyAddedPincodesResponse {

	private int pincode;
	private String district;
	private String stateCode;
	private String stateName;
	private String addedAt;
	private String addedBy;
	
	
	public String getAddedBy() {
		return addedBy;
	}
	public void setAddedBy(String addedBy) {
		this.addedBy = addedBy;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int i) {
		this.pincode = i;
	}
	public String getDistrict() {
		return district;
	}
	public void setDistrict(String district) {
		this.district = district;
	}
	public String getStateCode() {
		return stateCode;
	}
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	public String getStateName() {
		return stateName;
	}
	public void setStateName(String stateName) {
		this.stateName = stateName;
	}
	public String getAddedAt() {
		return addedAt;
	}
	public void setAddedAt(String date) {
		this.addedAt = date;
	}
	
	
	
}
