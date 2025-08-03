package com.kyc.model;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


public class ImageType {
	private String ImageType;
	private String imageName;
	private String imageBlob;
	
	public String getImageType() {
		return ImageType;
	}
	public void setImageType(String imageType) {
		ImageType = imageType;
	}
	public String getImageName() {
		return imageName;
	}
	public void setImageName(String imageName) {
		this.imageName = imageName;
	}
	public String getImageBlob() {
		return imageBlob;
	}
	public void setImageBlob(String imageBlob) {
		this.imageBlob = imageBlob;
	}
	public ImageType(String imageType, String imageName, String imageBlob) {
		super();
		ImageType = imageType;
		this.imageName = imageName;
		this.imageBlob = imageBlob;
	}
	
	
	
	

}
