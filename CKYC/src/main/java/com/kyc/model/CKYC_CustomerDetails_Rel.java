package com.kyc.model;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonMerge;

public class CKYC_CustomerDetails_Rel
{
    @JsonMerge
    private CKYC_CustomerFullName maiden_name;
    @JsonMerge
    private CKYC_CustomerRelativeName father_spouse;
    @JsonMerge
    private CKYC_CustomerRelativeName father;
    @JsonMerge
    private CKYC_CustomerRelativeName mother;
    private String gender;
    private String martialStatus;
    private String nationality;
    private String occupation;
    private Date dob;
    @JsonMerge
    private IdentityProof identityProof;
    @JsonMerge
    private ProofOfAddress_Legal proofOfAddress;
    @JsonMerge
    private CKYC_Customer_OtherDetails otherDetails;
    private String panNumber_form60;
    private String din;
    private String relatedCustomerType;
    
    
    @Override
	public String toString() {
		return "CKYC_CustomerDetails_Rel [maiden_name=" + maiden_name + ", father_spouse=" + father_spouse + ", father="
				+ father + ", mother=" + mother + ", gender=" + gender + ", martialStatus=" + martialStatus
				+ ", nationality=" + nationality + ", occupation=" + occupation + ", dob=" + dob + ", identityProof="
				+ identityProof + ", proofOfAddress=" + proofOfAddress + ", otherDetails=" + otherDetails
				+ ", panNumber_form60=" + panNumber_form60 + ", din=" + din + ", relatedCustomerType="
				+ relatedCustomerType + "]";
	}
	public CKYC_CustomerDetails_Rel(CKYC_CustomerFullName maiden_name, CKYC_CustomerRelativeName father_spouse, CKYC_CustomerRelativeName mother, String gender, String martialStatus, String nationality, String occupation, Date dob, IdentityProof identityProof, ProofOfAddress_Legal proofOfAddress, CKYC_Customer_OtherDetails otherDetails)
    {
        this.maiden_name = maiden_name;
        this.father_spouse = father_spouse;
        this.mother = mother;
        this.gender = gender;
        this.martialStatus = martialStatus;
        this.nationality = nationality;
        this.occupation = occupation;
        this.dob = dob;
        this.identityProof = identityProof;
        this.proofOfAddress = proofOfAddress;
        this.otherDetails = otherDetails;
    }
    public CKYC_CustomerDetails_Rel(CKYC_CustomerFullName maiden_name, CKYC_CustomerRelativeName father_spouse, CKYC_CustomerRelativeName mother, String gender, String martialStatus, String nationality, String occupation, Date dob, IdentityProof identityProof, CKYC_Customer_OtherDetails otherDetails)
    {
        this.maiden_name = maiden_name;
        this.father_spouse = father_spouse;
        this.mother = mother;
        this.gender = gender;
        this.martialStatus = martialStatus;
        this.nationality = nationality;
        this.occupation = occupation;
        this.dob = dob;
        this.identityProof = identityProof;
        this.otherDetails = otherDetails;
    }
    public CKYC_CustomerDetails_Rel()
    {}
    public CKYC_CustomerFullName getMaiden_name()
    {
        return this.maiden_name;
    }
    public void setMaiden_name(CKYC_CustomerFullName maiden_name)
    {
        this.maiden_name = maiden_name;
    }
    public ProofOfAddress_Legal getProofOfAddress()
    {
        return this.proofOfAddress;
    }
    public void setProofOfAddress(ProofOfAddress_Legal proofOfAddress)
    {
        this.proofOfAddress = proofOfAddress;
    }
    public IdentityProof getIdentityProof()
    {
        return this.identityProof;
    }
    public void setIdentityProof(IdentityProof identityProof)
    {
        this.identityProof = identityProof;
    }
    public CKYC_CustomerRelativeName getFather_spouse()
    {
        return this.father_spouse;
    }
    public void setFather_spouse(CKYC_CustomerRelativeName father_spouse)
    {
        this.father_spouse = father_spouse;
    }
    public CKYC_CustomerRelativeName getFather()
    {
        return this.father;
    }
    public void setFather(CKYC_CustomerRelativeName father)
    {
        this.father = father;
    }
    public CKYC_CustomerRelativeName getMother()
    {
        return this.mother;
    }
    public void setMother(CKYC_CustomerRelativeName mother)
    {
        this.mother = mother;
    }
    public String getGender()
    {
        return this.gender;
    }
    public void setGender(String gender)
    {
        this.gender = gender;
    }
    public String getMartialStatus()
    {
        return this.martialStatus;
    }
    public void setMartialStatus(String martialStatus)
    {
        this.martialStatus = martialStatus;
    }
    public String getNationality()
    {
        return this.nationality;
    }
    public void setNationality(String nationality)
    {
        this.nationality = nationality;
    }
    public String getOccupation()
    {
        return this.occupation;
    }
    public void setOccupation(String occupation)
    {
        this.occupation = occupation;
    }
    public Date getDob()
    {
        return this.dob;
    }
    public void setDob(Date dob)
    {
        this.dob = dob;
    }
    public CKYC_Customer_OtherDetails getOtherDetails()
    {
        return this.otherDetails;
    }
    public void setOtherDetails(CKYC_Customer_OtherDetails otherDetails)
    {
        this.otherDetails = otherDetails;
    }
    public boolean equals(Object o)
    {
        if (o != null && o.getClass() == getClass())
        {
            CKYC_CustomerDetails_Rel object = (CKYC_CustomerDetails_Rel)o;
            return (this.maiden_name.equals(object.maiden_name) && this.father_spouse.equals(object.father_spouse) && this.father.equals(object.father) && this.mother.equals(object.mother) && this.father.equals(object.father) && this.gender.equals(object.gender) && this.martialStatus.equals(object.martialStatus) && this.nationality.equals(object.nationality) && this.occupation.equals(object.occupation) && this.dob.equals(object.dob) && this.otherDetails.equals(object.otherDetails) && this.identityProof.equals(object.identityProof) && this.proofOfAddress.equals(object.proofOfAddress));
        } 
        return false;
    }
    public String getPanNumber_form60()
    {
        return this.panNumber_form60;
    }
    public void setPanNumber_form60(String panNumber_form60)
    {
        this.panNumber_form60 = panNumber_form60;
    }
    public String getDin()
    {
        return this.din;
    }
    public void setDin(String din)
    {
        this.din = din;
    }
    public String getRelatedCustomerType()
    {
        return this.relatedCustomerType;
    }
    public void setRelatedCustomerType(String relatedCustomerType)
    {
        this.relatedCustomerType = relatedCustomerType;
    }
}