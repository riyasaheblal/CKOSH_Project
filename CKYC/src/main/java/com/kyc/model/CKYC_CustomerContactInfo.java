package com.kyc.model;

public class CKYC_CustomerContactInfo
{
    private String homePhoneNo;
    private String officePhoneNo;
    private String mobileIsdCode;
    private String mobileNo;
    private String faxNo;
    private String email;
    private String email1,email2;
    private String remarks;
 
    
    public CKYC_CustomerContactInfo(String homePhoneNo, String officePhoneNo, String faxNo, String remarks) {
		super();
		this.homePhoneNo = homePhoneNo;
		this.officePhoneNo = officePhoneNo;
		this.faxNo = faxNo;
		this.remarks = remarks;
	}
	public CKYC_CustomerContactInfo(String homePhoneNo, String officePhoneNo, String mobileIsdCode, String mobileNo,
			String faxNo, String email, String email1, String email2, String remarks) {
		super();
		this.homePhoneNo = homePhoneNo;
		this.officePhoneNo = officePhoneNo;
		this.mobileIsdCode = mobileIsdCode;
		this.mobileNo = mobileNo;
		this.faxNo = faxNo;
		this.email = email;
		this.email1 = email1;
		this.email2 = email2;
		this.remarks = remarks;
	}
	public String getHomePhoneNo()
    {
        return this.homePhoneNo;
    }
    public void setHomePhoneNo(String homePhoneNo)
    {
        this.homePhoneNo = homePhoneNo;
    }
    public String getOfficePhoneNo()
    {
        return this.officePhoneNo;
    }
    public void setOfficePhoneNo(String officePhoneNo)
    {
        this.officePhoneNo = officePhoneNo;
    }
    public String getMobileIsdCode()
    {
        return this.mobileIsdCode;
    }
    public void setMobileIsdCode(String mobileIsdCode)
    {
        this.mobileIsdCode = mobileIsdCode;
    }
    public String getMobileNo()
    {
        return this.mobileNo;
    }
    public void setMobileNo(String mobileNo)
    {
        this.mobileNo = mobileNo;
    }
    public String getFaxNo()
    {
        return this.faxNo;
    }
    public void setFaxNo(String faxNo)
    {
        this.faxNo = faxNo;
    }
    public String getEmail()
    {
        return this.email;
    }
    public void setEmail(String email)
    {
        this.email = email;
    }
    public String getRemarks()
    {
        return this.remarks;
    }
    public void setRemarks(String remarks)
    {
        this.remarks = remarks;
    }
}