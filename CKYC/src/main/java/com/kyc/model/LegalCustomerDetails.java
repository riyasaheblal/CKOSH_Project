package com.kyc.model;


import com.fasterxml.jackson.annotation.JsonMerge;
import java.util.Date;
public class LegalCustomerDetails
{
    @JsonMerge
    private LegalEntityName legalentityname;
    private String dateOfIncorporationObj;
    private String dateOfCommencementObj;
    private String placeOfIncorporation;
    private String countryOfIncorporation;
    private String tinRegistrationNumber;
    private String tinCountry;
    private String pan_form60;
    @JsonMerge
    private IdentityProof identityProof;
    @JsonMerge
    private ProofOfAddress_Legal proofOfAddress;
    @JsonMerge
    private CKYC_Customer_OtherDetails otherDetails;
    private String dateOfDeclaration;
    private String placedofdeclaration;
    private String constTypeOther;
    public String getDateOfDeclaration()
    {
        return this.dateOfDeclaration;
    }
    public void setDateOfDeclaration(String dateOfDeclaration)
    {
        this.dateOfDeclaration = dateOfDeclaration;
    }
    public String getPlacedofdeclaration()
    {
        return this.placedofdeclaration;
    }
    public void setPlacedofdeclaration(String placedofdeclaration)
    {
        this.placedofdeclaration = placedofdeclaration;
    }
    public LegalCustomerDetails(LegalEntityName legalentityname, String dateOfIncorporationObj,
    		String dateOfCommencementObj, String placeOfIncorporation, String countryOfIncorporation, 
    		String tinRegistrationNumber, String tinCountry, String pan_form60, CKYC_Customer_OtherDetails otherDetails)
    {
        this.legalentityname = legalentityname;
        this.dateOfIncorporationObj = dateOfIncorporationObj;
        this.dateOfCommencementObj = dateOfCommencementObj;
        this.placeOfIncorporation = placeOfIncorporation;
        this.countryOfIncorporation = countryOfIncorporation;
        this.tinRegistrationNumber = tinRegistrationNumber;
        this.tinCountry = tinCountry;
        this.pan_form60 = pan_form60;
        this.otherDetails = otherDetails;
    }
    public LegalEntityName getLegalentityname()
    {
        return this.legalentityname;
    }
    public void setLegalentityname(LegalEntityName legalentityname)
    {
        this.legalentityname = legalentityname;
    }
    public String getDateOfIncorporationObj()
    {
        return this.dateOfIncorporationObj;
    }
    public void setDateOfIncorporationObj(String dateOfIncorporationObj)
    {
        this.dateOfIncorporationObj = dateOfIncorporationObj;
    }
    public String getDateOfCommencementObj()
    {
        return this.dateOfCommencementObj;
    }
    public void setDateOfCommencementObj(String dateOfCommencementObj)
    {
        this.dateOfCommencementObj = dateOfCommencementObj;
    }
    public String getPlaceOfIncorporation()
    {
        return this.placeOfIncorporation;
    }
    public void setPlaceOfIncorporation(String placeOfIncorporation)
    {
        this.placeOfIncorporation = placeOfIncorporation;
    }
    public String getCountryOfIncorporation()
    {
        return this.countryOfIncorporation;
    }
    public void setCountryOfIncorporation(String countryOfIncorporation)
    {
        this.countryOfIncorporation = countryOfIncorporation;
    }
   
    public String getTinRegistrationNumber() {
		return tinRegistrationNumber;
	}
	public void setTinRegistrationNumber(String tinRegistrationNumber) {
		this.tinRegistrationNumber = tinRegistrationNumber;
	}
	public String getTinCountry() {
		return tinCountry;
	}
	public void setTinCountry(String tinCountry) {
		this.tinCountry = tinCountry;
	}
	public void setProofOfAddress(ProofOfAddress_Legal proofOfAddress) {
		this.proofOfAddress = proofOfAddress;
	}
	public String getPan_form60()
    {
        return this.pan_form60;
    }
    public void setPan_form60(String pan_form60)
    {
        this.pan_form60 = pan_form60;
    }
    public CKYC_Customer_OtherDetails getOtherDetails()
    {
        return this.otherDetails;
    }
    public void setOtherDetails(CKYC_Customer_OtherDetails otherDetails)
    {
        this.otherDetails = otherDetails;
    }
    public IdentityProof getIdentityProof()
    {
        return this.identityProof;
    }
    public void setIdentityProof(IdentityProof identityProof)
    {
        this.identityProof = identityProof;
    }
    public ProofOfAddress_Legal getProofOfAddress()
    {
        return this.proofOfAddress;
    }
    public void setProofOfAddress_Legal(ProofOfAddress_Legal proofOfAddress)
    {
        this.proofOfAddress = proofOfAddress;
    }
    public String getConstTypeOther()
    {
        return this.constTypeOther;
    }
    public void setConstTypeOther(String constTypeOther)
    {
        this.constTypeOther = constTypeOther;
    }
	

	public LegalCustomerDetails(String dateOfIncorporationObj, String dateOfCommencementObj, String placeOfIncorporation,
			String countryOfIncorporation, String pan_form60, IdentityProof identityProof, String dateOfDeclaration,
			String placedofdeclaration) {
		super();
		this.dateOfIncorporationObj = dateOfIncorporationObj;
		this.dateOfCommencementObj = dateOfCommencementObj;
		this.placeOfIncorporation = placeOfIncorporation;
		this.countryOfIncorporation = countryOfIncorporation;
		this.pan_form60 = pan_form60;
		this.identityProof = identityProof;
		this.dateOfDeclaration = dateOfDeclaration;
		this.placedofdeclaration = placedofdeclaration;
	}
    
    
}
