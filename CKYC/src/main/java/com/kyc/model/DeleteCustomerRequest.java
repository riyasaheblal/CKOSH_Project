package com.kyc.model;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

public class DeleteCustomerRequest {

	
	private List<DeleteCif> deleteCif;
	@Schema(example = "")
	private String token;
	public List<DeleteCif> getDeleteCif() {
		return deleteCif;
	}
	public void setDeleteCif(List<DeleteCif> deleteCif) {
		this.deleteCif = deleteCif;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
}
