package com.kyc.model;

import java.util.Date;
import java.util.List;

public class LegalPendingResponse {
	   // Customer Information Fields
    private String legalEntityName;
    private String legalEntityType;
    private String legalTypeOthersDesc;
    private String dateOfIncorporation;
    private String dateOfCommencementBusiness;
    private String placeOfIncorporationFormation;
    private String countryOfIncorporationFormation;
    private String tinGstRegistrationNumber;
    private String tinOrEquivalentIssuingCountry;
    private String panOrForm60;

    // Address Details Part 1
    private String addressLine1;
    private String addressLine2;
    private String addressLine3;
    private String city;
    private String pinCode;
    private String proofOfAddressSubmitted;
    private String country;
    private String addrProofType;
    private String proofofaddressothervalue;

    // Contact Information
    private String dateOfDeclaration;
    private String kycVerificationDate;
    private String kycVerifierDesignation;
    private String kycVerifierEmployeeCode;
    private String placeOfDeclaration;
    private String kycVerifierName;
    private String kycVerifierBranch;

    // Identity Proof Details
    private String identityProofType;
    private String identityProofNumber;
    

    
    
    
    
	
	public String getProofofaddressothervalue() {
		return proofofaddressothervalue;
	}
	public void setProofofaddressothervalue(String proofofaddressothervalue) {
		this.proofofaddressothervalue = proofofaddressothervalue;
	}
	public String getLegalEntityName() {
		return legalEntityName;
	}
	public void setLegalEntityName(String legalEntityName) {
		this.legalEntityName = legalEntityName;
	}
	public String getLegalEntityType() {
		return legalEntityType;
	}
	public void setLegalEntityType(String legalEntityType) {
		this.legalEntityType = legalEntityType;
	}

