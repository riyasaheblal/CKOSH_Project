package com.kyc.model;

public class CIFData {
    private Long customerId;
    private String ckycNumber;
	public CIFData(Long customerId, String ckycNumber) {
		super();
		this.customerId = customerId;
		this.ckycNumber = ckycNumber;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public String getCkycNumber() {
		return ckycNumber;
	}
	public void setCkycNumber(String ckycNumber) {
		this.ckycNumber = ckycNumber;
	}
    
    
    
}
