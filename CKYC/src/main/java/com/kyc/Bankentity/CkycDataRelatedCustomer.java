package com.kyc.Bankentity;

import java.sql.Timestamp;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "ckyc_data_relatedcustomer")
public class CkycDataRelatedCustomer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "branch_id")
    private Integer branchId;

    @Column(name = "institution_id")
    private String institutionId;

    @Column(name = "constitutiontype")
    private String constitutionType;

    @Column(name = "customertype")
    private String customerType;

    @Column(name = "lastupdatetime")
    private Timestamp lastUpdateTime;

    @Column(name = "fullname")
    private String fullName; // This is typically stored as a JSON, but we'll keep it as a String for simplicity

    @Column(name = "residential_address")
    private String residentialAddress; // Assuming it will be stored as a string (could be JSON too)

    @Column(name = "corresponding_address")
    private String correspondingAddress;

    @Column(name = "jurisdiction_address")
    private String jurisdictionAddress;

    @Column(name = "customer_details")
    private String customerDetails;

    @Column(name = "customer_contactInfo")
    private String customerContactInfo;

    @Column(name = "kyc_verifierDetails")
    private String kycVerifierDetails;

    @Column(name = "status")
    private Integer status;

    @Column(name = "action_date")
    private Timestamp actionDate;

    @Column(name = "lastupdateby")
    private String lastUpdateBy;

    @Column(name = "guardiandetails")
    private String guardianDetails;

    @Column(name = "recordtype")
    private Integer recordType;

    @Column(name = "errordetails")
    private String errorDetails;

    @Column(name = "ckyc_number")
    private String ckycNumber;

    @Column(name = "sys_referenceNo")
    private String sysReferenceNo;

    //@Transient
    @Column(name = "flag")
    private Integer flag;

    @Column(name = "Record_status")
    private Integer recordStatus;

    @Column(name = "response_one_time")
    private Timestamp responseOneTime;

    @Column(name = "periodic_response_upload_date")
    private Timestamp periodicResponseUploadDate;

    @Column(name = "decline_reason")
    private String declineReason;

    @Column(name = "updateBy_checker")
    private String updateByChecker;

    @Column(name = "updateBy_maker")
    private String updateByMaker;

    @Column(name = "ckyc_datacol1")
    private String ckycDatacol1;

    @Column(name = "ckyc_datacol2")
    private String ckycDatacol2;

    @Column(name = "ckyc_datacol3")
    private String ckycDatacol3;

    @Column(name = "ckyc_datacol4")
    private String ckycDatacol4;

    @Column(name = "ckyc_datacol5")
    private String ckycDatacol5;

    @Column(name = "ckyc_datacol6")
    private String ckycDatacol6;

    @Column(name = "CreateDt")
    private Date createDt;

    @Column(name = "InsertDt")
    private Date insertDt;

    @Column(name = "AmendDt")
    private Date amendDt;

    @Column(name = "linked_customer")
    private String linkedCustomer;

    @Column(name = "GCreatedt")
    private Date gCreatedt;

    @Column(name = "digital_kyc_flag")
    private String digitalKycFlag;

    @Column(name = "DATEADD")
    private String dateAdd;

    @Column(name = "DELETED")
    private String deleted;

    @Column(name = "is_Deleted")
    private String isDeleted;

    @Column(name = "Attachment_details_Customer_id")
    private String attachmentDetailsCustomerId;

    @Column(name = "legal_type")
    private String legalType;

    @Column(name = "relSeq")
    private Integer relSeq;

    @Column(name = "primaryId")
    private String primaryId;

    @Transient
   	private String branchIdFallback; // Optional field for non-integer inputs

    
    
    
	public void setStatus(Integer status) {
		this.status = status;
	}

	public void setRecordType(Integer recordType) {
		this.recordType = recordType;
	}

	public void setBranchIdFallback(String branchIdFallback) {
		this.branchIdFallback = branchIdFallback;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public Integer getBranchId() {
		return branchId;
	}

	public void setBranchId(Integer branchId) {
		this.branchId = branchId;
	}

	public String getInstitutionId() {
		return institutionId;
	}

	public void setInstitutionId(String institutionId) {
		this.institutionId = institutionId;
	}

	public String getConstitutionType() {
		return constitutionType;
	}

	public void setConstitutionType(String constitutionType) {
		this.constitutionType = constitutionType;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public Timestamp getLastUpdateTime() {
		return lastUpdateTime;
	}

	public void setLastUpdateTime(Timestamp lastUpdateTime) {
		this.lastUpdateTime = lastUpdateTime;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getResidentialAddress() {
		return residentialAddress;
	}

	public void setResidentialAddress(String residentialAddress) {
		this.residentialAddress = residentialAddress;
	}

	public String getCorrespondingAddress() {
		return correspondingAddress;
	}

	public void setCorrespondingAddress(String correspondingAddress) {
		this.correspondingAddress = correspondingAddress;
	}

	public String getJurisdictionAddress() {
		return jurisdictionAddress;
	}

	public void setJurisdictionAddress(String jurisdictionAddress) {
		this.jurisdictionAddress = jurisdictionAddress;
	}

	public String getCustomerDetails() {
		return customerDetails;
	}

	public void setCustomerDetails(String customerDetails) {
		this.customerDetails = customerDetails;
	}

	public String getCustomerContactInfo() {
		return customerContactInfo;
	}

	public void setCustomerContactInfo(String customerContactInfo) {
		this.customerContactInfo = customerContactInfo;
	}

	public String getKycVerifierDetails() {
		return kycVerifierDetails;
	}

	public void setKycVerifierDetails(String kycVerifierDetails) {
		this.kycVerifierDetails = kycVerifierDetails;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Timestamp getActionDate() {
		return actionDate;
	}

	public void setActionDate(Timestamp actionDate) {
		this.actionDate = actionDate;
	}

	public String getLastUpdateBy() {
		return lastUpdateBy;
	}

	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}

	public String getGuardianDetails() {
		return guardianDetails;
	}

	public void setGuardianDetails(String guardianDetails) {
		this.guardianDetails = guardianDetails;
	}

	public int getRecordType() {
		return recordType;
	}

	public void setRecordType(int recordType) {
		this.recordType = recordType;
	}

	public String getErrorDetails() {
		return errorDetails;
	}

	public void setErrorDetails(String errorDetails) {
		this.errorDetails = errorDetails;
	}

	public String getCkycNumber() {
		return ckycNumber;
	}

	public void setCkycNumber(String ckycNumber) {
		this.ckycNumber = ckycNumber;
	}

	public String getSysReferenceNo() {
		return sysReferenceNo;
	}

	public void setSysReferenceNo(String sysReferenceNo) {
		this.sysReferenceNo = sysReferenceNo;
	}

	public Integer getFlag() {
		return flag;
	}

	public void setFlag(Integer flag) {
		this.flag = flag;
	}

	public Integer getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(Integer recordStatus) {
		this.recordStatus = recordStatus;
	}

	public void setRecordStatus(int recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Timestamp getResponseOneTime() {
		return responseOneTime;
	}

	public void setResponseOneTime(Timestamp responseOneTime) {
		this.responseOneTime = responseOneTime;
	}

	public Timestamp getPeriodicResponseUploadDate() {
		return periodicResponseUploadDate;
	}

	public void setPeriodicResponseUploadDate(Timestamp periodicResponseUploadDate) {
		this.periodicResponseUploadDate = periodicResponseUploadDate;
	}

	public String getDeclineReason() {
		return declineReason;
	}

	public void setDeclineReason(String declineReason) {
		this.declineReason = declineReason;
	}

	public String getUpdateByChecker() {
		return updateByChecker;
	}

	public void setUpdateByChecker(String updateByChecker) {
		this.updateByChecker = updateByChecker;
	}

	public String getUpdateByMaker() {
		return updateByMaker;
	}

	public void setUpdateByMaker(String updateByMaker) {
		this.updateByMaker = updateByMaker;
	}

	public String getCkycDatacol1() {
		return ckycDatacol1;
	}

	public void setCkycDatacol1(String ckycDatacol1) {
		this.ckycDatacol1 = ckycDatacol1;
	}

	public String getCkycDatacol2() {
		return ckycDatacol2;
	}

	public void setCkycDatacol2(String ckycDatacol2) {
		this.ckycDatacol2 = ckycDatacol2;
	}

	public String getCkycDatacol3() {
		return ckycDatacol3;
	}

	public void setCkycDatacol3(String ckycDatacol3) {
		this.ckycDatacol3 = ckycDatacol3;
	}

	public String getCkycDatacol4() {
		return ckycDatacol4;
	}

	public void setCkycDatacol4(String ckycDatacol4) {
		this.ckycDatacol4 = ckycDatacol4;
	}

	public String getCkycDatacol5() {
		return ckycDatacol5;
	}

	public void setCkycDatacol5(String ckycDatacol5) {
		this.ckycDatacol5 = ckycDatacol5;
	}

	public String getCkycDatacol6() {
		return ckycDatacol6;
	}

	public void setCkycDatacol6(String ckycDatacol6) {
		this.ckycDatacol6 = ckycDatacol6;
	}

	public Date getCreateDt() {
		return createDt;
	}

	public void setCreateDt(Date createDt) {
		this.createDt = createDt;
	}

	public Date getInsertDt() {
		return insertDt;
	}

	public void setInsertDt(Date insertDt) {
		this.insertDt = insertDt;
	}

	public Date getAmendDt() {
		return amendDt;
	}

	public void setAmendDt(Date amendDt) {
		this.amendDt = amendDt;
	}

	public String getLinkedCustomer() {
		return linkedCustomer;
	}

	public void setLinkedCustomer(String linkedCustomer) {
		this.linkedCustomer = linkedCustomer;
	}

	public Date getgCreatedt() {
		return gCreatedt;
	}

	public void setgCreatedt(Date gCreatedt) {
		this.gCreatedt = gCreatedt;
	}

	public String getDigitalKycFlag() {
		return digitalKycFlag;
	}

	public void setDigitalKycFlag(String digitalKycFlag) {
		this.digitalKycFlag = digitalKycFlag;
	}

	public String getDateAdd() {
		return dateAdd;
	}

	public void setDateAdd(String dateAdd) {
		this.dateAdd = dateAdd;
	}

	public String getDeleted() {
		return deleted;
	}

	public void setDeleted(String deleted) {
		this.deleted = deleted;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getAttachmentDetailsCustomerId() {
		return attachmentDetailsCustomerId;
	}

	public void setAttachmentDetailsCustomerId(String attachmentDetailsCustomerId) {
		this.attachmentDetailsCustomerId = attachmentDetailsCustomerId;
	}

	public String getLegalType() {
		return legalType;
	}

	public void setLegalType(String legalType) {
		this.legalType = legalType;
	}

	public Integer getRelSeq() {
		return relSeq;
	}

	public void setRelSeq(Integer relSeq) {
		this.relSeq = relSeq;
	}

	public String getPrimaryId() {
		return primaryId;
	}

	public void setPrimaryId(String primaryId) {
		this.primaryId = primaryId;
	}
    

	// Setter that handles Integer and String inputs
			public void setBranchId(Object branchId) {
			    if (branchId instanceof Integer) {
			        this.branchId = (Integer) branchId; // Directly set Integer
			        this.branchIdFallback = null; // Clear fallback
			    } else if (branchId instanceof String) {
			        try {
			            this.branchId = Integer.valueOf((String) branchId); // Try converting String to Integer
			            this.branchIdFallback = null; // Clear fallback
			        } catch (NumberFormatException e) {
			            this.branchIdFallback = (String) branchId; // Store non-integer strings in the fallback
			            this.branchId = null; // Clear primary field
			        }
			    } else {
			        throw new IllegalArgumentException("Unsupported data type for branchId");
			    }
			}
			
			// Getter for fallback branchId (non-integer values)
			public String getBranchIdFallback() {
			    return this.branchIdFallback;
			}

}