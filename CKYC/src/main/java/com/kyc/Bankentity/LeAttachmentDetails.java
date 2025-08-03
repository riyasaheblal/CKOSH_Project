	package com.kyc.Bankentity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "Attachment_details_legal")
public class LeAttachmentDetails {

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

    @Column(name = "logged_date", insertable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Timestamp loggedDate;

    @Column(name = "Attachment_detailscol", length = 100)
    private String attachmentDetailsCol;

    @Column(name = "Attachment_detailscol1", length = 100)
    private String attachmentDetailsCol1;

    @Column(name = "Attachment_detailscol2", length = 100)
    private String attachmentDetailsCol2;

    @Column(name = "Attachment_detailscol3", length = 100)
    private String attachmentDetailsCol3;

    @Column(name = "Attachment_detailscol4", length = 100)
    private String attachmentDetailsCol4;

    @Column(name = "Attachment_detailscol5", length = 100)
    private String attachmentDetailsCol5;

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

    public String getAttachmentDetailsCol() {
        return attachmentDetailsCol;
    }

    public void setAttachmentDetailsCol(String attachmentDetailsCol) {
        this.attachmentDetailsCol = attachmentDetailsCol;
    }

    public String getAttachmentDetailsCol1() {
        return attachmentDetailsCol1;
    }

    public void setAttachmentDetailsCol1(String attachmentDetailsCol1) {
        this.attachmentDetailsCol1 = attachmentDetailsCol1;
    }

    public String getAttachmentDetailsCol2() {
        return attachmentDetailsCol2;
    }

    public void setAttachmentDetailsCol2(String attachmentDetailsCol2) {
        this.attachmentDetailsCol2 = attachmentDetailsCol2;
    }

    public String getAttachmentDetailsCol3() {
        return attachmentDetailsCol3;
    }

    public void setAttachmentDetailsCol3(String attachmentDetailsCol3) {
        this.attachmentDetailsCol3 = attachmentDetailsCol3;
    }

    public String getAttachmentDetailsCol4() {
        return attachmentDetailsCol4;
    }

    public void setAttachmentDetailsCol4(String attachmentDetailsCol4) {
        this.attachmentDetailsCol4 = attachmentDetailsCol4;
    }

    public String getAttachmentDetailsCol5() {
        return attachmentDetailsCol5;
    }

    public void setAttachmentDetailsCol5(String attachmentDetailsCol5) {
        this.attachmentDetailsCol5 = attachmentDetailsCol5;
    }

	public LeAttachmentDetails(String attachmentDetailsCustomerId, String attachmentDetailsFileName,
			String attachmentDetailsType, String attachmentDetailUploader, String attachmentDetailsDocTypeId,
			Timestamp loggedDate) {
		super();
		this.attachmentDetailsCustomerId = attachmentDetailsCustomerId;
		this.attachmentDetailsFileName = attachmentDetailsFileName;
		this.attachmentDetailsType = attachmentDetailsType;
		this.attachmentDetailUploader = attachmentDetailUploader;
		this.attachmentDetailsDocTypeId = attachmentDetailsDocTypeId;
		this.loggedDate = loggedDate;
	}

	public LeAttachmentDetails() {
		super();
		// TODO Auto-generated constructor stub
	}

    

}
