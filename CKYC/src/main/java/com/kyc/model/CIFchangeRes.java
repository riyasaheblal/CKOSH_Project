package com.kyc.model;

import java.util.List;

public class CIFchangeRes {

	private List<ChangeCIF> success;
	private List<ChangeCIF> failed;

	public List<ChangeCIF> getSuccess() {
		return success;
	}

	public void setSuccess(List<ChangeCIF> success) {
		this.success = success;
	}

	public List<ChangeCIF> getFailed() {
		return failed;
	}

	public void setFailed(List<ChangeCIF> failed) {
		this.failed = failed;
	}

}