	public String getDateOfIncorporation() {
		return dateOfIncorporation;
	}
	public void setDateOfIncorporation(String dateOfIncorporation) {
		this.dateOfIncorporation = dateOfIncorporation;
	}
	public String getDateOfCommencementBusiness() {
		return dateOfCommencementBusiness;
	}
	public void setDateOfCommencementBusiness(String dateOfCommencementBusiness) {
		this.dateOfCommencementBusiness = dateOfCommencementBusiness;
	}
	public String getPlaceOfIncorporationFormation() {
		return placeOfIncorporationFormation;
	}
	public void setPlaceOfIncorporationFormation(String placeOfIncorporationFormation) {
		this.placeOfIncorporationFormation = placeOfIncorporationFormation;
	}
	public String getCountryOfIncorporationFormation() {
		return countryOfIncorporationFormation;
	}
	public void setCountryOfIncorporationFormation(String countryOfIncorporationFormation) {
		this.countryOfIncorporationFormation = countryOfIncorporationFormation;
	}
	public String getTinGstRegistrationNumber() {
		return tinGstRegistrationNumber;
	}
	public void setTinGstRegistrationNumber(String tinGstRegistrationNumber) {
		this.tinGstRegistrationNumber = tinGstRegistrationNumber;
	}
	public String getTinOrEquivalentIssuingCountry() {
		return tinOrEquivalentIssuingCountry;
	}
	public void setTinOrEquivalentIssuingCountry(String tinOrEquivalentIssuingCountry) {
		this.tinOrEquivalentIssuingCountry = tinOrEquivalentIssuingCountry;
	}
	public String getPanOrForm60() {
		return panOrForm60;
	}
	public void setPanOrForm60(String panOrForm60) {
		this.panOrForm60 = panOrForm60;
	}
	public String getAddressLine1() {
		return addressLine1;
	}
	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}
	public String getAddressLine2() {
		return addressLine2;
	}
	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}
	public String getAddressLine3() {
		return addressLine3;
	}
	public void setAddressLine3(String addressLine3) {
		this.addressLine3 = addressLine3;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPinCode() {
		return pinCode;
	}
	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	public String getProofOfAddressSubmitted() {
		return proofOfAddressSubmitted;
	}
	public void setProofOfAddressSubmitted(String proofOfAddressSubmitted) {
		this.proofOfAddressSubmitted = proofOfAddressSubmitted;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getAddrProofType() {
		return addrProofType;
	}
	public void setAddrProofType(String addrProofType) {
		this.addrProofType = addrProofType;
	}
	public String getDateOfDeclaration() {
		return dateOfDeclaration;
	}
	public void setDateOfDeclaration(String dateOfDeclaration) {
		this.dateOfDeclaration = dateOfDeclaration;
	}
	public String getKycVerificationDate() {
		return kycVerificationDate;
	}
	public void setKycVerificationDate(String kycVerificationDate) {
		this.kycVerificationDate = kycVerificationDate;
	}
	public String getKycVerifierDesignation() {
		return kycVerifierDesignation;
	}
	public void setKycVerifierDesignation(String kycVerifierDesignation) {
		this.kycVerifierDesignation = kycVerifierDesignation;
	}
	public String getKycVerifierEmployeeCode() {
		return kycVerifierEmployeeCode;
	}
	public void setKycVerifierEmployeeCode(String kycVerifierEmployeeCode) {
		this.kycVerifierEmployeeCode = kycVerifierEmployeeCode;
	}
	public String getPlaceOfDeclaration() {
		return placeOfDeclaration;
	}
	public void setPlaceOfDeclaration(String placeOfDeclaration) {
		this.placeOfDeclaration = placeOfDeclaration;
	}
	public String getKycVerifierName() {
		return kycVerifierName;
	}
	public void setKycVerifierName(String kycVerifierName) {
		this.kycVerifierName = kycVerifierName;
	}
	public String getKycVerifierBranch() {
		return kycVerifierBranch;
	}
	public void setKycVerifierBranch(String kycVerifierBranch) {
		this.kycVerifierBranch = kycVerifierBranch;
	}
	public String getIdentityProofType() {
		return identityProofType;
	}
	public void setIdentityProofType(String identityProofType) {
		this.identityProofType = identityProofType;
	}
	public String getIdentityProofNumber() {
		return identityProofNumber;
	}
	public void setIdentityProofNumber(String identityProofNumber) {
		this.identityProofNumber = identityProofNumber;
	}
	
	
	
	public String getLegalTypeOthersDesc() {
		return legalTypeOthersDesc;
	}
	public void setLegalTypeOthersDesc(String legalTypeOthersDesc) {
		this.legalTypeOthersDesc = legalTypeOthersDesc;
	}
	public LegalPendingResponse(String legalEntityName, String legalEntityType, String legalTypeOthersDesc, String dateOfIncorporation,
			String dateOfCommencementBusiness, String placeOfIncorporationFormation,
			String countryOfIncorporationFormation, String tinGstRegistrationNumber,
			String tinOrEquivalentIssuingCountry, String panOrForm60, String addressLine1, String addressLine2,
			String addressLine3, String city, String pinCode, String proofOfAddressSubmitted, String country,
			String addrProofType, String proofofaddressothervalue, String dateOfDeclaration, String kycVerificationDate,
			String kycVerifierDesignation, String kycVerifierEmployeeCode, String placeOfDeclaration,
			String kycVerifierName, String kycVerifierBranch, String identityProofType, String identityProofNumber) {
		super();
		this.legalEntityName = legalEntityName;
		this.legalEntityType = legalEntityType;
		this.legalTypeOthersDesc = legalTypeOthersDesc;
		this.dateOfIncorporation = dateOfIncorporation;
		this.dateOfCommencementBusiness = dateOfCommencementBusiness;
		this.placeOfIncorporationFormation = placeOfIncorporationFormation;
		this.countryOfIncorporationFormation = countryOfIncorporationFormation;
		this.tinGstRegistrationNumber = tinGstRegistrationNumber;
		this.tinOrEquivalentIssuingCountry = tinOrEquivalentIssuingCountry;
		this.panOrForm60 = panOrForm60;
		this.addressLine1 = addressLine1;
		this.addressLine2 = addressLine2;
		this.addressLine3 = addressLine3;
		this.city = city;
		this.pinCode = pinCode;
		this.proofOfAddressSubmitted = proofOfAddressSubmitted;
		this.country = country;
		this.addrProofType = addrProofType;
		this.proofofaddressothervalue = proofofaddressothervalue;
		this.dateOfDeclaration = dateOfDeclaration;
		this.kycVerificationDate = kycVerificationDate;
		this.kycVerifierDesignation = kycVerifierDesignation;
		this.kycVerifierEmployeeCode = kycVerifierEmployeeCode;
		this.placeOfDeclaration = placeOfDeclaration;
		this.kycVerifierName = kycVerifierName;
		this.kycVerifierBranch = kycVerifierBranch;
		this.identityProofType = identityProofType;
		this.identityProofNumber = identityProofNumber;
		
	}

    
}
