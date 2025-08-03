package com.kyc.model;

import java.util.List;

public class ReprocessLapsedRecordRequest {

	private String token;
	private List<CustomerInfo> listOfCustomerId;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public List<CustomerInfo> getListOfCustomerId() {
		return listOfCustomerId;
	}

	public void setListOfCustomerId(List<CustomerInfo> listOfCustomerId) {
		this.listOfCustomerId = listOfCustomerId;
	}

}
