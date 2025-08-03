package com.kyc.model;

import java.util.List;

public class FIReconResponseDataCount {

	private int totalCount;
	private List<FIReconResponseData> data;
	//public int errorCode;
	//public String message;

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public List<FIReconResponseData> getData() {
		return data;
	}

	public void setData(List<FIReconResponseData> data) {
		this.data = data;
	}

	

}
