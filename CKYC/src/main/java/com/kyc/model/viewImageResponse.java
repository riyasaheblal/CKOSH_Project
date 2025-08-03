package com.kyc.model;

public class viewImageResponse {
	
	private String imageType;
	private byte[] Image;
	public String getImageType() {
		return imageType;
	}
	public void setImageType(String imageType) {
		this.imageType = imageType;
	}
	public byte[] getImage() {
		return Image;
	}
	public void setImage(byte[] image) {
		Image = image;
	}
	public viewImageResponse(String imageType, byte[] image) {
		super();
		this.imageType = imageType;
		Image = image;
	}
	public viewImageResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
