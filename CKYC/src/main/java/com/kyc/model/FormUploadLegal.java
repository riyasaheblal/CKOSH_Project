package com.kyc.model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.v3.oas.annotations.media.Schema;

public class FormUploadLegal {


	@Schema(example = "1459")
	private String lastupdateby;
    @JsonFormat(pattern = "MMM d, yyyy h:mm:ss a", timezone = "GMT")
	private Date lastupdatetime;
	@Schema(example = "2")
	private String status;
	@Schema(example = "1459")
	private String updateBy_maker;
	@Schema(example = "29033965478")
	private String customerId;
	@Schema(example = "3301")
	private Integer id;
	@Schema(example = "FORM60")
	private String pan_form60;
	@Schema(example = "07")
	private String identityProoftype;
	@Schema(example = "01012021")
	private String identityProofnumber;
	@Schema(example = "01")
	private String isIdentityProofSubmitted;
	@Schema(example = "Jan 1, 2021 12:00:00 AM")
    @JsonFormat(pattern = "MMM d, yyyy h:mm:ss a", timezone = "GMT")
	private String dateOfDeclaration;
	@Schema(example = "RANGA REDDY")
	private String placedofdeclaration;
	@Schema(example = "MEDCHAL")
	private String placeOfIncorporation;
	@Schema(example = "Jan 1, 2021 12:00:00 AM")
    @JsonFormat(pattern = "MMM d, yyyy h:mm:ss a", timezone = "GMT")
	private String dateOfCommencementObj;
	@Schema(example = "IN")
	private String countryOfIncorporation;
	@Schema(example = "Jan 1, 2021 12:00:00 AM")
    @JsonFormat(pattern = "MMM d, yyyy h:mm:ss a", timezone = "GMT")
	private String dateOfIncorporationObj;
	@Schema(example = "YELLAMPET")
	private String line1;
	@Schema(example = "YELLAMPET")
	private String line2;
	@Schema(example = "YELLAMPET")
	private String line3;
	@Schema(example = "IN")
	private String country;
	@Schema(example = "501401")
	private String pinCode;
	@Schema(example = "BOARD RESOLUTION")
	private String poa_other_value;
	@Schema(example = "99")
	private String addressProofType;
	@Schema(example = "Medchal Malkajgiri")
	private String city_town_village;
	@Schema(example = "01012021")
	private String proofAddressIdNumber;
	@Schema(example = "99")
	private String proofOfAddressSubmitted;
	@Schema(example = "01")
	private String isProofOfAddressSubmitted;
	@Schema(example = "")
	private String token;
	public String getLastupdateby() {
		return lastupdateby;
	}
	public void setLastupdateby(String lastupdateby) {
		this.lastupdateby = lastupdateby;
	}
	public Date getLastupdatetime() {
		return lastupdatetime;
	}
	public void setLastupdatetime(Date lastupdatetime) {
		this.lastupdatetime = lastupdatetime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getUpdateBy_maker() {
		return updateBy_maker;
	}
	public void setUpdateBy_maker(String updateBy_maker) {
		this.updateBy_maker = updateBy_maker;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getPan_form60() {
		return pan_form60;
	}
	public void setPan_form60(String pan_form60) {
		this.pan_form60 = pan_form60;
	}
	public String getIdentityProoftype() {
		return identityProoftype;
	}
	public void setIdentityProoftype(String identityProoftype) {
		this.identityProoftype = identityProoftype;
	}
	public String getIdentityProofnumber() {
		return identityProofnumber;
	}
	public void setIdentityProofnumber(String identityProofnumber) {
		this.identityProofnumber = identityProofnumber;
	}
	public String getIsIdentityProofSubmitted() {
		return isIdentityProofSubmitted;
	}
	public void setIsIdentityProofSubmitted(String isIdentityProofSubmitted) {
		this.isIdentityProofSubmitted = isIdentityProofSubmitted;
	}
	public String getDateOfDeclaration() {
		return dateOfDeclaration;
	}
	public void setDateOfDeclaration(String dateOfDeclaration) {
		this.dateOfDeclaration = dateOfDeclaration;
	}
	public String getPlacedofdeclaration() {
		return placedofdeclaration;
	}
	public void setPlacedofdeclaration(String placedofdeclaration) {
		this.placedofdeclaration = placedofdeclaration;
	}
	public String getPlaceOfIncorporation() {
		return placeOfIncorporation;
	}
	public void setPlaceOfIncorporation(String placeOfIncorporation) {
		this.placeOfIncorporation = placeOfIncorporation;
	}
	public String getDateOfCommencementObj() {
		return dateOfCommencementObj;
	}
	public void setDateOfCommencementObj(String dateOfCommencementObj) {
		this.dateOfCommencementObj = dateOfCommencementObj;
	}
	public String getCountryOfIncorporation() {
		return countryOfIncorporation;
	}
	public void setCountryOfIncorporation(String countryOfIncorporation) {
		this.countryOfIncorporation = countryOfIncorporation;
	}
	public String getDateOfIncorporationObj() {
		return dateOfIncorporationObj;
	}
	public void setDateOfIncorporationObj(String dateOfIncorporationObj) {
		this.dateOfIncorporationObj = dateOfIncorporationObj;
	}
	public String getLine1() {
		return line1;
	}
	public void setLine1(String line1) {
		this.line1 = line1;
	}
	public String getLine2() {
		return line2;
	}
	public void setLine2(String line2) {
		this.line2 = line2;
	}
	public String getLine3() {
		return line3;
	}
	public void setLine3(String line3) {
		this.line3 = line3;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getPinCode() {
		return pinCode;
	}
	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	public String getPoa_other_value() {
		return poa_other_value;
	}
	public void setPoa_other_value(String poa_other_value) {
		this.poa_other_value = poa_other_value;
	}
	public String getAddressProofType() {
		return addressProofType;
	}
	public void setAddressProofType(String addressProofType) {
		this.addressProofType = addressProofType;
	}
	public String getCity_town_village() {
		return city_town_village;
	}
	public void setCity_town_village(String city_town_village) {
		this.city_town_village = city_town_village;
	}
	public String getProofAddressIdNumber() {
		return proofAddressIdNumber;
	}
	public void setProofAddressIdNumber(String proofAddressIdNumber) {
		this.proofAddressIdNumber = proofAddressIdNumber;
	}
	public String getProofOfAddressSubmitted() {
		return proofOfAddressSubmitted;
	}
	public void setProofOfAddressSubmitted(String proofOfAddressSubmitted) {
		this.proofOfAddressSubmitted = proofOfAddressSubmitted;
	}
	public String getIsProofOfAddressSubmitted() {
		return isProofOfAddressSubmitted;
	}
	public void setIsProofOfAddressSubmitted(String isProofOfAddressSubmitted) {
		this.isProofOfAddressSubmitted = isProofOfAddressSubmitted;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
	
	
	
}
