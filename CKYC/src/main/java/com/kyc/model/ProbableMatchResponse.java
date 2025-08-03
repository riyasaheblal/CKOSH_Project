package com.kyc.model;
import java.util.Date;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonFormat;
@Configuration
public class ProbableMatchResponse
{
	private int rowId;
	private String customerID;
	private String customerName;
	private int branch;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
	private Date date;
	private String referenceNumber;
	public int getRowId()
	{
		return rowId;
	}
	public void setRowId (int rowId)
	{
		this.rowId = rowId;
	}
	public String getCustomerID()
	{
		return customerID;
	}
	public void setCustomerID (String customerID)
	{
		this.customerID = customerID;
	}
	public String getCustomerName()
	{
		return customerName;
	}
	public void setCustomerName (String customerName)
	{
		this.customerName = customerName;
	}
	public int getBranch()
	{
		return branch;
	}
	public void setBranch (int branch)
	{
		this.branch = branch;
	}
	public Date getDate()
	{
		return date;
	}
	public void setDate (Date date)
	{
		this.date = date;
	}
	public String getReferenceNumber()
	{
		return referenceNumber;
	}
	public void setReferenceNumber (String referenceNumber)
	{
		this.referenceNumber = referenceNumber;
	}
}