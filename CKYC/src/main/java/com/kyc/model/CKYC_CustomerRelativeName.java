package com.kyc.model;

public class CKYC_CustomerRelativeName extends CKYC_CustomerFullName
{
    private String relation;
    public String getRelation()
    {
        return this.relation;
    }
    public void setRelation(String relation)
    {
        this.relation = relation;
    }
    public CKYC_CustomerRelativeName(String relation, String prefix, String firstName, String middleName, String lastName)
    {
        super(prefix, firstName, middleName, lastName);
        this.relation = relation;
    }
    public boolean equals(Object o)
    {
        if (o != null && o instanceof CKYC_CustomerRelativeName)
            return (super.equals(o) && this.relation == ((CKYC_CustomerRelativeName)o).relation);
        return false;
    }


}
