package com.kyc.model;
import java.util.Date;
public class CKYC_VerifierDetailslegal
{
    private String kYC_Verification_Date;
    private String kYC_Verifier_Name;
    private String kYC_Verifier_Designation;
    private String kYC_Verification_Branch;
    private String kYC_Verification_EMP_code;
    public CKYC_VerifierDetailslegal(String kyc_verification_date, String kYC_Verifier_Name, String kYC_Verifier_Designation, String kYC_Verification_Branch, String kYC_Verification_EMP_code)
    {
        this.kYC_Verification_Date = kyc_verification_date;
        this.kYC_Verifier_Name = kYC_Verifier_Name;
        this.kYC_Verifier_Designation = kYC_Verifier_Designation;
        this.kYC_Verification_Branch = kYC_Verification_Branch;
        this.kYC_Verification_EMP_code = kYC_Verification_EMP_code;
    }
    public String getKyc_verification_date()
    {
        return this.kYC_Verification_Date;
    }
    public void setKyc_verification_date(String kyc_verification_date)
    {
        this.kYC_Verification_Date = this.kYC_Verification_Date;
    }
    public String getkYC_Verifier_Name()
    {
        return this.kYC_Verifier_Name;
    }
    public void setkYC_Verifier_Name(String kYC_Verifier_Name)
    {
        this.kYC_Verifier_Name = kYC_Verifier_Name;
    }
    public String getkYC_Verifier_Designation()
    {
        return this.kYC_Verifier_Designation;
    }
    public void setkYC_Verifier_Designation(String kYC_Verifier_Designation)
    {
        this.kYC_Verifier_Designation = kYC_Verifier_Designation;
    }
    public String getkYC_Verification_Branch()
    {
        return this.kYC_Verification_Branch;
    }
    public void setkYC_Verification_Branch(String kYC_Verification_Branch)
    {
        this.kYC_Verification_Branch = kYC_Verification_Branch;
    }
    public String getkYC_Verification_EMP_code()
    {
        return this.kYC_Verification_EMP_code;
    }
    public void setkYC_Verification_EMP_code(String kYC_Verification_EMP_code)
    {
        this.kYC_Verification_EMP_code = kYC_Verification_EMP_code;
    }
}