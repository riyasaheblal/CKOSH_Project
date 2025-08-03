package com.kyc.Bankentity;

import jakarta.persistence.*;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
@Entity
@Table(name="ckyc_data")
public class CKYC_Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    
    @Column(name = "customer_id")
    private Long customerId;

    
    @Column(name = "branch_id")
    private Integer branchId;

 
    @Column(name = "institution_id", length = 30)
    private String institutionId;

   
    @Column(name = "constitutiontype", length = 12)
    private String constitutionType;

  
    @Column(name = "customertype", length = 12)
    private String customerType;

    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "IST")
    @Column(name = "lastupdatetime")
    private Timestamp lastUpdateTime;

    
    @Column(name = "fullname", columnDefinition = "json")
    private String fullName;

    
    @Column(name = "residential_address", columnDefinition = "json")
    private String residentialAddress;

    
    @Column(name = "corresponding_address", columnDefinition = "json")
    private String correspondingAddress;

    
    @Column(name = "jurisdiction_address", columnDefinition = "json")
    private String jurisdictionAddress;

    
    @Column(name = "customer_details", columnDefinition = "json")
    private String customerDetails;

    
    @Column(name = "customer_contactInfo", columnDefinition = "json")
    private String customerContactInfo;

    
    @Column(name = "kyc_verifierDetails", columnDefinition = "json")
    private String kycVerifierDetails;

   
    @Column(name = "status")
    private Integer status;

    
    @Column(name = "action_date", insertable = false, updatable = false)
    private Timestamp actionDate;

    
    @Column(name = "lastupdateby", length = 45)
    private String lastUpdateBy;

    
    @Column(name = "guardiandetails", columnDefinition = "json")
    private String guardianDetails;

    
    @Column(name = "recordtype")
    private Integer recordType;

    
    @Column(name = "errordetails", length = 1000)
    private String errorDetails;

    
    @Column(name = "ckyc_number", length = 1000)
    private String ckycNumber;

  
    @Column(name = "sys_referenceNo", length = 235)
    private String sysReferenceNo;

    @Transient
    @Column(name = "flag")
    private Integer flag;

    
    @Column(name = "Record_status")
    private Integer recordStatus;

    
    @Column(name = "periodic_response_upload_date")
    private Timestamp periodicResponseUploadDate;

    
    @Column(name = "decline_reason", length = 255)
    private String declineReason;

 
    @Column(name = "updateBy_checker", length = 255)
    private String updateByChecker;


    @Column(name = "updateBy_maker", length = 255)
    private String updateByMaker;

    @Column(name = "ckyc_datacol1", length = 100)
    private String ckycDataCol1;

   
    @Column(name = "ckyc_datacol2", length = 100)
    private String ckycDataCol2;

    @Transient
    @Column(name = "ckyc_to_cbs_flag", length = 100)
    private String ckycToCbsFlag;

    @Transient
    @Column(name = "ckyc_datacol4", length = 100)
    private String ckycDataCol4;

    @Transient
    @Column(name = "ckyc_datacol5", length = 100)
    private String ckycDataCol5;

    @Transient
    @Column(name = "ckyc_datacol6", length = 100)
    private String ckycDataCol6;

    
    @Column(name = "CreateDt")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
    private Date createDate;

    
    @Column(name = "InsertDt")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
    private Date insertDate;

    
    @Column(name = "AmendDt")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
    private Timestamp amendDate;

    
    @Column(name = "linked_customer", length = 100)
    private String linkedCustomer;

    
    @Column(name = "GCreatedt")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "UTC")
    private Date gCreateDate;

    @Transient
    @Column(name = "DATEADD", length = 45)
    private String dateAdd;

    @Transient
    @Column(name = "DELETED", length = 45)
    private String deleted;

    @Transient
    @Column(name = "is_Deleted", length = 45)
    private String isDeleted;

    @Transient
    @Column(name = "Attachment_details_Customer_id", length = 45)
    private String attachmentDetailsCustomerId;

    @Transient
    @Column(name = "legal_type", length = 2)
    private String legalType;

    @Transient
    @Column(name = "relSeq")
    private Integer relSeq;

    @Transient
    @Column(name = "primaryId", length = 20)
    private String primaryId;

    @Transient
    @Column(name = "ckyc_datacol", length = 45)
    private String ckycDataCol;

    @Transient
    @Column(name = "legalEntity", length = 45)
    private String legalEntity;

    
    @Column(name = "response_one_time")
    private Timestamp responseOneTime;

    @Transient
    @Column(name = "ckyc_datacol3", length = 100)
    private String ckycDataCol3;

    @Transient
    @Column(name = "Ckyc_Update", length = 45)
    private String ckycUpdate;

    @Transient
    @Column(name = "CKYC_Update_Flag", length = 2)
    private String ckycUpdateFlag;

    @Transient
    @Column(name = "digital_kyc_flag", length = 5)
    private String digitalKycFlag;

    @Transient
    @Column(name = "updated_at")
    private Timestamp updatedAt;

    @Transient
	private String branchIdFallback; // Optional field for non-integer inputs

    
    @Transient
    @Column(name = "SMS_Sent", length = 45)
    private String smsSent;

    @Transient
    @Column(name = "Email_Send", length = 45)
    private String emailSend;

    // Getters and Setters for all fields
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

		public Integer getStatus() {
			return status;
		}

		public void setStatus(Integer status) {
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

		public Integer getRecordType() {
			return recordType;
		}

		public void setRecordType(Integer recordType) {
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

		public String getCkycDataCol1() {
			return ckycDataCol1;
		}

		public void setCkycDataCol1(String ckycDataCol1) {
			this.ckycDataCol1 = ckycDataCol1;
		}

		public String getCkycDataCol2() {
			return ckycDataCol2;
		}

		public void setCkycDataCol2(String ckycDataCol2) {
			this.ckycDataCol2 = ckycDataCol2;
		}

		public String getCkycToCbsFlag() {
			return ckycToCbsFlag;
		}

		public void setCkycToCbsFlag(String ckycToCbsFlag) {
			this.ckycToCbsFlag = ckycToCbsFlag;
		}

		public String getCkycDataCol4() {
			return ckycDataCol4;
		}

		public void setCkycDataCol4(String ckycDataCol4) {
			this.ckycDataCol4 = ckycDataCol4;
		}

		public String getCkycDataCol5() {
			return ckycDataCol5;
		}

		public void setCkycDataCol5(String ckycDataCol5) {
			this.ckycDataCol5 = ckycDataCol5;
		}

		public String getCkycDataCol6() {
			return ckycDataCol6;
		}

		public void setCkycDataCol6(String ckycDataCol6) {
			this.ckycDataCol6 = ckycDataCol6;
		}

		public Date getCreateDate() {
			return createDate;
		}

		public void setCreateDate(Date createDate) {
			this.createDate = createDate;
		}

		public Date getInsertDate() {
			return insertDate;
		}

		public void setInsertDate(Date insertDate) {
			this.insertDate = insertDate;
		}

		public Timestamp getAmendDate() {
			return amendDate;
		}

		public void setAmendDate(Timestamp amendDate) {
			this.amendDate = amendDate;
		}

		public String getLinkedCustomer() {
			return linkedCustomer;
		}

		public void setLinkedCustomer(String linkedCustomer) {
			this.linkedCustomer = linkedCustomer;
		}

		public Date getgCreateDate() {
			return gCreateDate;
		}

		public void setgCreateDate(Date gCreateDate) {
			this.gCreateDate = gCreateDate;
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

		public String getCkycDataCol() {
			return ckycDataCol;
		}

		public void setCkycDataCol(String ckycDataCol) {
			this.ckycDataCol = ckycDataCol;
		}

		public String getLegalEntity() {
			return legalEntity;
		}

		public void setLegalEntity(String legalEntity) {
			this.legalEntity = legalEntity;
		}

		public Timestamp getResponseOneTime() {
			return responseOneTime;
		}

		public void setResponseOneTime(Timestamp responseOneTime) {
			this.responseOneTime = responseOneTime;
		}

		public String getCkycDataCol3() {
			return ckycDataCol3;
		}

		public void setCkycDataCol3(String ckycDataCol3) {
			this.ckycDataCol3 = ckycDataCol3;
		}

		public String getCkycUpdate() {
			return ckycUpdate;
		}

		public void setCkycUpdate(String ckycUpdate) {
			this.ckycUpdate = ckycUpdate;
		}

		public String getCkycUpdateFlag() {
			return ckycUpdateFlag;
		}

		public void setCkycUpdateFlag(String ckycUpdateFlag) {
			this.ckycUpdateFlag = ckycUpdateFlag;
		}

		public String getDigitalKycFlag() {
			return digitalKycFlag;
		}

		public void setDigitalKycFlag(String digitalKycFlag) {
			this.digitalKycFlag = digitalKycFlag;
		}

		public Timestamp getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(Timestamp updatedAt) {
			this.updatedAt = updatedAt;
		}

		public String getSmsSent() {
			return smsSent;
		}

		public void setSmsSent(String smsSent) {
			this.smsSent = smsSent;
		}

		public String getEmailSend() {
			return emailSend;
		}

		public void setEmailSend(String emailSend) {
			this.emailSend = emailSend;
		}

		public CKYC_Customer() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
	    
}
