package com.kyc.model;

import java.util.List;

public class BatchCount1 {

	private List<GetBatchesRes1> data;
	private long count;

	public BatchCount1() {
		super();
		// TODO Auto-generated constructor stub
	}

	public List<GetBatchesRes1> getData() {
		return data;
	}

	public void setData(List<GetBatchesRes1> data) {
		this.data = data;
	}

	public long getCount() {
		return count;
	}

	public void setCount(long count) {
		this.count = count;
	}

	public BatchCount1(List<GetBatchesRes1> data, long count) {
		super();
		this.data = data;
		this.count = count;
	}

}
