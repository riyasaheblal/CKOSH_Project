package com.kyc.model;


public class SendOtpreq {
private String otp;
	 private String requestid;
	    private String insCode;
	    private String token  ;
	    private String ckycNo;
	    private String bankCode;
	    
	    
	    
		public String getBankCode() {
			return bankCode;
		}
		public void setBankCode(String bankCode) {
			this.bankCode = bankCode;
		}
		public String getCkycNo() {
			return ckycNo;
		}
		public void setCkycNo(String ckycNo) {
			this.ckycNo = ckycNo;
		}
		public String getOtp() {
			return otp;
		}
		public void setOtp(String otp) {
			this.otp = otp;
		}
		public String getRequestid() {
			return requestid;
		}
		public void setRequestid(String requestid) {
			this.requestid = requestid;
		}
		public String getInsCode() {
			return insCode;
		}
		public void setInsCode(String insCode) {
			this.insCode = insCode;
		}
		public String getToken() {
			return token;
		}
		public void setToken(String token) {
			this.token = token;
		}
		
		public SendOtpreq(String otp, String requestid, String insCode, String token) {
			super();
			this.otp = otp;
			this.requestid = requestid;
			this.insCode = insCode;
			this.token = token;
		}
		
	    
	    
}
