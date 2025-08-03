package com.kyc.Bankentity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "Attachment_MinorCust")
public class AttachmentMinorCust {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAttachment_details")
    private Integer idAttachmentDetails;

    @Column(name = "Attachment_details_Customer_id", length = 45)
    private String attachmentDetailsCustomerId;

    @Column(name = "Attachment_details_File_name", length = 255)
    private String attachmentDetailsFileName;

    @Column(name = "Attachment_details_Type", length = 45)
    private String attachmentDetailsType;

    @Column(name = "Attachment_detail_Uploader", length = 45)
    private String attachmentDetailUploader;

    @Column(name = "Attachment_details_Error_Flag", length = 45)
    private String attachmentDetailsErrorFlag;

    @Column(name = "Attachment_details_Doc_Type_Id", length = 300)
    private String attachmentDetailsDocTypeId;

    @Column(name = "logged_date", nullable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp loggedDate;

    // Getters and Setters

    public Integer getIdAttachmentDetails() {
        return idAttachmentDetails;
    }

    public void setIdAttachmentDetails(Integer idAttachmentDetails) {
        this.idAttachmentDetails = idAttachmentDetails;
    }

    public String getAttachmentDetailsCustomerId() {
        return attachmentDetailsCustomerId;
    }

    public void setAttachmentDetailsCustomerId(String attachmentDetailsCustomerId) {
        this.attachmentDetailsCustomerId = attachmentDetailsCustomerId;
    }

    public String getAttachmentDetailsFileName() {
        return attachmentDetailsFileName;
    }

    public void setAttachmentDetailsFileName(String attachmentDetailsFileName) {
        this.attachmentDetailsFileName = attachmentDetailsFileName;
    }

    public String getAttachmentDetailsType() {
        return attachmentDetailsType;
    }

    public void setAttachmentDetailsType(String attachmentDetailsType) {
        this.attachmentDetailsType = attachmentDetailsType;
    }

    public String getAttachmentDetailUploader() {
        return attachmentDetailUploader;
    }

    public void setAttachmentDetailUploader(String attachmentDetailUploader) {
        this.attachmentDetailUploader = attachmentDetailUploader;
    }

    public String getAttachmentDetailsErrorFlag() {
        return attachmentDetailsErrorFlag;
    }

    public void setAttachmentDetailsErrorFlag(String attachmentDetailsErrorFlag) {
        this.attachmentDetailsErrorFlag = attachmentDetailsErrorFlag;
    }

    public String getAttachmentDetailsDocTypeId() {
        return attachmentDetailsDocTypeId;
    }

    public void setAttachmentDetailsDocTypeId(String attachmentDetailsDocTypeId) {
        this.attachmentDetailsDocTypeId = attachmentDetailsDocTypeId;
    }

    public Timestamp getLoggedDate() {
        return loggedDate;
    }

    public void setLoggedDate(Timestamp loggedDate) {
        this.loggedDate = loggedDate;
    }

	public AttachmentMinorCust( String attachmentDetailsCustomerId,
			String attachmentDetailsFileName, String attachmentDetailsType, String attachmentDetailUploader,
			 String attachmentDetailsDocTypeId, Timestamp loggedDate) {
		super();
		
		this.attachmentDetailsCustomerId = attachmentDetailsCustomerId;
		this.attachmentDetailsFileName = attachmentDetailsFileName;
		this.attachmentDetailsType = attachmentDetailsType;
		this.attachmentDetailUploader = attachmentDetailUploader;
		this.attachmentDetailsDocTypeId = attachmentDetailsDocTypeId;
		this.loggedDate = loggedDate;
	}

	public AttachmentMinorCust() {
		
	}
    // Optional: Override toString, hashCode, equals methods

}
