package com.kyc.model;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
public class CKYC_Customer_OtherDetails {

    private String placeOfDeclaration;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS")
    private Date dateOfDeclaration;
    public CKYC_Customer_OtherDetails(String placeOfDeclaration, Date dateOfDeclaration)
    {
        this.placeOfDeclaration = placeOfDeclaration;
        this.dateOfDeclaration = dateOfDeclaration;
    }
    public String getPlaceOfDeclaration()
    {
        return this.placeOfDeclaration;
    }
    public void setPlaceOfDeclaration(String placeOfDeclaration)
    {
        this.placeOfDeclaration = placeOfDeclaration;
    }
    public Date getDateOfDeclaration()
    {
        return this.dateOfDeclaration;
    }
    public void setDateOfDeclarationl(Date dateOfDeclaration)
    {
        this.dateOfDeclaration = dateOfDeclaration;
    }
    public boolean equals(Object o)
    {
        if (o != null && o.getClass() == getClass())
        {
            CKYC_Customer_OtherDetails object = (CKYC_Customer_OtherDetails)o;
            return this.placeOfDeclaration.equals(object.dateOfDeclaration);
        } 
        return false;
    }
}
