package com.kyc.model;

import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonInclude;

@Configuration
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LoginResponse {
private String token ;
private String branch ;
//private String dashboard;
//private String Role;
private Map<Integer, String> sideMenu;
private List<Map<String,String>> branches;
private String RowId;
//private String bulkDeleteLimit;
private String themeSetting;
private FlagLogin flag;
private int role;

//private String dashboard;
//private String Role;

//created byriya
private String sftpExpiryMsg;
private String sftpExpiryDate;
private String downloadExportFlag;
//private String userExpiryFlag;





//==

public String getThemeSetting() {
	return themeSetting;
}



public FlagLogin getFlag() {
	return flag;
}



public void setFlag(FlagLogin flag) {
	this.flag = flag;
}



public void setThemeSetting(String themeSetting) {
	this.themeSetting = themeSetting;
}



//public String getBulkDeleteLimit() {
//	return bulkDeleteLimit;
//}
//
//
//
//public void setBulkDeleteLimit(String bulkDeleteLimit) {
//	this.bulkDeleteLimit = bulkDeleteLimit;
//}







//public String getUserExpiryFlag() {
//	return userExpiryFlag;
//}
//
//
//
//public void setUserExpiryFlag(String userExpiryFlag) {
//	this.userExpiryFlag = userExpiryFlag;
//}






public String getSftpExpiryMsg() {
	return sftpExpiryMsg;
}



public void setSftpExpiryMsg(String sftpExpiryMsg) {
	this.sftpExpiryMsg = sftpExpiryMsg;
}



public String getSftpExpiryDate() {
	return sftpExpiryDate;
}



public void setSftpExpiryDate(String sftpExpiryDate) {
	this.sftpExpiryDate = sftpExpiryDate;
}





public String getDownloadExportFlag() {
	return downloadExportFlag;
}



public void setDownloadExportFlag(String downloadExportFlag) {
	this.downloadExportFlag = downloadExportFlag;
}



public String getRowId() {
	return RowId;
}



public Map<Integer, String> getSideMenu() {
	return sideMenu;
}



public void setSideMenu(Map<Integer, String> sideMenu) {
	this.sideMenu = sideMenu;
}



public void setRowId(String rowId) {
	RowId = rowId;
}

public int getRole() {
	return role;
}
public void setRole(int role) {
	this.role = role;
}
public List<Map<String, String>> getBranches() {
	return branches;
}
public void setBranches(List<Map<String, String>> branches) {
	this.branches = branches;
}


//public String getRole() {
//	return Role;
//}
//public void setRole(String role) {
//	Role = role;
//}
//public String getDashboard() {
//	return dashboard;
//}
//public void setDashboard(String dashboard) {
//	this.dashboard = dashboard;
//}
public String getBranch() {
	return branch;
}
public void setBranch(String branch) {
	this.branch = branch;
}

public String getToken() {
	return token;
}
public void setToken(String token) {
	this.token = token;
}

public LoginResponse() {
	super();
	// TODO Auto-generated constructor stub
}




}
