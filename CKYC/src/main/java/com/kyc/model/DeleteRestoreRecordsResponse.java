package com.kyc.model;

import java.util.List;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author shubham.k
 */
@Configuration
public class DeleteRestoreRecordsResponse {
	private List<String> failedCustomers;

	private String message;

	public List<String> getFailedCustomers() {
		return failedCustomers;
	}

	public void setFailedCustomers(List<String> failedCustomers) {
		this.failedCustomers = failedCustomers;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	
}