package com.kyc.model;
import java.util.Date;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonFormat;
/**
 *
 * @author santosh.r
 */
@Configuration
public class LeFailedRecordsResponse
{
    private Integer rowId;
    private Integer branch;
    private String customerId;
    private String data;
    private String images;
    private String name;
    private String error;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
    private Date ammendDate;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
    private Date stageOneResponse;
    
    
    

	
	/**
	 * @return the stageOneResponse
	 */
	public Date getStageOneResponse() {
		return stageOneResponse;
	}
	/**
	 * @param stageOneResponse the stageOneResponse to set
	 */
	public void setStageOneResponse(Date stageOneResponse) {
		this.stageOneResponse = stageOneResponse;
	}
	public Date getAmmendDate() {
		return ammendDate;
	}
	public void setAmmendDate(Date ammendDate) {
		this.ammendDate = ammendDate;
	}
	public Integer getRowId()
    {
        return rowId;
    }
    public void setRowId (Integer rowId)
    {
        this.rowId = rowId;
    }
    public Integer getBranch()
    {
        return branch;
    }
    public void setBranch (Integer branch)
    {
        this.branch = branch;
    }
    public String getCustomerId()
    {
        return customerId;
    }
    public void setCustomerId (String customerId)
    {
        this.customerId = customerId;
    }
    public String getData()
    {
        return data;
    }
    public void setData (String data)
    {
        this.data = data;
    }
    public String getImages()
    {
        return images;
    }
    public void setImages (String images)
    {
        this.images = images;
    }
    public String getName()
    {
        return name;
    }
    public void setName (String name)
    {
        this.name = name;
    }
    public String getError()
    {
        return error;
    }
    public void setError (String error)
    {
        this.error = error;
    }
}