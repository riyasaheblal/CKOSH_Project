package com.kyc.Bankentity;

import jakarta.persistence.*;

@Entity
@Table(name = "constitution_mapping")
public class ConstitutionMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "ckyc_code", length = 45)
    private String ckycCode;

    @Column(name = "ckyc_description", length = 45)
    private String ckycDescription;

    @Column(name = "cbs_code", length = 45)
    private String cbsCode;

    @Column(name = "cbs_description", length = 45)
    private String cbsDescription;

    // Constructors
    public ConstitutionMapping() {}

    public ConstitutionMapping(String ckycCode, String ckycDescription, String cbsCode, String cbsDescription) {
        this.ckycCode = ckycCode;
        this.ckycDescription = ckycDescription;
        this.cbsCode = cbsCode;
        this.cbsDescription = cbsDescription;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCkycCode() {
        return ckycCode;
    }

    public void setCkycCode(String ckycCode) {
        this.ckycCode = ckycCode;
    }

    public String getCkycDescription() {
        return ckycDescription;
    }

    public void setCkycDescription(String ckycDescription) {
        this.ckycDescription = ckycDescription;
    }

    public String getCbsCode() {
        return cbsCode;
    }

    public void setCbsCode(String cbsCode) {
        this.cbsCode = cbsCode;
    }

    public String getCbsDescription() {
        return cbsDescription;
    }

    public void setCbsDescription(String cbsDescription) {
        this.cbsDescription = cbsDescription;
    }

    @Override
    public String toString() {
        return "ConstitutionMapping{" +
               "id=" + id +
               ", ckycCode='" + ckycCode + '\'' +
               ", ckycDescription='" + ckycDescription + '\'' +
               ", cbsCode='" + cbsCode + '\'' +
               ", cbsDescription='" + cbsDescription + '\'' +
               '}';
    }
}

