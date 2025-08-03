package com.kyc.model;

public class MyProfileResponse {

	private String firstName;
	private String lastName;
	private String email;
	private String rowId;
	private String role;
	private String userMasterUserName;
	private String userMasterRecentPassword;
	private String User_Master_Password;
	
	

	public String getUser_Master_Password() {
		return User_Master_Password;
	}

	public void setUser_Master_Password(String user_Master_Password) {
		User_Master_Password = user_Master_Password;
	}

	public String getUserMasterRecentPassword() {
		return userMasterRecentPassword;
	}

	public void setUserMasterRecentPassword(String userMasterRecentPassword) {
		this.userMasterRecentPassword = userMasterRecentPassword;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRowId() {
		return rowId;
	}

	public void setRowId(String rowId) {
		this.rowId = rowId;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getUserMasterUserName() {
		return userMasterUserName;
	}

	public void setUserMasterUserName(String userMasterUserName) {
		this.userMasterUserName = userMasterUserName;
	}

}
