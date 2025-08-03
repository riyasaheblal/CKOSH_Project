package com.kyc.model;


import java.sql.Timestamp;
import jakarta.persistence.*;

@Entity
@Table(name = "Attachment_details_legal")
public class AttachmentDetailsLegal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAttachment_details")
    private int idAttachmentDetails;

    @Column(name = "Attachment_details_Customer_id")
    private String customerId;

    @Column(name = "Attachment_details_File_name")
    private String fileName;

    @Column(name = "Attachment_details_Type")
    private String attachmentType;

    @Column(name = "Attachment_detail_Uploader")
    private String uploader;

    @Column(name = "Attachment_details_Error_Flag")
    private String errorFlag;

    @Column(name = "Attachment_details_Doc_Type_Id")
    private String docTypeId;

    @Column(name = "logged_date")
    private Timestamp loggedDate;

    @Column(name = "Attachment_detailscol")
    private String attachmentDetailscol;

    @Column(name = "Attachment_detailscol1")
    private String attachmentDetailscol1;

    @Column(name = "Attachment_detailscol2")
    private String attachmentDetailscol2;

    @Column(name = "Attachment_detailscol3")
    private String attachmentDetailscol3;

    @Column(name = "Attachment_detailscol4")
    private String attachmentDetailscol4;

    @Column(name = "Attachment_detailscol5")
    private String attachmentDetailscol5;

    @Transient
    @Column(name = "customer_id")
    private String customerIdAlt;  // Renamed to avoid conflict with customerId field

    // Getters and Setters

    public int getIdAttachmentDetails() {
        return idAttachmentDetails;
    }

    public void setIdAttachmentDetails(int idAttachmentDetails) {
        this.idAttachmentDetails = idAttachmentDetails;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getAttachmentType() {
        return attachmentType;
    }

    public void setAttachmentType(String attachmentType) {
        this.attachmentType = attachmentType;
    }

    public String getUploader() {
        return uploader;
    }

    public void setUploader(String uploader) {
        this.uploader = uploader;
    }

    public String getErrorFlag() {
        return errorFlag;
    }

    public void setErrorFlag(String errorFlag) {
        this.errorFlag = errorFlag;
    }

    public String getDocTypeId() {
        return docTypeId;
    }

    public void setDocTypeId(String docTypeId) {
        this.docTypeId = docTypeId;
    }

    public Timestamp getLoggedDate() {
        return loggedDate;
    }

    public void setLoggedDate(Timestamp loggedDate) {
        this.loggedDate = loggedDate;
    }

    public String getAttachmentDetailscol() {
        return attachmentDetailscol;
    }

    public void setAttachmentDetailscol(String attachmentDetailscol) {
        this.attachmentDetailscol = attachmentDetailscol;
    }

    public String getAttachmentDetailscol1() {
        return attachmentDetailscol1;
    }

    public void setAttachmentDetailscol1(String attachmentDetailscol1) {
        this.attachmentDetailscol1 = attachmentDetailscol1;
    }

    public String getAttachmentDetailscol2() {
        return attachmentDetailscol2;
    }

    public void setAttachmentDetailscol2(String attachmentDetailscol2) {
        this.attachmentDetailscol2 = attachmentDetailscol2;
    }

    public String getAttachmentDetailscol3() {
        return attachmentDetailscol3;
    }

    public void setAttachmentDetailscol3(String attachmentDetailscol3) {
        this.attachmentDetailscol3 = attachmentDetailscol3;
    }

    public String getAttachmentDetailscol4() {
        return attachmentDetailscol4;
    }

    public void setAttachmentDetailscol4(String attachmentDetailscol4) {
        this.attachmentDetailscol4 = attachmentDetailscol4;
    }

    public String getAttachmentDetailscol5() {
        return attachmentDetailscol5;
    }

    public void setAttachmentDetailscol5(String attachmentDetailscol5) {
        this.attachmentDetailscol5 = attachmentDetailscol5;
    }

    public String getCustomerIdAlt() {
        return customerIdAlt;
    }

    public void setCustomerIdAlt(String customerIdAlt) {
        this.customerIdAlt = customerIdAlt;
    }
    
    
 
	public AttachmentDetailsLegal() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AttachmentDetailsLegal(String customerId, String fileName, String attachmentType, String uploader,
			String docTypeId, Timestamp loggedDate) {
		super();
		this.customerId = customerId;
		this.fileName = fileName;
		this.attachmentType = attachmentType;
		this.uploader = uploader;
		this.docTypeId = docTypeId;
		this.loggedDate = loggedDate;
	}
    
    
}

