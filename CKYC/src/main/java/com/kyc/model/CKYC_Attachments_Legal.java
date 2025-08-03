package com.kyc.model;

import java.sql.Timestamp;

public class CKYC_Attachments_Legal {
    private String id;
    private String customer_id;
    private String file_name;
    private String attachmentType;
    private String uploadedBy;
    private String errorFlag;
    private String Attachment_details_Doc_Type_Id;
    private Timestamp logTime;

    public CKYC_Attachments_Legal() {
    }

    public CKYC_Attachments_Legal(String id, String customer_id, String file_name, String attachmentType, String uploadedBy, String errorFlag, Timestamp logTime) {
        this.id = id;
        this.customer_id = customer_id;
        this.file_name = file_name;
        this.attachmentType = attachmentType;
        this.uploadedBy = uploadedBy;
        this.errorFlag = errorFlag;
        this.logTime = logTime;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomer_id() {
        return this.customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    public String getFile_name() {
        return this.file_name;
    }

    public void setFile_name(String file_name) {
        this.file_name = file_name;
    }

    public String getAttachmentType() {
        return this.attachmentType;
    }

    public void setAttachmentType(String attachmentType) {
        this.attachmentType = attachmentType;
    }

    public String getUploadedBy() {
        return this.uploadedBy;
    }

    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public String getErrorFlag() {
        return this.errorFlag;
    }

    public void setErrorFlag(String errorFlag) {
        this.errorFlag = errorFlag;
    }

    public Timestamp getLogTime() {
        return this.logTime;
    }

    public void setLogTime(Timestamp logTime) {
        this.logTime = logTime;
    }

    public String getAttachment_details_Doc_Type_Id() {
        return this.Attachment_details_Doc_Type_Id;
    }

    public void setAttachment_details_Doc_Type_Id(String Attachment_details_Doc_Type_Id) {
        this.Attachment_details_Doc_Type_Id = Attachment_details_Doc_Type_Id;
    }
}

