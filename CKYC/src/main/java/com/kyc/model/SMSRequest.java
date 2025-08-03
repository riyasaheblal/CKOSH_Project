package com.kyc.model;

public class SMSRequest {

//    public boolean sendSms (String customer_name, String customer_mobileNo,
//    		String customer_ckyc_Number, String Bank_Name, String Bank_Brand_Name,
//    		String API_SenderID, String API_Username, String API_Password, String API_Endpoint) throws Exception

	private String custName;
	private String custMobileNo;
	private String custCkycNo;
	private String bankName;
	private String bankBrandName;
	private String apiSenderId;
	private String apiUserName;
	private String apiPassword;
	private String apiEndPoint;
	private String token;
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getCustMobileNo() {
		return custMobileNo;
	}
	public void setCustMobileNo(String custMobileNo) {
		this.custMobileNo = custMobileNo;
	}
	public String getCustCkycNo() {
		return custCkycNo;
	}
	public void setCustCkycNo(String custCkycNo) {
		this.custCkycNo = custCkycNo;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getBankBrandName() {
		return bankBrandName;
	}
	public void setBankBrandName(String bankBrandName) {
		this.bankBrandName = bankBrandName;
	}
	public String getApiSenderId() {
		return apiSenderId;
	}
	public void setApiSenderId(String apiSenderId) {
		this.apiSenderId = apiSenderId;
	}
	public String getApiUserName() {
		return apiUserName;
	}
	public void setApiUserName(String apiUserName) {
		this.apiUserName = apiUserName;
	}
	public String getApiPassword() {
		return apiPassword;
	}
	public void setApiPassword(String apiPassword) {
		this.apiPassword = apiPassword;
	}
	public String getApiEndPoint() {
		return apiEndPoint;
	}
	public void setApiEndPoint(String apiEndPoint) {
		this.apiEndPoint = apiEndPoint;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
	
	
}
