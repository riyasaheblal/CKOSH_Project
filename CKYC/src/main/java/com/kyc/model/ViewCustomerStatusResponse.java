package com.kyc.model;
import org.springframework.context.annotation.Configuration;
@Configuration
public class ViewCustomerStatusResponse
{
	private String statusDescriptionIndividual;
	private String statusDescriptionLegal;
	private String customertype;
	public String getStatusDescriptionIndividual()
	{
		return statusDescriptionIndividual;
	}
	public void setStatusDescriptionIndividual (String statusDescriptionIndividual)
	{
		this.statusDescriptionIndividual = statusDescriptionIndividual;
	}
	public String getStatusDescriptionLegal()
	{
		return statusDescriptionLegal;
	}
	public void setStatusDescriptionLegal (String statusDescriptionLegal)
	{
		this.statusDescriptionLegal = statusDescriptionLegal;
	}
	public String getCustomertype()
	{
		return customertype;
	}
	public void setCustomertype (String customertype)
	{
		this.customertype = customertype;
	}
}