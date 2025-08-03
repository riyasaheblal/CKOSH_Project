package com.kyc.model;

public class UserManagementModel {

	private int serialNumber;
	private String userMasterUserName;
	private String userRole;
	private String userMasterBranch;
	private String fullName;
	private String status;

	public int getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(int serialNumber) {
		this.serialNumber = serialNumber;
	}

	
	public String getUserRole() {
		return userRole;
	}

	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}

	

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUserMasterUserName() {
		return userMasterUserName;
	}

	public void setUserMasterUserName(String userMasterUserName) {
		this.userMasterUserName = userMasterUserName;
	}

	public String getUserMasterBranch() {
		return userMasterBranch;
	}

	public void setUserMasterBranch(String userMasterBranch) {
		this.userMasterBranch = userMasterBranch;
	}
	
	

}
