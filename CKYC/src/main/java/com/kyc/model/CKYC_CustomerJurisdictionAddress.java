package com.kyc.model;

public class CKYC_CustomerJurisdictionAddress
{
    private String jurisdictionAddIsSameAsFlag;
    private String addressType;
    private String line1;
    private String line2;
    private String line3;
    private String city_town_village;
    private String country;
    private String pinCode;
    private String addressProofType;
    public CKYC_CustomerJurisdictionAddress(String jurisdictionAddIsSameAsFlag, String addressType, String line1, String line2, String line3, String city_town_village, String country, String pinCode, String addressProofType)
    {
        this.jurisdictionAddIsSameAsFlag = jurisdictionAddIsSameAsFlag;
        this.addressType = addressType;
        this.line1 = line1;
        this.line2 = line2;
        this.line3 = line3;
        this.city_town_village = city_town_village;
        this.country = country;
        this.pinCode = pinCode;
        this.addressProofType = addressProofType;
    }
    public String getAddressProofType()
    {
        return this.addressProofType;
    }
    public void setAddressProofType(String addressProofType)
    {
        this.addressProofType = addressProofType;
    }
    public String getJurisdictionAddIsSameAsFlag()
    {
        return this.jurisdictionAddIsSameAsFlag;
    }
    public void setJurisdictionAddIsSameAsFlag(String jurisdictionAddIsSameAsFlag)
    {
        this.jurisdictionAddIsSameAsFlag = jurisdictionAddIsSameAsFlag;
    }
    public String getAddressType()
    {
        return this.addressType;
    }
    public void setAddressType(String addressType)
    {
        this.addressType = addressType;
    }
    public String getLine1()
    {
        return this.line1;
    }
    public void setLine1(String line1)
    {
        this.line1 = line1;
    }
    public String getLine2()
    {
        return this.line2;
    }
    public void setLine2(String line2)
    {
        this.line2 = line2;
    }
    public String getLine3()
    {
        return this.line3;
    }
    public void setLine3(String line3)
    {
        this.line3 = line3;
    }
    public String getCity_town_village()
    {
        return this.city_town_village;
    }
    public void setCity_town_village(String city_town_village)
    {
        this.city_town_village = city_town_village;
    }
    public String getCountry()
    {
        return this.country;
    }
    public void setCountry(String country)
    {
        this.country = country;
    }
    public String getPinCode()
    {
        return this.pinCode;
    }
    public void setPinCode(String pinCode)
    {
        this.pinCode = pinCode;
    }
}
