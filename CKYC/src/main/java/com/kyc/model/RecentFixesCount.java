package com.kyc.model;
import java.util.List;
import org.springframework.context.annotation.Configuration;
import com.fasterxml.jackson.annotation.JsonInclude;
@JsonInclude(JsonInclude.Include.NON_NULL)
@Configuration
public class RecentFixesCount
{
	private int totalCount;
    public String error;
    private List <RecentFixesResponse> data;
	public int getTotalCount()
	{
		return totalCount;
	}
	public void setTotalCount (int totalCount)
	{
		this.totalCount = totalCount;
	}
	public String getError()
	{
		return error;
	}
	public void setError (String error)
	{
		this.error = error;
	}
	public List <RecentFixesResponse> getData()
	{
		return data;
	}
	public void setData (List <RecentFixesResponse> data)
	{
		this.data = data;
	}
}