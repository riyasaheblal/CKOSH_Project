package com.kyc.model;

import java.util.Date;
public class GuardianDetails
{
    private String guardianRelation;
    private CKYC_CustomerFullName guardianFullName;
    private CKYC_VerifierDetails guardianKYCVerifier;
    private CKYC_CustomerFullName maiden_name;
    private CKYC_CustomerRelativeName guardianFatherSpouse;
    private CKYC_CustomerFullName mother_name;
    private String gender;
    private String maritalStatus;
    private String nationality;
    private String occupation;
    private Date dob;
    private CKYC_CustomerResidentialAddress residentialAddress;
    private IdentityProof identityProof;
    private CKYC_Customer_OtherDetails otherDetails;
    private String ckycNumber;
    private String countryOfBirth;
    private String organisationName;
    private String organisationCode;
    private String addOrDeleteRelatedPerson;
    private String E_KYC_Authentication;
    private String Offline_verification_of_Aadhaar;
    private String Image_name_in_the_folder_for_Photograph;
    private String Image_name_in_the_folder_for_Proof_submitted_for_Proof_of_Identity_and_Address;
    private String Image_name_in_the_folder_for_Proof_submitted_for_Current_Address;
    private CurrentAddress currentAddress;
    private String Director_Identification_Number;
    private String Remarks_if_any;
    private String Related_Person_type_Others_Description;
    private CKYC_CustomerContactInfo contactInfo;
    
