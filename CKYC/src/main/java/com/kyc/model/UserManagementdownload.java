package com.kyc.model;

import java.util.List;
import java.util.Map;

public class UserManagementdownload {
private int totalCount;
private List<Map<String, Object>> data;
public int getTotalCount() {
	return totalCount;
}
public void setTotalCount(int totalCount) {
	this.totalCount = totalCount;
}
public List<Map<String, Object>> getData() {
	return data;
}
public void setData(List<Map<String, Object>> data) {
	this.data = data;
}
public UserManagementdownload(int totalCount, List<Map<String, Object>> data) {
	super();
	this.totalCount = totalCount;
	this.data = data;
}



}
