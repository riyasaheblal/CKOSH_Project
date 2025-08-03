package com.kyc.model;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonMerge;
public class LegalCustomer
{
    private int id;
    private String customerId;
    private int branch_id;
    private String institution_id;
    private String constitutionType;
    private String customerType;
    @JsonMerge
    private CKYC_CustomerFullName fullname;
    @JsonMerge
    private CKYC_CustomerRelativeName FatherorSpouse;
    @JsonMerge
    CKYC_CustomerRelativeName mother;
    @JsonMerge
    private LegalEntityName legalentityname;
    @JsonMerge
    private LegalCustomerDetails custDetails;
    @JsonMerge
    private IdentityProof identityProof;
    @JsonMerge
    private legalCustomerResidentialAddress resAddress;
    @JsonMerge
    private CKYC_CustomerJurisdictionAddress juriAddress;
    @JsonMerge
    private CKYC_CustomerCorrespondingAddress corrAddress;
    @JsonMerge
    private CKYC_CustomerContactlegal contactInfo;
    @JsonMerge
    CKYC_Customer_OtherDetails otherDetails;
    @JsonMerge
    private CKYC_VerifierDetailslegal kycVerifierDetails;
    @JsonMerge
    private List <CKYC_Attachments_Legal> documents;
    @JsonMerge
    private GuardianDetails guardian;
    private int Status;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS")
    private Timestamp lastUpdate;
    private String lastUpdateBy;
    private int recordType;
    private String sys_referenceNo;
    private String ckyc_number;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS")
    private Timestamp periodic_response_upload_date;
    private String decline_reason;
    private String errordetails;
    private String updateBy_maker;
    private String branch_name;
    private Date createDate;
    private Date insertDate;
    private Date amendDate;
    private String linkedCustomer;
    private Date GCreatedt;
    public CKYC_CustomerFullName getFullname()
    {
        return this.fullname;
    }
    public void setFullname(CKYC_CustomerFullName fullname)
    {
        this.fullname = fullname;
    }
    public LegalCustomer()
    {}
    public LegalCustomer(int id, String customerId, int branch_id, String institution_id, String constitutionType, String customer_type, IdentityProof identityProof, legalCustomerResidentialAddress resAddress, CKYC_CustomerCorrespondingAddress corrAddress, CKYC_CustomerContactlegal contactInfo, CKYC_VerifierDetailslegal kycVerifierDetails, List <CKYC_Attachments_Legal> documents, int Status, Timestamp lastUpdate, String lastUpdateBy)
    {
        this.id = id;
        this.customerId = customerId;
        this.branch_id = branch_id;
        this.institution_id = institution_id;
        this.constitutionType = constitutionType;
        this.customerType = customer_type;
        this.identityProof = identityProof;
        this.resAddress = resAddress;
        this.corrAddress = corrAddress;
        this.contactInfo = contactInfo;
        this.kycVerifierDetails = kycVerifierDetails;
        this.documents = documents;
        this.Status = Status;
        this.lastUpdate = lastUpdate;
        this.lastUpdateBy = lastUpdateBy;
    }
    public CKYC_Customer_OtherDetails getOtherDetails()
    {
        return this.otherDetails;
    }
    public void setOtherDetails(CKYC_Customer_OtherDetails otherDetails)
    {
        this.otherDetails = otherDetails;
    }
    public CKYC_CustomerRelativeName getMother()
    {
        return this.mother;
    }
    public void setMother(CKYC_CustomerRelativeName mother)
    {
        this.mother = mother;
    }
    public CKYC_CustomerRelativeName getFatherorSpouse()
    {
        return this.FatherorSpouse;
    }
    public void setFatherorSpouse(CKYC_CustomerRelativeName FatherorSpouse)
    {
        this.FatherorSpouse = FatherorSpouse;
    }
    public int getId()
    {
        return this.id;
    }
    public void setId(int id)
    {
        this.id = id;
    }
    public String getCustomerId()
    {
        return this.customerId;
    }
    public void setCustomerId(String customerId)
    {
        this.customerId = customerId;
    }
    public int getBranch_id()
    {
        return this.branch_id;
    }
    public void setBranch_id(int branch_id)
    {
        this.branch_id = branch_id;
    }
    public String getInstitution_id()
    {
        return this.institution_id;
    }
    public void setInstitution_id(String institution_id)
    {
        this.institution_id = institution_id;
    }
    public String getConstitutionType()
    {
        return this.constitutionType;
    }
    public void setConstitutionType(String constitutionType)
    {
        this.constitutionType = constitutionType;
    }
    public String getCustomer_type()
    {
        return this.customerType;
    }
    public void setCustomer_type(String customer_type)
    {
        this.customerType = customer_type;
    }
    public IdentityProof getIdentityProof()
    {
        return this.identityProof;
    }
    public void setIdentityProof(IdentityProof identityProof)
    {
        this.identityProof = identityProof;
    }
    public legalCustomerResidentialAddress getResAddress()
    {
        return this.resAddress;
    }
    public void setResAddress(legalCustomerResidentialAddress resAddress)
    {
        this.resAddress = resAddress;
    }
    public CKYC_CustomerCorrespondingAddress getCorrAddress()
    {
        return this.corrAddress;
    }
    public void setCorrAddress(CKYC_CustomerCorrespondingAddress corrAddress)
    {
        this.corrAddress = corrAddress;
    }
    public String getCustomerType()
    {
        return this.customerType;
    }
    public void setCustomerType(String customerType)
    {
        this.customerType = customerType;
    }
    public CKYC_CustomerContactlegal getContactInfo()
    {
        return this.contactInfo;
    }
    public void setContactInfo(CKYC_CustomerContactlegal contactInfo)
    {
        this.contactInfo = contactInfo;
    }
    public CKYC_VerifierDetailslegal getKycVerifierDetails()
    {
        return this.kycVerifierDetails;
    }
    public void setKycVerifierDetails(CKYC_VerifierDetailslegal kycVerifierDetails)
    {
        this.kycVerifierDetails = kycVerifierDetails;
    }
    public List <CKYC_Attachments_Legal> getDocuments()
    {
        return this.documents;
    }
    public void setDocuments(List <CKYC_Attachments_Legal> documents)
    {
        this.documents = documents;
    }
    public int getStatus()
    {
        return this.Status;
    }
    public void setStatus(int Status)
    {
        this.Status = Status;
    }
    public Timestamp getLastUpdate()
    {
        return this.lastUpdate;
    }
    public void setLastUpdate(Timestamp lastUpdate)
    {
        this.lastUpdate = lastUpdate;
    }
    public String getLastUpdateBy()
    {
        return this.lastUpdateBy;
    }
    public void setLastUpdateBy(String lastUpdateBy)
    {
        this.lastUpdateBy = lastUpdateBy;
    }
    public int getRecordType()
    {
        return this.recordType;
    }
    public void setRecordType(int recordType)
    {
        this.recordType = recordType;
    }
    public String getSys_referenceNo()
    {
        return this.sys_referenceNo;
    }
    public void setSys_referenceNo(String sys_referenceNo)
    {
        this.sys_referenceNo = sys_referenceNo;
    }
    public String getCkyc_number()
    {
        return this.ckyc_number;
    }
    public void setCkyc_number(String ckyc_number)
    {
        this.ckyc_number = ckyc_number;
    }
    public Timestamp getPeriodic_response_upload_date()
    {
        return this.periodic_response_upload_date;
    }
    public void setPeriodic_response_upload_date(Timestamp periodic_response_upload_date)
    {
        this.periodic_response_upload_date = periodic_response_upload_date;
    }
    public String getDecline_reason()
    {
        return this.decline_reason;
    }
    public void setDecline_reason(String decline_reason)
    {
        this.decline_reason = decline_reason;
    }
    public String getErrordetails()
    {
        return this.errordetails;
    }
    public void setErrordetails(String errordetails)
    {
        this.errordetails = errordetails;
    }
    public String getUpdateBy_maker()
    {
        return this.updateBy_maker;
    }
    public void setUpdateBy_maker(String updateBy_maker)
    {
        this.updateBy_maker = updateBy_maker;
    }
    public String getBranch_name()
    {
        return this.branch_name;
    }
    public void setBranch_name(String branch_name)
    {
        this.branch_name = branch_name;
    }
    public Date getCreateDate()
    {
        return this.createDate;
    }
    public void setCreateDate(Date createDate)
    {
        this.createDate = createDate;
    }
    public Date getInsertDate()
    {
        return this.insertDate;
    }
    public void setInsertDate(Date insertDate)
    {
        this.insertDate = insertDate;
    }
    public Date getAmendDate()
    {
        return this.amendDate;
    }
    public void setAmendDate(Date amendDate)
    {
        this.amendDate = amendDate;
    }
    public String getLinkedCustomer()
    {
        return this.linkedCustomer;
    }
    public void setLinkedCustomer(String linkedCustomer)
    {
        this.linkedCustomer = linkedCustomer;
    }
    public Date getGCreatedt()
    {
        return this.GCreatedt;
    }
    public void setGCreatedt(Date GCreatedt)
    {
        this.GCreatedt = GCreatedt;
    }
    public LegalEntityName getLegalentityname()
    {
        return this.legalentityname;
    }
    public void setLegalentityname(LegalEntityName legalentityname)
    {
        this.legalentityname = legalentityname;
    }
    public LegalCustomerDetails getCustDetails()
    {
        return this.custDetails;
    }
    public void setCustDetails(LegalCustomerDetails custDetails)
    {
        this.custDetails = custDetails;
    }
    public GuardianDetails getGuardian()
    {
        return this.guardian;
    }
    public void setGuardian(GuardianDetails guardian)
    {
        this.guardian = guardian;
    }
    public CKYC_CustomerJurisdictionAddress getJuriAddress()
    {
        return this.juriAddress;
    }
    public void setJuriAddress(CKYC_CustomerJurisdictionAddress juriAddress)
    {
        this.juriAddress = juriAddress;
    }
}