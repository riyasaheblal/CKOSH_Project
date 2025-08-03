package com.kyc.Bankentity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_type_mapping_legal")
public class CustomerTypeMappingLegal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "cbs_code", length = 45)
    private String cbsCode;

    @Column(name = "cbs_description", length = 100)
    private String cbsDescription;

    @Column(name = "ckyc_code", length = 45)
    private String ckycCode;

    @Column(name = "ckyc_description", length = 100)
    private String ckycDescription;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
}

