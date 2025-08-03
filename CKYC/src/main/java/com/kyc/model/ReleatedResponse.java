package com.kyc.model;

public class ReleatedResponse {

	private String message;
	private String flag;
	private int errorCode;
	private String type;
	private int rowId;
	private String apiCall;
	
	
	
	
	public String getApiCall() {
		return apiCall;
	}
	public void setApiCall(String apiCall) {
		this.apiCall = apiCall;
	}
	public int getRowId() {
		return rowId;
	}
	public void setRowId(int rowId) {
		this.rowId = rowId;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}

	public int getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	
}
