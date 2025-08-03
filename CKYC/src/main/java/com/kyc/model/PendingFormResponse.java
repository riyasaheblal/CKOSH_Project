package com.kyc.model;

public class PendingFormResponse {
	private String customerType;
	private String title;
	private String firstName;
	private String middleName;
	private String lastName;
	private String maidenNameTitle;
	private String maidenFirstName;
	private String maidenMiddleName;
	private String maidenLastName;
	private String fatherSpouseNameFlag;
	private String fatherSpouseTitle;
	private String fatherSpouseFirstName;
	private String fatherSpouseMiddleName;
	private String fatherSpouseLastName;

	private String motherTitle;
	private String motherFirstName;
	private String motherMiddleName;
	private String motherLastName;
	private String gender;
	private String panForm60;
	private String birthDate;

	private String addressLine1;
	private String addressLine2;
	private String addressLine3;
	private String cityName;
	private String country;

	private String pinCode;
	private String addrProofType;
	private String addressProofNumber;
	private String correspondenceAddressSameasPermanent;
	private String corrAddressLine1;
	private String corrAddressLine2;
	private String corrAddressLine3;
	private String corrCityName;
	private String corrCountry;
	private String corrPinCode;
	private String corrAddrProofType;
	private String corrAddProofNumber;

	private String homePhone;
	private String officePhone;
	private String MobileIsdCode;
	private String mobileNumber;
	private String faxNumber;
	private String email;
	private String remarks;
	private String dateOfDeclaration;
	private String placeOfDeclaration;
	private String kycVerificationDate;
	private String kycVerifierName;
	private String kycVerifierDesignation;
	private String kycVerifierBranch;
	private String kycVerifierEmployeeCode;

	private String identityProofType;
	private String identityProofNumber;
	private String identityProofExpiryDate;
	private String identityProofSubmitted;
	private String identityProofTypeFlag;
	private int age;

	private String relatedPersonRelation;
	private String relatedPersonKYCNo;
	private String relatedPersonTitle;
	private String relatedPersonFirstName;
	private String relatedPersonMiddleName;
	private String relatedPersonLastName;
	private String relatedPersonMaidenNameTitle;
	private String relatedPersonMaidenFirstName;
	private String relatedPersonMaidenMiddleName;
	private String relatedPersonMaidenLastName;
	private String relatedPersonFatherSpouseNameFlag;
	private String relatedPersonFatherSpouseTitle;
	private String relatedPersonFatherSpouseFirstName;
	private String relatedPersonFatherSpouseMiddleName;
	private String relatedPersonFatherSpouseLastName;
	private String relatedPersonMotherTitle;
	private String relatedPersonMotherFirstName;
	private String relatedPersonMotherMiddleName;
	private String relatedPersonMotherLastName;
	private String relatedPersonGender;
	private String relatedPersonBirthDate;
	private String relatedPersonAddressLine1;
	private String relatedPersonAddressLine2;
	private String relatedPersonAddressLine3;
	private String relatedPersonCityName;
	private String relatedPersonCountry;
	private String relatedPersonPinCode;
	private String relatedPersonAddrProofType;
	private String relatedPersonNationality;
	private String relatedPersonIdentityandAddressProofType;
	private String relatedPersonIdentityProofNumber;
	private String relatedPersonDateofDeclaration;
	private String relatedPersonPlaceofDeclaration;
	private String relatedPersonKYCVerificationDate;
	private String relatedPersonKYCVerifierName;
	private String relatedPersonKYCVerifierDesignation;
	private String relatedPersonKYCVerifierBranch;
	private String relatedPersonKYCVerifierEmployeeCode;
	private String relatedPersonOrganizationName;
	private String relatedPersonOrganizationCode;
	private String relatedPersonIdentityAndAddressSameFlag;
	private String relatedPersonCurrentAddressLine1; // NOT USING BUT GETTING
	private String relatedPersonCurrentAddressLine2; // NOT USING BUT GETTING
	private String relatedPersonCurrentAddressLine3; // NOT USING BUT GETTING
	private String relatedPersonCurrentAddressCityTownName;
	private String relatedPersonCurrentPinCode; // NOT USING BUT GETTING
	private String relatedPersonProofForcurrentAddress; // NOT USING NOT GETTING OR UPDATING
	private String relatedPersonCurrentAddrProofNum; // NOT USING NOT GETTING OR UPDATING
	private String relatedPersonDirectorIdNum; // NOT USING NOT GETTING OR UPDATING
	private String relatedPersonCurrentRemarks; // NOT USING NOT GETTING OR UPDATING
	private String relatedPersonTypeDescription; // NOT USING NOT GETTING OR UPDATING
	private String relatedPersonHomePhone; // NOT USING NOT GETTING OR UPDATING NOT EVEN PRESENT IN DB
	private String relatedPersonOfficePhone; // NOT USING NOT GETTING OR UPDATING NOT EVEN PRESENT IN DB
	private String relatedPersonMobileCode; // NOT USING NOT GETTING OR UPDATING NOT EVEN PRESENT IN DB
	private String relatedPersonMobileNumber; // NOT USING NOT GETTING OR UPDATING NOT EVEN PRESENT IN DB
	private String relatedPersonEmail; // NOT USING NOT GETTING OR UPDATING NOT EVEN PRESENT IN DB
	private String relatedPersonRemarks; // NOT USING NOT GETTING OR UPDATING NOT EVEN PRESENT IN DB
	private String residentalStatus;
	private String relatedPersonResidentalStatus;

	public String getRelatedPersonResidentalStatus() {
		return relatedPersonResidentalStatus;
	}

	public void setRelatedPersonResidentalStatus(String relatedPersonResidentalStatus) {
		this.relatedPersonResidentalStatus = relatedPersonResidentalStatus;
	}

