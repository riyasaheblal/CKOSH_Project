package com.kyc.model;

import java.util.List;

public class SUCFAILRES {

	
	private int Success;
	private int Failed;
	private  int Total;
	private List<String> FailedCIF;
	public int getSuccess() {
		return Success;
	}
	public void setSuccess(int success) {
		Success = success;
	}
	public int getFailed() {
		return Failed;
	}
	public void setFailed(int failed) {
		Failed = failed;
	}
	public int getTotal() {
		return Total;
	}
	public void setTotal(int total) {
		Total = total;
	}
	public List<String> getFailedCIF() {
		return FailedCIF;
	}
	public void setFailedCIF(List<String> failedCIF) {
		FailedCIF = failedCIF;
	}

	
	
	
	
	
}
