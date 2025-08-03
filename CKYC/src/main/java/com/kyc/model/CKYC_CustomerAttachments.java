package com.kyc.model;

import java.sql.Timestamp;
public class CKYC_CustomerAttachments
{
    private String id;
    private String customerId;
    private String fileName;
    private String attachmentType;
    private String uploadedBy;
    private String errorFlag;
    private String attachmentdetailsDocTypeId;
    private Timestamp logTime;
    public CKYC_CustomerAttachments()
    {}
    public CKYC_CustomerAttachments(String id, String customer_id, String file_name, String attachmentType, String uploadedBy, String errorFlag, Timestamp logTime)
    {
        this.id = id;
        this.customerId = customer_id;
        this.fileName = fileName;
        this.attachmentType = attachmentType;
        this.uploadedBy = uploadedBy;
        this.errorFlag = errorFlag;
        this.logTime = logTime;
    }
    public String getId()
    {
        return this.id;
    }
    public void setId(String id)
    {
        this.id = id;
    }
    public String getCustomerId()
    {
        return this.customerId;
    }
    public void setCustomer_id(String customerId)
    {
        this.customerId = customerId;
    }
    public String getFileName()
    {
        return this.fileName;
    }
    public void setFile_name(String file_name)
    {
        this.fileName = file_name;
    }
    public String getAttachmentType()
    {
        return this.attachmentType;
    }
    public void setAttachmentType(String attachmentType)
    {
        this.attachmentType = attachmentType;
    }
    public String getUploadedBy()
    {
        return this.uploadedBy;
    }
    public void setUploadedBy(String uploadedBy)
    {
        this.uploadedBy = uploadedBy;
    }
    public String getErrorFlag()
    {
        return this.errorFlag;
    }
    public void setErrorFlag(String errorFlag)
    {
        this.errorFlag = errorFlag;
    }
    public Timestamp getLogTime()
    {
        return this.logTime;
    }
    public void setLogTime(Timestamp logTime)
    {
        this.logTime = logTime;
    }
    public String getAttachmentdetailsDocTypeId()
    {
        return this.attachmentdetailsDocTypeId;
    }
    public void setAttachmentdetailsDocTypeId(String attachmentdetailsDocTypeId)
    {
        this.attachmentdetailsDocTypeId = attachmentdetailsDocTypeId;
    }
}
