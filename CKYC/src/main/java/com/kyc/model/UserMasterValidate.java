package com.kyc.model;

import java.sql.Date;
import java.time.LocalDateTime;

public class UserMasterValidate {

	private Integer idUser_Master;
	private String User_Master_User_Name;
	private String User_Master_Password;
	private String mobile_no;
	private LocalDateTime validateotptime;
	private int User_Master_Role;
	private int signinAttempt;

	// added by santosh salunkhe
	private String User_Master_Recent_Password;
	private Date Password_Change_Date;

	public Date getPassword_Change_Date() {
		return Password_Change_Date;
	}

	public void setPassword_Change_Date(Date password_Change_Date) {
		Password_Change_Date = password_Change_Date;
	}

	public String getUser_Master_Recent_Password() {
		return User_Master_Recent_Password;
	}

	public void setUser_Master_Recent_Password(String user_Master_Recent_Password) {
		User_Master_Recent_Password = user_Master_Recent_Password;
	}

	public Integer getIdUser_Master() {
		return idUser_Master;
	}

	public void setIdUser_Master(Integer idUser_Master) {
		this.idUser_Master = idUser_Master;
	}

	public int getSigninAttempt() {
		return signinAttempt;
	}

	public void setSigninAttempt(int signinAttempt) {
		this.signinAttempt = signinAttempt;
	}

	public int getUser_Master_Role() {
		return User_Master_Role;
	}

	public void setUser_Master_Role(int user_Master_Role) {
		User_Master_Role = user_Master_Role;
	}

	public String getUser_Master_User_Name() {
		return User_Master_User_Name;
	}

	public void setUser_Master_User_Name(String user_Master_User_Name) {
		User_Master_User_Name = user_Master_User_Name;
	}

	public String getUser_Master_Password() {
		return User_Master_Password;
	}

	public void setUser_Master_Password(String user_Master_Password) {
		User_Master_Password = user_Master_Password;
	}

	public String getMobile_no() {
		return mobile_no;
	}

	public void setMobile_no(String mobile_no) {
		this.mobile_no = mobile_no;
	}

	public LocalDateTime getValidateotptime() {
		return validateotptime;
	}

	public void setValidateotptime(LocalDateTime validateotptime) {
		this.validateotptime = validateotptime;
	}

}
