package com.kyc.model;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public class imageUploadRequest {
	private String customerId;
	private String rowId;
    private String token;
    private String sendToChecker;
    private List<ImageType> images;
    
	public String getRowId() {
		return rowId;
	}
	public void setRowId(String rowId) {
		this.rowId = rowId;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
	public List<ImageType> getImages() {
		return images;
	}
	public void setImages(List<ImageType> images) {
		this.images = images;
	}
	public String getSendToChecker() {
		return sendToChecker;
	}
	public void setSendToChecker(String sendToChecker) {
		this.sendToChecker = sendToChecker;
	}
	
    
}
