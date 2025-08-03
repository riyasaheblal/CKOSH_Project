package com.kyc.model;

public class legalCustomerResidentialAddress
{
	
	//adress line `1
    private String line1;
    //adressline 2
    private String line2;
    //adress line 3
    private String line3;
    //city
    private String city_town_village;
    //country
    private String country;
    //pincode
    private String pinCode;
    //proff of Yes=01 no=02
    private String isProofOfAddressSubmitted;
    //ckyc poi mapping legal entity table --> identity proof check
    private String proofOfAddressSubmitted;
    private String proofAddressIdNumber;
    private String addressProofType;
     private String poa_other_value;

    public String getPoa_other_value() {
        return poa_other_value;
    }

    public void setPoa_other_value(String poa_other_value) {
        this.poa_other_value = poa_other_value;
    }
    
    
    
    
    public legalCustomerResidentialAddress(String line1, String line2, String line3, String city_town_village,
			String country, String pinCode, String isProofOfAddressSubmitted, String proofOfAddressSubmitted,
			String proofAddressIdNumber, String addressProofType, String poa_other_value) {
		super();
		this.line1 = line1;
		this.line2 = line2;
		this.line3 = line3;
		this.city_town_village = city_town_village;
		this.country = country;
		this.pinCode = pinCode;
		this.isProofOfAddressSubmitted = isProofOfAddressSubmitted;
		this.proofOfAddressSubmitted = proofOfAddressSubmitted;
		this.proofAddressIdNumber = proofAddressIdNumber;
		this.addressProofType = addressProofType;
		this.poa_other_value = poa_other_value;
	}


    public legalCustomerResidentialAddress(String line1, String line2, String line3, String city_town_village, String country, String pinCode, String proofOfAddressSubmitted, String proofAddressIdNumber, String isProofOfAddressSubmitted)
    {
        this.line1 = line1;
        this.line2 = line2;
        this.line3 = line3;
        this.city_town_village = city_town_village;
        this.country = country;
        this.pinCode = pinCode;
        this.proofOfAddressSubmitted = proofOfAddressSubmitted;
        this.proofAddressIdNumber = proofAddressIdNumber;
        this.isProofOfAddressSubmitted = isProofOfAddressSubmitted;
    }
    public String getIsProofOfAddressSubmitted()
    {
        return this.isProofOfAddressSubmitted;
    }
    public void setIsProofOfAddressSubmitted(String isProofOfAddressSubmitted)
    {
        this.isProofOfAddressSubmitted = isProofOfAddressSubmitted;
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
    public String getProofOfAddressSubmitted()
    {
        return this.proofOfAddressSubmitted;
    }
    public void setProofOfAddressSubmitted(String proofOfAddressSubmitted)
    {
        this.proofOfAddressSubmitted = proofOfAddressSubmitted;
    }
    public String getProofAddressIdNumber()
    {
        return this.proofAddressIdNumber;
    }
    public void setProofAddressIdNumber(String proofAddressIdNumber)
    {
        this.proofAddressIdNumber = proofAddressIdNumber;
    }
    public String getAddressProofType()
    {
        return this.addressProofType;
    }
    public void setAddressProofType(String addressProofType)
    {
        this.addressProofType = addressProofType;
    }
}