	public String getResidentalStatus() {
		return residentalStatus;
	}

	public void setResidentalStatus(String residentalStatus) {
		this.residentalStatus = residentalStatus;
	}

	public String getMobileIsdCode() {
		return MobileIsdCode;
	}

	public void setMobileIsdCode(String mobileIsdCode) {
		MobileIsdCode = mobileIsdCode;
	}

	public String getRelatedPersonRelation() {
		return relatedPersonRelation;
	}

	public void setRelatedPersonRelation(String relatedPersonRelation) {
		this.relatedPersonRelation = relatedPersonRelation;
	}

	public String getRelatedPersonKYCNo() {
		return relatedPersonKYCNo;
	}

	public void setRelatedPersonKYCNo(String relatedPersonKYCNo) {
		this.relatedPersonKYCNo = relatedPersonKYCNo;
	}

	public String getRelatedPersonTitle() {
		return relatedPersonTitle;
	}

	public void setRelatedPersonTitle(String relatedPersonTitle) {
		this.relatedPersonTitle = relatedPersonTitle;
	}

	public String getRelatedPersonFirstName() {
		return relatedPersonFirstName;
	}

	public void setRelatedPersonFirstName(String relatedPersonFirstName) {
		this.relatedPersonFirstName = relatedPersonFirstName;
	}

	public String getRelatedPersonMiddleName() {
		return relatedPersonMiddleName;
	}

	public void setRelatedPersonMiddleName(String relatedPersonMiddleName) {
		this.relatedPersonMiddleName = relatedPersonMiddleName;
	}

	public String getRelatedPersonLastName() {
		return relatedPersonLastName;
	}

	public void setRelatedPersonLastName(String relatedPersonLastName) {
		this.relatedPersonLastName = relatedPersonLastName;
	}

	public String getRelatedPersonMaidenNameTitle() {
		return relatedPersonMaidenNameTitle;
	}

	public void setRelatedPersonMaidenNameTitle(String relatedPersonMaidenNameTitle) {
		this.relatedPersonMaidenNameTitle = relatedPersonMaidenNameTitle;
	}

	public String getRelatedPersonMaidenFirstName() {
		return relatedPersonMaidenFirstName;
	}

	public void setRelatedPersonMaidenFirstName(String relatedPersonMaidenFirstName) {
		this.relatedPersonMaidenFirstName = relatedPersonMaidenFirstName;
	}

	public String getRelatedPersonMaidenMiddleName() {
		return relatedPersonMaidenMiddleName;
	}

	public void setRelatedPersonMaidenMiddleName(String relatedPersonMaidenMiddleName) {
		this.relatedPersonMaidenMiddleName = relatedPersonMaidenMiddleName;
	}

	public String getRelatedPersonMaidenLastName() {
		return relatedPersonMaidenLastName;
	}

	public void setRelatedPersonMaidenLastName(String relatedPersonMaidenLastName) {
		this.relatedPersonMaidenLastName = relatedPersonMaidenLastName;
	}

	public String getRelatedPersonFatherSpouseNameFlag() {
		return relatedPersonFatherSpouseNameFlag;
	}

	public void setRelatedPersonFatherSpouseNameFlag(String relatedPersonFatherSpouseNameFlag) {
		this.relatedPersonFatherSpouseNameFlag = relatedPersonFatherSpouseNameFlag;
	}

	public String getRelatedPersonFatherSpouseTitle() {
		return relatedPersonFatherSpouseTitle;
	}

	public void setRelatedPersonFatherSpouseTitle(String relatedPersonFatherSpouseTitle) {
		this.relatedPersonFatherSpouseTitle = relatedPersonFatherSpouseTitle;
	}

	public String getRelatedPersonFatherSpouseFirstName() {
		return relatedPersonFatherSpouseFirstName;
	}

	public void setRelatedPersonFatherSpouseFirstName(String relatedPersonFatherSpouseFirstName) {
		this.relatedPersonFatherSpouseFirstName = relatedPersonFatherSpouseFirstName;
	}

	public String getRelatedPersonFatherSpouseMiddleName() {
		return relatedPersonFatherSpouseMiddleName;
	}

	public void setRelatedPersonFatherSpouseMiddleName(String relatedPersonFatherSpouseMiddleName) {
		this.relatedPersonFatherSpouseMiddleName = relatedPersonFatherSpouseMiddleName;
	}

	public String getRelatedPersonFatherSpouseLastName() {
		return relatedPersonFatherSpouseLastName;
	}

	public void setRelatedPersonFatherSpouseLastName(String relatedPersonFatherSpouseLastName) {
		this.relatedPersonFatherSpouseLastName = relatedPersonFatherSpouseLastName;
	}

	public String getRelatedPersonMotherTitle() {
		return relatedPersonMotherTitle;
	}

	public void setRelatedPersonMotherTitle(String relatedPersonMotherTitle) {
		this.relatedPersonMotherTitle = relatedPersonMotherTitle;
	}

	public String getRelatedPersonMotherFirstName() {
		return relatedPersonMotherFirstName;
	}

	public void setRelatedPersonMotherFirstName(String relatedPersonMotherFirstName) {
		this.relatedPersonMotherFirstName = relatedPersonMotherFirstName;
	}

	public String getRelatedPersonMotherMiddleName() {
		return relatedPersonMotherMiddleName;
	}

	public void setRelatedPersonMotherMiddleName(String relatedPersonMotherMiddleName) {
		this.relatedPersonMotherMiddleName = relatedPersonMotherMiddleName;
	}

	public String getRelatedPersonMotherLastName() {
		return relatedPersonMotherLastName;
	}

