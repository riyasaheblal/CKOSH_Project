package com.kyc.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class UserManagementReq {
	
	@Schema(example = "1234")
	private String userId;
	@Schema(example = "")
	private String token;
	@Schema(example = "manohar")
	private String firstName;
	@Schema(example = "1234")
	private String password;
	@Schema(example = "1")
	private String branch;
	@Schema(example = "mlk")
	private String cersaiId;
	@Schema(example = "VIJAY@gmail.com")
	private String email;
	@Schema(example = "kakinada")
	private String lastName;
	@Schema(example = "1234")
	private String confirmPassword;
	@Schema(example = "1")
	private String role;
	@Schema(example = "R-178")
	private String regionCode;
	@Schema(example = "Y")
	private String userStatus;
	@Schema(example = "0")
	private int start;
	@Schema(example = "10")
	private int length;
	@Schema(example = "")
	private int type;
	@Schema(example=" ")
	private String mobileNumber;
	
	
	
	
	
	
	
	
	
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
	public int getStart() {
		return start;
	}
	public void setStart(int start) {
		this.start = start;
	}
	public int getLength() {
		return length;
	}
	public void setLength(int length) {
		this.length = length;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getCersaiId() {
		return cersaiId;
	}
	public void setCersaiId(String cersaiId) {
		this.cersaiId = cersaiId;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getConfirmPassword() {
		return confirmPassword;
	}
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getRegionCode() {
		return regionCode;
	}
	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}
	public String getUserStatus() {
		return userStatus;
	}
	public void setUserStatus(String userStatus) {
		this.userStatus = userStatus;
	}
	public UserManagementReq(String userId, String token, String firstName, String password, String branch,
			String cersaiId, String email, String lastName, String confirmPassword, String role, String regionCode,
			String userStatus) {
		super();
		this.userId = userId;
		this.token = token;
		this.firstName = firstName;
		this.password = password;
		this.branch = branch;
		this.cersaiId = cersaiId;
		this.email = email;
		this.lastName = lastName;
		this.confirmPassword = confirmPassword;
		this.role = role;
		this.regionCode = regionCode;
		this.userStatus = userStatus;
	}
	public UserManagementReq() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
	
	
	

}
