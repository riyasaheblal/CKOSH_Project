package com.kyc.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class AddPincodeReq {

	
	@Schema(example = "300098")
	private String pincode;
	@Schema(example = "Kurla")
	private String districtName;
	@Schema(example = "")
	private String token;
	@Schema(example = "MH")
	private String stateCode;
	@Schema(example = "Maharashtra")
	private String stateName;
	@Schema(example = "OK")
	private String button;
	
	
	
	public String getButton() {
		return button;
	}
	public void setButton(String button) {
		this.button = button;
	}
	public String getStateName() {
		return stateName;
	}
	public void setStateName(String stateName) {
		this.stateName = stateName;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getDistrictName() {
		return districtName;
	}
	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getStateCode() {
		return stateCode;
	}
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	
	
	
}