	public void setRelatedPersonMotherLastName(String relatedPersonMotherLastName) {
		this.relatedPersonMotherLastName = relatedPersonMotherLastName;
	}

	public String getRelatedPersonGender() {
		return relatedPersonGender;
	}

	public void setRelatedPersonGender(String relatedPersonGender) {
		this.relatedPersonGender = relatedPersonGender;
	}

	public String getRelatedPersonBirthDate() {
		return relatedPersonBirthDate;
	}

	public void setRelatedPersonBirthDate(String relatedPersonBirthDate) {
		this.relatedPersonBirthDate = relatedPersonBirthDate;
	}

	public String getRelatedPersonAddressLine1() {
		return relatedPersonAddressLine1;
	}

	public void setRelatedPersonAddressLine1(String relatedPersonAddressLine1) {
		this.relatedPersonAddressLine1 = relatedPersonAddressLine1;
	}

	public String getRelatedPersonAddressLine2() {
		return relatedPersonAddressLine2;
	}

	public void setRelatedPersonAddressLine2(String relatedPersonAddressLine2) {
		this.relatedPersonAddressLine2 = relatedPersonAddressLine2;
	}

	public String getRelatedPersonAddressLine3() {
		return relatedPersonAddressLine3;
	}

	public void setRelatedPersonAddressLine3(String relatedPersonAddressLine3) {
		this.relatedPersonAddressLine3 = relatedPersonAddressLine3;
	}

	public String getRelatedPersonCityName() {
		return relatedPersonCityName;
	}

	public void setRelatedPersonCityName(String relatedPersonCityName) {
		this.relatedPersonCityName = relatedPersonCityName;
	}

	public String getRelatedPersonCountry() {
		return relatedPersonCountry;
	}

	public void setRelatedPersonCountry(String relatedPersonCountry) {
		this.relatedPersonCountry = relatedPersonCountry;
	}

	public String getRelatedPersonPinCode() {
		return relatedPersonPinCode;
	}

	public void setRelatedPersonPinCode(String relatedPersonPinCode) {
		this.relatedPersonPinCode = relatedPersonPinCode;
	}

	public String getRelatedPersonAddrProofType() {
		return relatedPersonAddrProofType;
	}

	public void setRelatedPersonAddrProofType(String relatedPersonAddrProofType) {
		this.relatedPersonAddrProofType = relatedPersonAddrProofType;
	}

	public String getRelatedPersonNationality() {
		return relatedPersonNationality;
	}

	public void setRelatedPersonNationality(String relatedPersonNationality) {
		this.relatedPersonNationality = relatedPersonNationality;
	}

	public String getRelatedPersonIdentityandAddressProofType() {
		return relatedPersonIdentityandAddressProofType;
	}

	public void setRelatedPersonIdentityandAddressProofType(String relatedPersonIdentityandAddressProofType) {
		this.relatedPersonIdentityandAddressProofType = relatedPersonIdentityandAddressProofType;
	}

	public String getRelatedPersonIdentityProofNumber() {
		return relatedPersonIdentityProofNumber;
	}

	public void setRelatedPersonIdentityProofNumber(String relatedPersonIdentityProofNumber) {
		this.relatedPersonIdentityProofNumber = relatedPersonIdentityProofNumber;
	}

	public String getRelatedPersonDateofDeclaration() {
		return relatedPersonDateofDeclaration;
	}

	public void setRelatedPersonDateofDeclaration(String relatedPersonDateofDeclaration) {
		this.relatedPersonDateofDeclaration = relatedPersonDateofDeclaration;
	}

	public String getRelatedPersonPlaceofDeclaration() {
		return relatedPersonPlaceofDeclaration;
	}

	public void setRelatedPersonPlaceofDeclaration(String relatedPersonPlaceofDeclaration) {
		this.relatedPersonPlaceofDeclaration = relatedPersonPlaceofDeclaration;
	}

	public String getRelatedPersonKYCVerificationDate() {
		return relatedPersonKYCVerificationDate;
	}

	public void setRelatedPersonKYCVerificationDate(String relatedPersonKYCVerificationDate) {
		this.relatedPersonKYCVerificationDate = relatedPersonKYCVerificationDate;
	}

	public String getRelatedPersonKYCVerifierName() {
		return relatedPersonKYCVerifierName;
	}

	public void setRelatedPersonKYCVerifierName(String relatedPersonKYCVerifierName) {
		this.relatedPersonKYCVerifierName = relatedPersonKYCVerifierName;
	}

	public String getRelatedPersonKYCVerifierDesignation() {
		return relatedPersonKYCVerifierDesignation;
	}

	public void setRelatedPersonKYCVerifierDesignation(String relatedPersonKYCVerifierDesignation) {
		this.relatedPersonKYCVerifierDesignation = relatedPersonKYCVerifierDesignation;
	}

	public String getRelatedPersonKYCVerifierBranch() {
		return relatedPersonKYCVerifierBranch;
	}

	public void setRelatedPersonKYCVerifierBranch(String relatedPersonKYCVerifierBranch) {
		this.relatedPersonKYCVerifierBranch = relatedPersonKYCVerifierBranch;
	}

	public String getRelatedPersonKYCVerifierEmployeeCode() {
		return relatedPersonKYCVerifierEmployeeCode;
	}

	public void setRelatedPersonKYCVerifierEmployeeCode(String relatedPersonKYCVerifierEmployeeCode) {
		this.relatedPersonKYCVerifierEmployeeCode = relatedPersonKYCVerifierEmployeeCode;
	}

	public String getRelatedPersonOrganizationName() {
		return relatedPersonOrganizationName;
	}

	public void setRelatedPersonOrganizationName(String relatedPersonOrganizationName) {
		this.relatedPersonOrganizationName = relatedPersonOrganizationName;
	}

