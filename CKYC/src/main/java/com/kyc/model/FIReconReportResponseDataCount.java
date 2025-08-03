package com.kyc.model;

import java.util.List;

public class FIReconReportResponseDataCount {
	private int totalCount;
	private List<FIReconReportData> data;

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	public List<FIReconReportData> getData() {
		return data;
	}

	public void setData(List<FIReconReportData> data) {
		this.data = data;
	}

}
