package com.kyc.Bankentity;
public class CkycDataProjectionClass
{
    private Integer branchId;
    private String legalType;
    public CkycDataProjectionClass (Integer branchId, String legalType)
    {
        this.branchId = branchId;
        this.legalType = legalType;
    }
    public Integer getBranchId()
    {
        return branchId;
    }
    public void setBranchId (Integer branchId)
    {
        this.branchId = branchId;
    }
    public String getLegalType()
    {
        return legalType;
    }
    public void setLegalType (String legalType)
    {
        this.legalType = legalType;
    }
}