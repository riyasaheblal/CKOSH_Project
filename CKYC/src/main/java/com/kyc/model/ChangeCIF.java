package com.kyc.model;

public class ChangeCIF {

	private long customerId;
	private int oldBranch;
	private int newBranch;

	public ChangeCIF() {
	}

	public long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}

	public int getOldBranch() {
		return oldBranch;
	}

	public void setOldBranch(int oldBranch) {
		this.oldBranch = oldBranch;
	}

	public int getNewBranch() {
		return newBranch;
	}

	public void setNewBranch(int newBranch) {
		this.newBranch = newBranch;
	}

	public ChangeCIF(long customerId, int oldBranch, int newBranch) {
		super();
		this.customerId = customerId;
		this.oldBranch = oldBranch;
		this.newBranch = newBranch;
	}

}
