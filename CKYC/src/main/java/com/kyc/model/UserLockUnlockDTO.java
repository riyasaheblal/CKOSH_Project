package com.kyc.model;

public class UserLockUnlockDTO 
{
	String token;
	String type;
	String userName;
	
	
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}

	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userid) {
		userName = userid;
	}
	@Override
	public String toString() {
		return "Admin_Func_DTO_Lock_Ulock [token=" + token + ", type=" + type + ", Userid=" + userName + "]";
	}
	

}
