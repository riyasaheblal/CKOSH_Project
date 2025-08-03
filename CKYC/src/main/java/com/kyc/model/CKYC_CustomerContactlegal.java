package com.kyc.model;

public class CKYC_CustomerContactlegal
{
    private String officePhoneNo;
    private String residence_telephone_No;
    private String mobileNo1;
    private String mobileNo2;
    private String faxNo;
    private String email1;
    private String email2;
    public CKYC_CustomerContactlegal(String officePhoneNo, String residence_telephone_No, String mobileNo1, String mobileNo2, String faxNo, String email1, String email2)
    {
        this.officePhoneNo = officePhoneNo;
        this.residence_telephone_No = residence_telephone_No;
        this.mobileNo1 = mobileNo1;
        this.mobileNo2 = mobileNo2;
        this.faxNo = faxNo;
        this.email1 = email1;
        this.email2 = email2;
    }
    public String getOfficePhoneNo()
    {
        return this.officePhoneNo;
    }
    public void setOfficePhoneNo(String officePhoneNo)
    {
        this.officePhoneNo = officePhoneNo;
    }
    public String getResidence_telephone_No()
    {
        return this.residence_telephone_No;
    }
    public void setResidence_telephone_No(String residence_telephone_No)
    {
        this.residence_telephone_No = residence_telephone_No;
    }
    public String getMobileNo1()
    {
        return this.mobileNo1;
    }
    public void setMobileNo1(String mobileNo1)
    {
        this.mobileNo1 = mobileNo1;
    }
    public String getMobileNo2()
    {
        return this.mobileNo2;
    }
    public void setMobileNo2(String mobileNo2)
    {
        this.mobileNo2 = mobileNo2;
    }
    public String getFaxNo()
    {
        return this.faxNo;
    }
    public void setFaxNo(String faxNo)
    {
        this.faxNo = faxNo;
    }
    public String getEmail1()
    {
        return this.email1;
    }
    public void setEmail1(String email1)
    {
        this.email1 = email1;
    }
    public String getEmail2()
    {
        return this.email2;
    }
    public void setEmail2(String email2)
    {
        this.email2 = email2;
    }
}