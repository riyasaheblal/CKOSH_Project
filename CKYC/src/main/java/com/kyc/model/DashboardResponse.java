package com.kyc.model;

import java.time.LocalDateTime;

public class DashboardResponse {

	private Object data;
	private String lastLogin;
	private int errorCode;
	private Object legalCount;
	private Object indiCount;
	private String message;
	
   public DashboardResponse(Object data, String lastLogin, int errorCode, Object legalCount, Object indiCount,
			String message) {
		super();
		this.data = data;
		this.lastLogin = lastLogin;
		this.errorCode = errorCode;
		this.legalCount = legalCount;
		this.indiCount = indiCount;
		this.message = message;
	}

	public DashboardResponse() {
	// TODO Auto-generated constructor stub
}

	public Object getData() {
		return data;
	}

	public Object getLegalCount() {
		return legalCount;
	}

	public void setLegalCount(Object legalCount) {
		this.legalCount = legalCount;
	}

	public Object getIndiCount() {
		return indiCount;
	}

	public void setIndiCount(Object indiCount) {
		this.indiCount = indiCount;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public void setData(Object data) {
		this.data = data;
	}

	public String getLastLogin() {
		return lastLogin;
	}

	public void setLastLogin(String lastLogin) {
		this.lastLogin = lastLogin;
	}

	public int getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}

	@Override
	public String toString() {
		return "DashboardResponse [data=" + data + ", lastLogin=" + lastLogin + ", errorCode=" + errorCode
				+ ", legalCount=" + legalCount + ", indiCount=" + indiCount + ", message=" + message + "]";
	}
	
	

	

}