	public String getRelatedPersonOrganizationCode() {
		return relatedPersonOrganizationCode;
	}

	public void setRelatedPersonOrganizationCode(String relatedPersonOrganizationCode) {
		this.relatedPersonOrganizationCode = relatedPersonOrganizationCode;
	}

	public String getRelatedPersonIdentityAndAddressSameFlag() {
		return relatedPersonIdentityAndAddressSameFlag;
	}

	public void setRelatedPersonIdentityAndAddressSameFlag(String relatedPersonIdentityAndAddressSameFlag) {
		this.relatedPersonIdentityAndAddressSameFlag = relatedPersonIdentityAndAddressSameFlag;
	}

	public String getRelatedPersonCurrentAddressLine1() {
		return relatedPersonCurrentAddressLine1;
	}

	public void setRelatedPersonCurrentAddressLine1(String relatedPersonCurrentAddressLine1) {
		this.relatedPersonCurrentAddressLine1 = relatedPersonCurrentAddressLine1;
	}

	public String getRelatedPersonCurrentAddressLine2() {
		return relatedPersonCurrentAddressLine2;
	}

	public void setRelatedPersonCurrentAddressLine2(String relatedPersonCurrentAddressLine2) {
		this.relatedPersonCurrentAddressLine2 = relatedPersonCurrentAddressLine2;
	}

	public String getRelatedPersonCurrentAddressLine3() {
		return relatedPersonCurrentAddressLine3;
	}

	public void setRelatedPersonCurrentAddressLine3(String relatedPersonCurrentAddressLine3) {
		this.relatedPersonCurrentAddressLine3 = relatedPersonCurrentAddressLine3;
	}

	public String getRelatedPersonCurrentAddressCityTownName() {
		return relatedPersonCurrentAddressCityTownName;
	}

	public void setRelatedPersonCurrentAddressCityTownName(String relatedPersonCurrentAddressCityTownName) {
		this.relatedPersonCurrentAddressCityTownName = relatedPersonCurrentAddressCityTownName;
	}

	public String getRelatedPersonCurrentPinCode() {
		return relatedPersonCurrentPinCode;
	}

	public void setRelatedPersonCurrentPinCode(String relatedPersonCurrentPinCode) {
		this.relatedPersonCurrentPinCode = relatedPersonCurrentPinCode;
	}

	public String getRelatedPersonProofForcurrentAddress() {
		return relatedPersonProofForcurrentAddress;
	}

	public void setRelatedPersonProofForcurrentAddress(String relatedPersonProofForcurrentAddress) {
		this.relatedPersonProofForcurrentAddress = relatedPersonProofForcurrentAddress;
	}

	public String getRelatedPersonCurrentAddrProofNum() {
		return relatedPersonCurrentAddrProofNum;
	}

	public void setRelatedPersonCurrentAddrProofNum(String relatedPersonCurrentAddrProofNum) {
		this.relatedPersonCurrentAddrProofNum = relatedPersonCurrentAddrProofNum;
	}

	public String getRelatedPersonDirectorIdNum() {
		return relatedPersonDirectorIdNum;
	}

	public void setRelatedPersonDirectorIdNum(String relatedPersonDirectorIdNum) {
		this.relatedPersonDirectorIdNum = relatedPersonDirectorIdNum;
	}

	public String getRelatedPersonCurrentRemarks() {
		return relatedPersonCurrentRemarks;
	}

	public void setRelatedPersonCurrentRemarks(String relatedPersonCurrentRemarks) {
		this.relatedPersonCurrentRemarks = relatedPersonCurrentRemarks;
	}

	public String getRelatedPersonTypeDescription() {
		return relatedPersonTypeDescription;
	}

	public void setRelatedPersonTypeDescription(String relatedPersonTypeDescription) {
		this.relatedPersonTypeDescription = relatedPersonTypeDescription;
	}

	public String getRelatedPersonHomePhone() {
		return relatedPersonHomePhone;
	}

	public void setRelatedPersonHomePhone(String relatedPersonHomePhone) {
		this.relatedPersonHomePhone = relatedPersonHomePhone;
	}

	public String getRelatedPersonOfficePhone() {
		return relatedPersonOfficePhone;
	}

	public void setRelatedPersonOfficePhone(String relatedPersonOfficePhone) {
		this.relatedPersonOfficePhone = relatedPersonOfficePhone;
	}

	public String getRelatedPersonMobileCode() {
		return relatedPersonMobileCode;
	}

	public void setRelatedPersonMobileCode(String relatedPersonMobileCode) {
		this.relatedPersonMobileCode = relatedPersonMobileCode;
	}

	public String getRelatedPersonMobileNumber() {
		return relatedPersonMobileNumber;
	}

	public void setRelatedPersonMobileNumber(String relatedPersonMobileNumber) {
		this.relatedPersonMobileNumber = relatedPersonMobileNumber;
	}

	public String getRelatedPersonEmail() {
		return relatedPersonEmail;
	}

	public void setRelatedPersonEmail(String relatedPersonEmail) {
		this.relatedPersonEmail = relatedPersonEmail;
	}

	public String getRelatedPersonRemarks() {
		return relatedPersonRemarks;
	}

	public void setRelatedPersonRemarks(String relatedPersonRemarks) {
		this.relatedPersonRemarks = relatedPersonRemarks;
	}

	public String getCorrAddProofNumber() {
		return corrAddProofNumber;
	}

