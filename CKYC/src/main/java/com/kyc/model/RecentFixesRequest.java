package com.kyc.model;
import org.springframework.context.annotation.Configuration;
@Configuration
public class RecentFixesRequest
{
	private String token;
	private String start;
	private String length;
	
	public String getToken()
	{
		return token;
	}
	public void setToken (String token)
	{
		this.token = token;
	}
	public String getStart()
	{
		return start;
	}
	public void setStart (String start)
	{
		this.start = start;
	}
	public String getLength()
	{
		return length;
	}
	public void setLength (String length)
	{
		this.length = length;
	}
}