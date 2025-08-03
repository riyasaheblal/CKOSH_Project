package com.kyc.model;


public class CurrentAddress
{
    private String Flag_indicating_if_Proof_of_Identity_and_Address_is_same_as_current_Address;
    private String line1;
    private String line2;
    private String line3;
    private String city_town_village;
    private String district;
    private String state;
    private String country;
    private String pinCode;
    private String Proof_submitted_for_Proof_of_Identity_and_Address;
    private String addressProofNumber;
    
    public CurrentAddress(String city_town_village) {
		super();
		this.city_town_village = city_town_village;
	}
	public String getFlag_indicating_if_Proof_of_Identity_and_Address_is_same_as_current_Address()
    {
        return this.Flag_indicating_if_Proof_of_Identity_and_Address_is_same_as_current_Address;
    }
    public void setFlag_indicating_if_Proof_of_Identity_and_Address_is_same_as_current_Address(String Flag_indicating_if_Proof_of_Identity_and_Address_is_same_as_current_Address)
    {
        this.Flag_indicating_if_Proof_of_Identity_and_Address_is_same_as_current_Address = Flag_indicating_if_Proof_of_Identity_and_Address_is_same_as_current_Address;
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
    public String getDistrict()
    {
        return this.district;
    }
    public void setDistrict(String district)
    {
        this.district = district;
    }
    public String getState()
    {
        return this.state;
    }
    public void setState(String state)
    {
        this.state = state;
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
    public String getProof_submitted_for_Proof_of_Identity_and_Address()
    {
        return this.Proof_submitted_for_Proof_of_Identity_and_Address;
    }
    public void setProof_submitted_for_Proof_of_Identity_and_Address(String Proof_submitted_for_Proof_of_Identity_and_Address)
    {
        this.Proof_submitted_for_Proof_of_Identity_and_Address = Proof_submitted_for_Proof_of_Identity_and_Address;
    }
    public String getAddressProofNumber()
    {
        return this.addressProofNumber;
    }
    public void setAddressProofNumber(String addressProofNumber)
    {
        this.addressProofNumber = addressProofNumber;
    }
  
}
