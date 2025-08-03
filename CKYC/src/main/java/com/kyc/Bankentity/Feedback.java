package com.kyc.Bankentity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Bank_Feedback")
public class Feedback {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name="Description")
	private String Remarks;
	
	@Column(name="Feedback_Type")
	private String feedbackType;
	
	@Column(name="Bank_Name")
	private String bankName;
	
	@Column(name="userId")
	private String userId;
	
	@Column(name="user_role")
	private String userRole;
	
	@Column(name="user",nullable = true)
	private String user;
	
	@Column(name="timeStamp")
	private Timestamp timestamp;
	
	@Column(name="userConsent")
	private String userConsent;
	
	@Column(name="isFilePresent")
	private String isFilePresent;
	
	
	public String getIsFilePresent() {
		return isFilePresent;
	}
	public void setIsFilePresent(String isFilePresent) {
		this.isFilePresent = isFilePresent;
	}
	public String getUserConsent() {
		return userConsent;
	}
	public void setUserConsent(String userConsent) {
		this.userConsent = userConsent;
	}
	public Timestamp getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	public String getRemarks() {
		return Remarks;
	}
	public void setRemarks(String remarks) {
		Remarks = remarks;
	}
	public String getFeedbackType() {
		return feedbackType;
	}
	public void setFeedbackType(String feedbackType) {
		this.feedbackType = feedbackType;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getUserRole() {
		return userRole;
	}
	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}
	
	
}
