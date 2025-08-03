package com.kyc.model;

import java.util.List;

import org.springframework.context.annotation.Configuration;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Configuration
public class PendingRecordCount {
private int totalCount;
private List<PendingRecordsResponse> data;
private ReleatedResponse relatedRes;
public int error;
public String message;


public String getMessage() {
	return message;
}
public void setMessage(String message) {
	this.message = message;
}
public ReleatedResponse getRelatedRes() {
	return relatedRes;
}
public void setRelatedRes(ReleatedResponse relatedRes) {
	this.relatedRes = relatedRes;
}
public int getError() {
	return error;
}
public void setError(int error) {
	this.error = error;
}
public int getTotalCount() {
	return totalCount;
}
public void setTotalCount(int totalCount) {
	this.totalCount = totalCount;
}
public List<PendingRecordsResponse> getData() {
	return data;
}
public void setData(List<PendingRecordsResponse> data) {
	this.data = data;
}



}
