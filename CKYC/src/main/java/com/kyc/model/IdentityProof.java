package com.kyc.model;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
public class IdentityProof
{
    private String type;
    private String number;
   // @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS")
    private String expiryDate;
    private String isIdentityProofSubmitted;
    public IdentityProof()
    {}
//    public IdentityProof(String type, String number, String expiryDate)
//    {
//        this.type = type;
//        this.number = number;
//        this.expiryDate = expiryDate;
//    }
    
    public IdentityProof(String type, String number, String isIdentityProofSubmitted) {
		super();
		this.type = type;
		this.number = number;
		this.isIdentityProofSubmitted = isIdentityProofSubmitted;
	}
	public IdentityProof(String expiryDate, String isIdentityProofSubmitted) {
		super();
		this.expiryDate = expiryDate;
		this.isIdentityProofSubmitted = isIdentityProofSubmitted;
	}
	public String getIsIdentityProofSubmitted()
    {
        return this.isIdentityProofSubmitted;
    }
    public void setIsIdentityProofSubmitted(String isIdentityProofSubmitted)
    {
        this.isIdentityProofSubmitted = isIdentityProofSubmitted;
    }
    public String getType()
    {
        return this.type;
    }
    public void setType(String type)
    {
        this.type = type;
    }
    public String getNumber()
    {
        return this.number;
    }
    public void setNumber(String number)
    {
        this.number = number;
    }
    public String getExpiryDate()
    {
        return this.expiryDate;
    }
    public void setExpiryDate(String expiryDate)
    {
        this.expiryDate = expiryDate;
    }
    public boolean equals(Object o)
    {
        if (o != null && o.getClass() == getClass())
        {
            IdentityProof object = (IdentityProof)o;
            return (this.type.equals(object.type) && this.number.equals(object.number) && this.expiryDate.equals(object.expiryDate) && this.isIdentityProofSubmitted.equals(object.isIdentityProofSubmitted));
        } 
        return false;
    }
}
