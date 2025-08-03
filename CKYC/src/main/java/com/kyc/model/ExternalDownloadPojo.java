package com.kyc.model;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ExternalDownloadPojo {
	
	 private String ckycNo;
	    private String authFactorType;
	    private String authFactor;
	    private String insCode;
	    private String token
	    ;
	   
	    
		
		public String getToken() {
			return token;
		}
		public void setToken(String token) {
			this.token = token;
		}
		public String getCkycNo() {
			return ckycNo;
		}
		public void setCkycNo(String ckycNo) {
			this.ckycNo = ckycNo;
		}
		public String getAuthFactorType() {
			return authFactorType;
		}
		public void setAuthFactorType(String authFactorType) {
			this.authFactorType = authFactorType;
		}
		public String getAuthFactor() {
			return authFactor;
		}
		public void setAuthFactor(String authFactor) {
			this.authFactor = authFactor;
		}
		public String getInsCode() {
			return insCode;
		}
		public void setInsCode(String insCode) {
			this.insCode = insCode;
		}
	    
		
		
	    

}
