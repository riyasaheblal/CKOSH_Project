package com.kyc.model;

import java.util.List;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Configuration
public class CkycAssignedRecordsCount {
	private int totalCount;
	private List<CkycAssignedResponse> data;
	public String error;

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public List<CkycAssignedResponse> getData() {
		return data;
	}

	public void setData(List<CkycAssignedResponse> data) {
		this.data = data;
	}
}
