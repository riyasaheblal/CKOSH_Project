package com.kyc.model;
import org.springframework.context.annotation.Configuration;
@Configuration
public class ViewCustomerStatusRequest
{
	private String token;
	private String customerId;
	public String getToken()
	{
		return token;
	}
	public void setToken (String token)
	{
		this.token = token;
	}
	public String getCustomerId()
	{
		return customerId;
	}
	public void setCustomerId (String customerId)
	{
		this.customerId = customerId;
	}
}