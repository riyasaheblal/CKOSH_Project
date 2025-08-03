package com.kyc.model;

import java.util.List;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Configuration
public class PendingCkycAssignedRecordsCount {
	private int totalCount;
	private List<PendingCkycAssignedResponse> data;
	public String error;

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public List<PendingCkycAssignedResponse> getData() {
		return data;
	}

	public void setData(List<PendingCkycAssignedResponse> data) {
		this.data = data;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	@Override
	public String toString() {
		return "PendingCkycAssignedRecordsCount [totalCount=" + totalCount + ", data=" + data + ", error=" + error
				+ "]";
	}

}
