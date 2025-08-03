package com.kyc.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class PendingFormRequest {

	@Schema(example = "29033965478")
	private String customerId;
	@Schema(example = "3301")
	private int rowId;
	@Schema(example = "")
	private String token;
	private String primaryId;

	
	
	
	
	

	public String getPrimaryId() {
		return primaryId;
	}
	public void setPrimaryId(String primaryId) {
		this.primaryId = primaryId;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public int getRowId() {
		return rowId;
	}
	public void setRowId(int rowId) {
		this.rowId = rowId;
	}
	public PendingFormRequest(String customerId, int rowId, String token) {
		super();
		this.customerId = customerId;
		this.rowId = rowId;
		this.token = token;
	}
	
	
	
}
