package com.kyc.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class DeleteCif {
	@Schema(example = "807131007095")
	private String customerId;
	@Schema(example = "1")
	private int rowId;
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
	
}