    public GuardianDetails(CKYC_CustomerFullName maiden_name, CKYC_CustomerResidentialAddress residentialAddress,
			String ckycNumber,CurrentAddress currentAddress) {
		super();
		this.maiden_name = maiden_name;
		this.residentialAddress = residentialAddress;
		this.ckycNumber = ckycNumber;
		this.currentAddress=currentAddress;
	}
	public String getCountryOfBirth()
    {
        return this.countryOfBirth;
    }
    public void setCountryOfBirth(String countryOfBirth)
    {
        this.countryOfBirth = countryOfBirth;
    }
    public CKYC_CustomerFullName getMaiden_name()
    {
        return this.maiden_name;
    }
    public void setMaiden_name(CKYC_CustomerFullName maiden_name)
    {
        this.maiden_name = maiden_name;
    }
    public CKYC_CustomerRelativeName getGuardianFatherSpouse()
    {
        return this.guardianFatherSpouse;
    }
    public void setGuardianFatherSpouse(CKYC_CustomerRelativeName guardianFatherSpouse)
    {
        this.guardianFatherSpouse = guardianFatherSpouse;
    }
    public String getGender()
    {
        return this.gender;
    }
    public void setGender(String gender)
    {
        this.gender = gender;
    }
    public String getMaritalStatus()
    {
        return this.maritalStatus;
    }
    public void setMaritalStatus(String maritalStatus)
    {
        this.maritalStatus = maritalStatus;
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
    public IdentityProof getIdentityProof()
    {
        return this.identityProof;
    }
    public void setIdentityProof(IdentityProof identityProof)
    {
        this.identityProof = identityProof;
    }
    public CKYC_Customer_OtherDetails getOtherDetails()
    {
        return this.otherDetails;
    }
    public void setOtherDetails(CKYC_Customer_OtherDetails otherDetails)
    {
        this.otherDetails = otherDetails;
    }
    public GuardianDetails(String guardianRelation, CKYC_CustomerFullName guardianFullName, IdentityProof identityProof, CKYC_VerifierDetails guardianKYCVerifier)
    {
        this.guardianRelation = guardianRelation;
        this.guardianFullName = guardianFullName;
        this.identityProof = identityProof;
        this.guardianKYCVerifier = guardianKYCVerifier;
    }
    public String getGuardianRelation()
    {
        return this.guardianRelation;
    }
    public void setGuardianRelation(String guardianRelation)
    {
        this.guardianRelation = guardianRelation;
    }
    public CKYC_CustomerFullName getGuardianFullName()
    {
        return this.guardianFullName;
    }
    public void setGuardianFullName(CKYC_CustomerFullName guardianFullName)
    {
        this.guardianFullName = guardianFullName;
    }
    public CKYC_VerifierDetails getGuardianKYCVerifier()
    {
        return this.guardianKYCVerifier;
    }
    public void setGuardianKYCVerifier(CKYC_VerifierDetails guardianKYCVerifier)
    {
        this.guardianKYCVerifier = guardianKYCVerifier;
    }
    public CKYC_CustomerFullName getMother_name()
    {
        return this.mother_name;
    }
    public void setMother_name(CKYC_CustomerFullName mother_name)
    {
        this.mother_name = mother_name;
    }
    public CKYC_CustomerResidentialAddress getResidentialAddress()
    {
        return this.residentialAddress;
    }
    public void setResidentialAddress(CKYC_CustomerResidentialAddress residentialAddress)
    {
        this.residentialAddress = residentialAddress;
    }
    public String getCkycNumber()
    {
        return this.ckycNumber;
    }
    public void setCkycNumber(String ckycNumber)
    {
        this.ckycNumber = ckycNumber;
    }
    public String getOrganisationName()
    {
        return this.organisationName;
    }
    public void setOrganisationName(String organisationName)
    {
        this.organisationName = organisationName;
    }
    public String getOrganisationCode()
    {
        return this.organisationCode;
    }
    public void setOrganisationCode(String organisationCode)
    {
        this.organisationCode = organisationCode;
    }
    public String getAddOrDeleteRelatedPerson()
    {
        return this.addOrDeleteRelatedPerson;
    }
    public void setAddOrDeleteRelatedPerson(String addOrDeleteRelatedPerson)
    {
        this.addOrDeleteRelatedPerson = addOrDeleteRelatedPerson;
    }
    public String getE_KYC_Authentication()
    {
        return this.E_KYC_Authentication;
    }
    public void setE_KYC_Authentication(String E_KYC_Authentication)
    {
        this.E_KYC_Authentication = E_KYC_Authentication;
    }
    public String getOffline_verification_of_Aadhaar()
    {
        return this.Offline_verification_of_Aadhaar;
    }
    public void setOffline_verification_of_Aadhaar(String Offline_verification_of_Aadhaar)
    {
        this.Offline_verification_of_Aadhaar = Offline_verification_of_Aadhaar;
    }
    public String getImage_name_in_the_folder_for_Photograph()
    {
        return this.Image_name_in_the_folder_for_Photograph;
    }
    public void setImage_name_in_the_folder_for_Photograph(String Image_name_in_the_folder_for_Photograph)
    {
        this.Image_name_in_the_folder_for_Photograph = Image_name_in_the_folder_for_Photograph;
    }
    public String getImage_name_in_the_folder_for_Proof_submitted_for_Proof_of_Identity_and_Address()
    {
        return this.Image_name_in_the_folder_for_Proof_submitted_for_Proof_of_Identity_and_Address;
    }
    public void setImage_name_in_the_folder_for_Proof_submitted_for_Proof_of_Identity_and_Address(String Image_name_in_the_folder_for_Proof_submitted_for_Proof_of_Identity_and_Address)
    {
        this.Image_name_in_the_folder_for_Proof_submitted_for_Proof_of_Identity_and_Address = Image_name_in_the_folder_for_Proof_submitted_for_Proof_of_Identity_and_Address;
    }
    public String getImage_name_in_the_folder_for_Proof_submitted_for_Current_Address()
    {
        return this.Image_name_in_the_folder_for_Proof_submitted_for_Current_Address;
    }
    public void setImage_name_in_the_folder_for_Proof_submitted_for_Current_Address(String Image_name_in_the_folder_for_Proof_submitted_for_Current_Address)
    {
        this.Image_name_in_the_folder_for_Proof_submitted_for_Current_Address = Image_name_in_the_folder_for_Proof_submitted_for_Current_Address;
    }
    public CurrentAddress getCurrentAddress()
    {
        return this.currentAddress;
    }
    public void setCurrentAddress(CurrentAddress currentAddress)
    {
        this.currentAddress = currentAddress;
    }
    public String getDirector_Identification_Number()
    {
        return this.Director_Identification_Number;
    }
    public void setDirector_Identification_Number(String Director_Identification_Number)
    {
        this.Director_Identification_Number = Director_Identification_Number;
    }
    public String getRemarks_if_any()
    {
        return this.Remarks_if_any;
    }
    public void setRemarks_if_any(String Remarks_if_any)
    {
        this.Remarks_if_any = Remarks_if_any;
    }
    public String getRelated_Person_type_Others_Description()
    {
        return this.Related_Person_type_Others_Description;
    }
    public void setRelated_Person_type_Others_Description(String Related_Person_type_Others_Description)
    {
        this.Related_Person_type_Others_Description = Related_Person_type_Others_Description;
    }
    public CKYC_CustomerContactInfo getContactInfo()
    {
        return this.contactInfo;
    }
    public void setContactInfo(CKYC_CustomerContactInfo contactInfo)
    {
        this.contactInfo = contactInfo;
    }
}