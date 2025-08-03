package com.kyc.model;

import java.util.List;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Configuration
public class LegalPendingCifResponseCount {
	private int totalCount;
	private List<LegalPendingCIFResponse> data;
	public String error;

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public List<LegalPendingCIFResponse> getData() {
		return data;
	}

	public void setData(List<LegalPendingCIFResponse> data) {
		this.data = data;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

}
