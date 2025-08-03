package com.kyc.model;

import java.sql.Timestamp;
public class ProofOfAddress extends CKYC_CustomerAttachments{

    private String number;
    public ProofOfAddress(String number, String id, String customer_id, String file_name, String attachmentType, String uploadedBy, String errorFlag, Timestamp logTime)
    {
        super(id, customer_id, file_name, attachmentType, uploadedBy, errorFlag, logTime);
        this.number = number;
    }
    public ProofOfAddress()
    {}
    public String getNumber()
    {
        return this.number;
    }
    public void setNumber(String number)
    {
        this.number = number;
    }
    public boolean equals(Object o)
    {
        if (o != null && o.getClass() == getClass())
        {
            ProofOfAddress object = (ProofOfAddress)o;
            return this.number.equals(object.number);
        } 
        return false;
    }
}
