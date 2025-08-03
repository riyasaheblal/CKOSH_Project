package com.kyc.model;

public class LegalEntityName
{
    private String legalentitytype;
    private String legalentityname;
    public LegalEntityName(String legalentitytype, String legalentityname)
    {
        this.legalentitytype = legalentitytype;
        this.legalentityname = legalentityname;
    }
    public String getLegalentitytype()
    {
        return this.legalentitytype;
    }
    public void setLegalentitytype(String legalentitytype)
    {
        this.legalentitytype = legalentitytype;
    }
    public String getLegalentityname()
    {
        return this.legalentityname;
    }
    public void setLegalentityname(String legalentityname)
    {
        this.legalentityname = legalentityname;
    }
	public LegalEntityName() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
    
}