	public void setCorrAddProofNumber(String corrAddProofNumber) {
		this.corrAddProofNumber = corrAddProofNumber;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getAddressProofNumber() {
		return addressProofNumber;
	}

	public void setAddressProofNumber(String addressProofNumber) {
		this.addressProofNumber = addressProofNumber;
	}

	public String getIdentityProofTypeFlag() {
		return identityProofTypeFlag;
	}

	public void setIdentityProofTypeFlag(String identityProofTypeFlag) {
		identityProofTypeFlag = identityProofTypeFlag;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getMaidenNameTitle() {
		return maidenNameTitle;
	}

	public void setMaidenNameTitle(String maidenNameTitle) {
		this.maidenNameTitle = maidenNameTitle;
	}

	public String getMaidenFirstName() {
		return maidenFirstName;
	}

	public void setMaidenFirstName(String maidenFirstName) {
		this.maidenFirstName = maidenFirstName;
	}

	public String getMaidenMiddleName() {
		return maidenMiddleName;
	}

	public void setMaidenMiddleName(String maidenMiddleName) {
		this.maidenMiddleName = maidenMiddleName;
	}

	public String getMaidenLastName() {
		return maidenLastName;
	}

	public void setMaidenLastName(String maidenLastName) {
		this.maidenLastName = maidenLastName;
	}

	public String getFatherSpouseNameFlag() {
		return fatherSpouseNameFlag;
	}

	public void setFatherSpouseNameFlag(String fatherSpouseNameFlag) {
		this.fatherSpouseNameFlag = fatherSpouseNameFlag;
	}

	public String getFatherSpouseTitle() {
		return fatherSpouseTitle;
	}

	public void setFatherSpouseTitle(String fatherSpouseTitle) {
		this.fatherSpouseTitle = fatherSpouseTitle;
	}

	public String getFatherSpouseFirstName() {
		return fatherSpouseFirstName;
	}

	public void setFatherSpouseFirstName(String fatherSpouseFirstName) {
		this.fatherSpouseFirstName = fatherSpouseFirstName;
	}

	public String getFatherSpouseMiddleName() {
		return fatherSpouseMiddleName;
	}

	public void setFatherSpouseMiddleName(String fatherSpouseMiddleName) {
		this.fatherSpouseMiddleName = fatherSpouseMiddleName;
	}

	public String getFatherSpouseLastName() {
		return fatherSpouseLastName;
	}

	public void setFatherSpouseLastName(String fatherSpouseLastName) {
		this.fatherSpouseLastName = fatherSpouseLastName;
	}

	public String getMotherTitle() {
		return motherTitle;
	}

	public void setMotherTitle(String motherTitle) {
		this.motherTitle = motherTitle;
	}

	public String getMotherFirstName() {
		return motherFirstName;
	}

	public void setMotherFirstName(String motherFirstName) {
		this.motherFirstName = motherFirstName;
	}

	public String getMotherMiddleName() {
		return motherMiddleName;
	}

	public void setMotherMiddleName(String motherMiddleName) {
		this.motherMiddleName = motherMiddleName;
	}

	public String getMotherLastName() {
		return motherLastName;
	}

	public void setMotherLastName(String motherLastName) {
		this.motherLastName = motherLastName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPanForm60() {
		return panForm60;
	}

	public void setPanForm60(String panForm60) {
		this.panForm60 = panForm60;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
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

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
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

	public String getAddrProofType() {
		return addrProofType;
	}

	public void setAddrProofType(String addrProofType) {
		this.addrProofType = addrProofType;
	}

	public String getCorrespondenceAddressSameasPermanent() {
		return correspondenceAddressSameasPermanent;
	}

	public void setCorrespondenceAddressSameasPermanent(String correspondenceAddressSameasPermanent) {
		this.correspondenceAddressSameasPermanent = correspondenceAddressSameasPermanent;
	}

	public String getCorrAddressLine1() {
		return corrAddressLine1;
	}

	public void setCorrAddressLine1(String corrAddressLine1) {
		this.corrAddressLine1 = corrAddressLine1;
	}

	public String getCorrAddressLine2() {
		return corrAddressLine2;
	}

	public void setCorrAddressLine2(String corrAddressLine2) {
		this.corrAddressLine2 = corrAddressLine2;
	}

	public String getCorrAddressLine3() {
		return corrAddressLine3;
	}

	public void setCorrAddressLine3(String corrAddressLine3) {
		this.corrAddressLine3 = corrAddressLine3;
	}

	public String getCorrCityName() {
		return corrCityName;
	}

	public void setCorrCityName(String corrCityName) {
		this.corrCityName = corrCityName;
	}

	public String getCorrCountry() {
		return corrCountry;
	}

	public void setCorrCountry(String corrCountry) {
		this.corrCountry = corrCountry;
	}

	public String getCorrPinCode() {
		return corrPinCode;
	}

	public void setCorrPinCode(String corrPinCode) {
		this.corrPinCode = corrPinCode;
	}

	public String getCorrAddrProofType() {
		return corrAddrProofType;
	}

	public void setCorrAddrProofType(String corrAddrProofType) {
		this.corrAddrProofType = corrAddrProofType;
	}

	public String getHomePhone() {
		return homePhone;
	}

	public void setHomePhone(String homePhone) {
		this.homePhone = homePhone;
	}

	public String getOfficePhone() {
		return officePhone;
	}

	public void setOfficePhone(String officePhone) {
		this.officePhone = officePhone;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getFaxNumber() {
		return faxNumber;
	}

	public void setFaxNumber(String faxNumber) {
		this.faxNumber = faxNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getDateOfDeclaration() {
		return dateOfDeclaration;
	}

	public void setDateOfDeclaration(String dateOfDeclaration) {
		this.dateOfDeclaration = dateOfDeclaration;
	}

	public String getPlaceOfDeclaration() {
		return placeOfDeclaration;
	}

	public void setPlaceOfDeclaration(String placeOfDeclaration) {
		this.placeOfDeclaration = placeOfDeclaration;
	}

	public String getKycVerificationDate() {
		return kycVerificationDate;
	}

	public void setKycVerificationDate(String kycVerificationDate) {
		this.kycVerificationDate = kycVerificationDate;
	}

	public String getKycVerifierName() {
		return kycVerifierName;
	}

	public void setKycVerifierName(String kycVerifierName) {
		this.kycVerifierName = kycVerifierName;
	}

	public String getKycVerifierDesignation() {
		return kycVerifierDesignation;
	}

	public void setKycVerifierDesignation(String kycVerifierDesignation) {
		this.kycVerifierDesignation = kycVerifierDesignation;
	}

	public String getKycVerifierBranch() {
		return kycVerifierBranch;
	}

	public void setKycVerifierBranch(String kycVerifierBranch) {
		this.kycVerifierBranch = kycVerifierBranch;
	}

	public String getKycVerifierEmployeeCode() {
		return kycVerifierEmployeeCode;
	}

	public void setKycVerifierEmployeeCode(String kycVerifierEmployeeCode) {
		this.kycVerifierEmployeeCode = kycVerifierEmployeeCode;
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

	public String getIdentityProofExpiryDate() {
		return identityProofExpiryDate;
	}

	public void setIdentityProofExpiryDate(String identityProofExpiryDate) {
		this.identityProofExpiryDate = identityProofExpiryDate;
	}

	public String getIdentityProofSubmitted() {
		return identityProofSubmitted;
	}

	public void setIdentityProofSubmitted(String identityProofSubmitted) {
		this.identityProofSubmitted = identityProofSubmitted;
	}

	public PendingFormResponse(String customerType, String title, String firstName, String middleName, String lastName,
			String maidenNameTitle, String maidenFirstName, String maidenMiddleName, String maidenLastName,
			String fatherSpouseNameFlag, String fatherSpouseTitle, String fatherSpouseFirstName,
			String fatherSpouseMiddleName, String fatherSpouseLastName, String motherTitle, String motherFirstName,
			String motherMiddleName, String motherLastName, String gender, String panForm60, String birthDate,
			String addressLine1, String addressLine2, String addressLine3, String cityName, String country,
			String pinCode, String addrProofType, String addressProofNumber,
			String correspondenceAddressSameasPermanent, String corrAddressLine1, String corrAddressLine2,
			String corrAddressLine3, String corrCityName, String corrCountry, String corrPinCode,
			String corrAddrProofType, String corrAddreProofNumber, String homePhone, String officePhone,
			String MobileIsdCode, String mobileNumber, String faxNumber, String email, String remarks,
			String dateOfDeclaration, String placeOfDeclaration, String kycVerificationDate, String kycVerifierName,
			String kycVerifierDesignation, String kycVerifierBranch, String kycVerifierEmployeeCode,
			String identityProofType, String identityProofNumber, String identityProofExpiryDate,
			String identityProofSubmitted, String identityProofTypeFlag, int age, String residentalStatus, String relatedPersonResidentalStatus) {
		super();
		this.customerType = customerType;
		this.title = title;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.maidenNameTitle = maidenNameTitle;
		this.maidenFirstName = maidenFirstName;
		this.maidenMiddleName = maidenMiddleName;
		this.maidenLastName = maidenLastName;
		this.fatherSpouseNameFlag = fatherSpouseNameFlag;
		this.fatherSpouseTitle = fatherSpouseTitle;
		this.fatherSpouseFirstName = fatherSpouseFirstName;
		this.fatherSpouseMiddleName = fatherSpouseMiddleName;
		this.fatherSpouseLastName = fatherSpouseLastName;
		this.motherTitle = motherTitle;
		this.motherFirstName = motherFirstName;
		this.motherMiddleName = motherMiddleName;
		this.motherLastName = motherLastName;
		this.gender = gender;
		this.panForm60 = panForm60;
		this.birthDate = birthDate;
		this.addressLine1 = addressLine1;
		this.addressLine2 = addressLine2;
		this.addressLine3 = addressLine3;
		this.cityName = cityName;
		this.country = country;
		this.pinCode = pinCode;
		this.addrProofType = addrProofType;
		this.addressProofNumber = addressProofNumber;
		this.correspondenceAddressSameasPermanent = correspondenceAddressSameasPermanent;
		this.corrAddressLine1 = corrAddressLine1;
		this.corrAddressLine2 = corrAddressLine2;
		this.corrAddressLine3 = corrAddressLine3;
		this.corrCityName = corrCityName;
		this.corrCountry = corrCountry;
		this.corrPinCode = corrPinCode;
		this.corrAddrProofType = corrAddrProofType;
		this.homePhone = homePhone;
		this.officePhone = officePhone;
		this.MobileIsdCode = MobileIsdCode;
		this.mobileNumber = mobileNumber;
		this.faxNumber = faxNumber;
		this.email = email;
		this.remarks = remarks;
		this.dateOfDeclaration = dateOfDeclaration;
		this.placeOfDeclaration = placeOfDeclaration;
		this.kycVerificationDate = kycVerificationDate;
		this.kycVerifierName = kycVerifierName;
		this.kycVerifierDesignation = kycVerifierDesignation;
		this.kycVerifierBranch = kycVerifierBranch;
		this.kycVerifierEmployeeCode = kycVerifierEmployeeCode;
		this.identityProofType = identityProofType;
		this.identityProofNumber = identityProofNumber;
		this.identityProofExpiryDate = identityProofExpiryDate;
		this.identityProofSubmitted = identityProofSubmitted;
		this.identityProofTypeFlag = identityProofTypeFlag;
		this.age = age;
		this.corrAddProofNumber = corrAddreProofNumber;
		this.residentalStatus = residentalStatus;
		this.relatedPersonResidentalStatus = relatedPersonResidentalStatus;
	}

	public PendingFormResponse(String customerType2, String customerId) {
		// TODO Auto-generated constructor stub
		this.customerType = customerType2;
		this.title = customerId;
	}

	public PendingFormResponse(String customerType, String title, String firstName, String middleName, String lastName,
			String maidenNameTitle, String maidenFirstName, String maidenMiddleName, String maidenLastName,
			String fatherSpouseNameFlag, String fatherSpouseTitle, String fatherSpouseFirstName,
			String fatherSpouseMiddleName, String fatherSpouseLastName, String motherTitle, String motherFirstName,
			String motherMiddleName, String motherLastName, String gender, String panForm60, String birthDate,
			String addressLine1, String addressLine2, String addressLine3, String cityName, String country,
			String pinCode, String addrProofType, String addressProofNumber,
			String correspondenceAddressSameasPermanent, String corrAddressLine1, String corrAddressLine2,
			String corrAddressLine3, String corrCityName, String corrCountry, String corrPinCode,
			String corrAddrProofType, String corrAddProofNumber, String homePhone, String officePhone,
			String MobileIsdCode, String mobileNumber, String faxNumber, String email, String remarks,
			String dateOfDeclaration, String placeOfDeclaration, String kycVerificationDate, String kycVerifierName,
			String kycVerifierDesignation, String kycVerifierBranch, String kycVerifierEmployeeCode,
			String identityProofType, String identityProofNumber, String identityProofExpiryDate,
			String identityProofSubmitted, String identityProofTypeFlag, int age, String relatedPersonRelation,
			String relatedPersonKYCNo, String relatedPersonTitle, String relatedPersonFirstName,
			String relatedPersonMiddleName, String relatedPersonLastName, String relatedPersonMaidenNameTitle,
			String relatedPersonMaidenFirstName, String relatedPersonMaidenMiddleName,
			String relatedPersonMaidenLastName, String relatedPersonFatherSpouseNameFlag,
			String relatedPersonFatherSpouseTitle, String relatedPersonFatherSpouseFirstName,
			String relatedPersonFatherSpouseMiddleName, String relatedPersonFatherSpouseLastName,
			String relatedPersonMotherTitle, String relatedPersonMotherFirstName, String relatedPersonMotherMiddleName,
			String relatedPersonMotherLastName, String relatedPersonGender, String relatedPersonBirthDate,
			String relatedPersonAddressLine1, String relatedPersonAddressLine2, String relatedPersonAddressLine3,
			String relatedPersonCityName, String relatedPersonCountry, String relatedPersonPinCode,
			String relatedPersonAddrProofType, String relatedPersonNationality,
			String relatedPersonIdentityandAddressProofType, String relatedPersonIdentityProofNumber,
			String relatedPersonDateofDeclaration, String relatedPersonPlaceofDeclaration,
			String relatedPersonKYCVerificationDate, String relatedPersonKYCVerifierName,
			String relatedPersonKYCVerifierDesignation, String relatedPersonKYCVerifierBranch,
			String relatedPersonKYCVerifierEmployeeCode, String relatedPersonOrganizationName,
			String relatedPersonOrganizationCode, String relatedPersonIdentityAndAddressSameFlag,
			String relatedPersonCurrentAddressLine1, String relatedPersonCurrentAddressLine2,
			String relatedPersonCurrentAddressLine3, String relatedPersonCurrentAddressCityTownName,
			String relatedPersonCurrentPinCode, String relatedPersonProofForcurrentAddress,
			String relatedPersonCurrentAddrProofNum, String relatedPersonDirectorIdNum,
			String relatedPersonCurrentRemarks, String relatedPersonTypeDescription, String relatedPersonHomePhone,
			String relatedPersonOfficePhone, String relatedPersonMobileCode, String relatedPersonMobileNumber,
			String relatedPersonEmail, String relatedPersonRemarks, String residentalStatus, String relatedPersonResidentalStatus) {
		super();
		this.customerType = customerType;
		this.title = title;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.maidenNameTitle = maidenNameTitle;
		this.maidenFirstName = maidenFirstName;
		this.maidenMiddleName = maidenMiddleName;
		this.maidenLastName = maidenLastName;
		this.fatherSpouseNameFlag = fatherSpouseNameFlag;
		this.fatherSpouseTitle = fatherSpouseTitle;
		this.fatherSpouseFirstName = fatherSpouseFirstName;
		this.fatherSpouseMiddleName = fatherSpouseMiddleName;
		this.fatherSpouseLastName = fatherSpouseLastName;
		this.motherTitle = motherTitle;
		this.motherFirstName = motherFirstName;
		this.motherMiddleName = motherMiddleName;
		this.motherLastName = motherLastName;
		this.gender = gender;
		this.panForm60 = panForm60;
		this.birthDate = birthDate;
		this.addressLine1 = addressLine1;
		this.addressLine2 = addressLine2;
		this.addressLine3 = addressLine3;
		this.cityName = cityName;
		this.country = country;
		this.pinCode = pinCode;
		this.addrProofType = addrProofType;
		this.addressProofNumber = addressProofNumber;
		this.correspondenceAddressSameasPermanent = correspondenceAddressSameasPermanent;
		this.corrAddressLine1 = corrAddressLine1;
		this.corrAddressLine2 = corrAddressLine2;
		this.corrAddressLine3 = corrAddressLine3;
		this.corrCityName = corrCityName;
		this.corrCountry = corrCountry;
		this.corrPinCode = corrPinCode;
		this.corrAddrProofType = corrAddrProofType;
		this.corrAddProofNumber = corrAddProofNumber;
		this.homePhone = homePhone;
		this.officePhone = officePhone;
		this.MobileIsdCode = MobileIsdCode;
		this.mobileNumber = mobileNumber;
		this.faxNumber = faxNumber;
		this.email = email;
		this.remarks = remarks;
		this.dateOfDeclaration = dateOfDeclaration;
		this.placeOfDeclaration = placeOfDeclaration;
		this.kycVerificationDate = kycVerificationDate;
		this.kycVerifierName = kycVerifierName;
		this.kycVerifierDesignation = kycVerifierDesignation;
		this.kycVerifierBranch = kycVerifierBranch;
		this.kycVerifierEmployeeCode = kycVerifierEmployeeCode;
		this.identityProofType = identityProofType;
		this.identityProofNumber = identityProofNumber;
		this.identityProofExpiryDate = identityProofExpiryDate;
		this.identityProofSubmitted = identityProofSubmitted;
		this.identityProofTypeFlag = identityProofTypeFlag;
		this.age = age;
		this.relatedPersonRelation = relatedPersonRelation;
		this.relatedPersonKYCNo = relatedPersonKYCNo;
		this.relatedPersonTitle = relatedPersonTitle;
		this.relatedPersonFirstName = relatedPersonFirstName;
		this.relatedPersonMiddleName = relatedPersonMiddleName;
		this.relatedPersonLastName = relatedPersonLastName;
		this.relatedPersonMaidenNameTitle = relatedPersonMaidenNameTitle;
		this.relatedPersonMaidenFirstName = relatedPersonMaidenFirstName;
		this.relatedPersonMaidenMiddleName = relatedPersonMaidenMiddleName;
		this.relatedPersonMaidenLastName = relatedPersonMaidenLastName;
		this.relatedPersonFatherSpouseNameFlag = relatedPersonFatherSpouseNameFlag;
		this.relatedPersonFatherSpouseTitle = relatedPersonFatherSpouseTitle;
		this.relatedPersonFatherSpouseFirstName = relatedPersonFatherSpouseFirstName;
		this.relatedPersonFatherSpouseMiddleName = relatedPersonFatherSpouseMiddleName;
		this.relatedPersonFatherSpouseLastName = relatedPersonFatherSpouseLastName;
		this.relatedPersonMotherTitle = relatedPersonMotherTitle;
		this.relatedPersonMotherFirstName = relatedPersonMotherFirstName;
		this.relatedPersonMotherMiddleName = relatedPersonMotherMiddleName;
		this.relatedPersonMotherLastName = relatedPersonMotherLastName;
		this.relatedPersonGender = relatedPersonGender;
		this.relatedPersonBirthDate = relatedPersonBirthDate;
		this.relatedPersonAddressLine1 = relatedPersonAddressLine1;
		this.relatedPersonAddressLine2 = relatedPersonAddressLine2;
		this.relatedPersonAddressLine3 = relatedPersonAddressLine3;
		this.relatedPersonCityName = relatedPersonCityName;
		this.relatedPersonCountry = relatedPersonCountry;
		this.relatedPersonPinCode = relatedPersonPinCode;
		this.relatedPersonAddrProofType = relatedPersonAddrProofType;
		this.relatedPersonNationality = relatedPersonNationality;
		this.relatedPersonIdentityandAddressProofType = relatedPersonIdentityandAddressProofType;
		this.relatedPersonIdentityProofNumber = relatedPersonIdentityProofNumber;
		this.relatedPersonDateofDeclaration = relatedPersonDateofDeclaration;
		this.relatedPersonPlaceofDeclaration = relatedPersonPlaceofDeclaration;
		this.relatedPersonKYCVerificationDate = relatedPersonKYCVerificationDate;
		this.relatedPersonKYCVerifierName = relatedPersonKYCVerifierName;
		this.relatedPersonKYCVerifierDesignation = relatedPersonKYCVerifierDesignation;
		this.relatedPersonKYCVerifierBranch = relatedPersonKYCVerifierBranch;
		this.relatedPersonKYCVerifierEmployeeCode = relatedPersonKYCVerifierEmployeeCode;
		this.relatedPersonOrganizationName = relatedPersonOrganizationName;
		this.relatedPersonOrganizationCode = relatedPersonOrganizationCode;
		this.relatedPersonIdentityAndAddressSameFlag = relatedPersonIdentityAndAddressSameFlag;
		this.relatedPersonCurrentAddressLine1 = relatedPersonCurrentAddressLine1;
		this.relatedPersonCurrentAddressLine2 = relatedPersonCurrentAddressLine2;
		this.relatedPersonCurrentAddressLine3 = relatedPersonCurrentAddressLine3;
		this.relatedPersonCurrentAddressCityTownName = relatedPersonCurrentAddressCityTownName;
		this.relatedPersonCurrentPinCode = relatedPersonCurrentPinCode;
		this.relatedPersonProofForcurrentAddress = relatedPersonProofForcurrentAddress;
		this.relatedPersonCurrentAddrProofNum = relatedPersonCurrentAddrProofNum;
		this.relatedPersonDirectorIdNum = relatedPersonDirectorIdNum;
		this.relatedPersonCurrentRemarks = relatedPersonCurrentRemarks;
		this.relatedPersonTypeDescription = relatedPersonTypeDescription;
		this.relatedPersonHomePhone = relatedPersonHomePhone;
		this.relatedPersonOfficePhone = relatedPersonOfficePhone;
		this.relatedPersonMobileCode = relatedPersonMobileCode;
		this.relatedPersonMobileNumber = relatedPersonMobileNumber;
		this.relatedPersonEmail = relatedPersonEmail;
		this.relatedPersonRemarks = relatedPersonRemarks;
		this.residentalStatus = residentalStatus;
		this.relatedPersonResidentalStatus = relatedPersonResidentalStatus;
	}

}
