package com.kyc.model;

public class CKYC_CustomerResidentialAddress {
	private String addressType;
	private String line1;
	private String line2;
	private String line3;
	private String city_town_village;
	private String country;
	private String pinCode;
	private String residencyStauts;
	private String taxResidencyOutsideIndia;
	private String residencyJurisdiction;
	private String foreignTIN;
	private String countryOfBirth;
	private String placeOfBirth;
	private String addressProofType;
	private String addressProofNumber;
	

	public CKYC_CustomerResidentialAddress(String addressType, String line1, String line2, String line3,
			String city_town_village, String country, String pinCode, String residencyStauts,
			String taxResidencyOutsideIndia, String residencyJurisdiction, String foreignTIN, String countryOfBirth,
			String placeOfBirth, String addressProofType) {
		this.addressType = addressType;
		this.line1 = line1;
		this.line2 = line2;
		this.line3 = line3;
		this.city_town_village = city_town_village;
		this.country = country;
		this.pinCode = pinCode;
		this.residencyStauts = residencyStauts;
		this.taxResidencyOutsideIndia = taxResidencyOutsideIndia;
		this.residencyJurisdiction = residencyJurisdiction;
		this.foreignTIN = foreignTIN;
		this.countryOfBirth = countryOfBirth;
		this.placeOfBirth = placeOfBirth;
		this.addressProofType = addressProofType;
	}

	public CKYC_CustomerResidentialAddress(String city_town_village) {
		super();
		this.city_town_village = city_town_village;
	}

	public String getAddressProofType() {
		return this.addressProofType;
	}

	public void setAddressProofType(String addressProofType) {
		this.addressProofType = addressProofType;
	}

	public String getAddressType() {
		return this.addressType;
	}

	public void setAddressType(String addressType) {
		this.addressType = addressType;
	}

	public String getLine1() {
		return this.line1;
	}

	public void setLine1(String line1) {
		this.line1 = line1;
	}

	public String getLine2() {
		return this.line2;
	}

	public void setLine2(String line2) {
		this.line2 = line2;
	}

	public String getLine3() {
		return this.line3;
	}

	public void setLine3(String line3) {
		this.line3 = line3;
	}

	public String getCityTownVillage() {
		return this.city_town_village;
	}

	public void setCityTownVillage(String city_town_village) {
		this.city_town_village = city_town_village;
	}

	public String getCountry() {
		return this.country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getPinCode() {
		return this.pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}

	public String getResidencyStauts() {
		return this.residencyStauts;
	}

	public void setResidencyStauts(String residencyStauts) {
		this.residencyStauts = residencyStauts;
	}

	public String getTaxResidencyOutsideIndia() {
		return this.taxResidencyOutsideIndia;
	}

	public void setTaxResidencyOutsideIndia(String taxResidencyOutsideIndia) {
		this.taxResidencyOutsideIndia = taxResidencyOutsideIndia;
	}

	public String getResidencyJurisdiction() {
		return this.residencyJurisdiction;
	}

	public void setResidencyJurisdiction(String residencyJurisdiction) {
		this.residencyJurisdiction = residencyJurisdiction;
	}

	public String getForeignTIN() {
		return this.foreignTIN;
	}

	public void setForeignTIN(String foreignTIN) {
		this.foreignTIN = foreignTIN;
	}

	public String getCountryOfBirth() {
		return this.countryOfBirth;
	}

	public void setCountryOfBirth(String countryOfBirth) {
		this.countryOfBirth = countryOfBirth;
	}

	public String getPlaceOfBirth() {
		return this.placeOfBirth;
	}

	public void setPlaceOfBirth(String placeOfBirth) {
		this.placeOfBirth = placeOfBirth;
	}

	public String getAddressProofNumber() {
		return this.addressProofNumber;
	}

	public void setAddressProofNumber(String addressProofNumber) {
		this.addressProofNumber = addressProofNumber;
	}
}
