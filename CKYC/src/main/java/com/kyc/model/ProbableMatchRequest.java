package com.kyc.model;
import org.springframework.context.annotation.Configuration;
@Configuration
public class ProbableMatchRequest
{
	private String type;
	private String token;
	private String start;
	private String length;
	private String branch_id;
	public String getType()
	{
		return type;
	}
	public void setType (String type)
	{
		this.type = type;
	}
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
	public String getBranch_id()
	{
		return branch_id;
	}
	public void setBranch_id (String branch_id)
	{
		this.branch_id = branch_id;
	}
}