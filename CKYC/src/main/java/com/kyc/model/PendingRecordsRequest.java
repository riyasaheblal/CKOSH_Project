package com.kyc.model;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
@Configuration
public class PendingRecordsRequest
{
	@Schema(example = "Y")
    private String flag;
	@Schema(example = "1")
    private String type;
	@Schema(example = "46002747426")
    private String searchId;
	@Schema(example = "")
    private String token;
	@Schema(example = "all/amend")
    private String action;
	@Schema(example = "2024-01-16")
	@JsonProperty("startDate") 
    private String startDate;
	@Schema(example = "2024-01-16")
	@JsonProperty("endDate")  
    private String endDate;
	@Schema(example = "0")
    private int start;
	@Schema(example = "10")
    private int length;
	@Schema(example = "10")
    private int rowId;
	private String primaryId;
	
	
	
	
	
	
	
	
   
	public String getPrimaryId() {
		return primaryId;
	}
	public void setPrimaryId(String primaryId) {
		this.primaryId = primaryId;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	public int getRowId() {
		return rowId;
	}
	public void setRowId(int rowId) {
		this.rowId = rowId;
	}
	public String getType()
    {
        return type;
    }
    public void setType (String type)
    {
        this.type = type;
    }
    public int getStart()
    {
        return start;
    }
    public void setStart (int start)
    {
        this.start = start;
    }
    public int getLength()
    {
        return length;
    }
    public void setLength (int length)
    {
        this.length = length;
    }
    public String getStartDate()
    {
        return startDate;
    }
    public void setStartDate (String startDate)
    {
        this.startDate = startDate;
    }
    public String getEndDate()
    {
        return endDate;
    }
    public void setEndDate (String endDate)
    {
        this.endDate = endDate;
    }
    public String getAction()
    {
        return action;
    }
    public void setAction (String action)
    {
        this.action = action;
    }
    public String getSearchId()
    {
        return searchId;
    }
    public void setSearchId (String searchId)
    {
        this.searchId = searchId;
    }
    public String getToken()
    {
        return token;
    }
    public void setToken (String token)
    {
        this.token = token;
    }
}