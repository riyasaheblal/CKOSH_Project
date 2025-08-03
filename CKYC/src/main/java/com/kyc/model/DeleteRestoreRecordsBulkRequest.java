package com.kyc.model;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.MultipartFile;
@Configuration
public class DeleteRestoreRecordsBulkRequest
{
    private String type;
    private String value;
    private String token;
    private String customerId;
    private MultipartFile file;
    
    
    
    
	public MultipartFile getFile() {
		return file;
	}
	public void setFile(MultipartFile file) {
		this.file = file;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	
    
    
   
}
