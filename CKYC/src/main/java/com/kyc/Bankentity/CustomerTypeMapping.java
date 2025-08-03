package com.kyc.Bankentity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_type_mapping")
public class CustomerTypeMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "ckyc_id", length = 45)
    private String ckycId;

    @Column(name = "ckyc_description", length = 45)
    private String ckycDescription;

    @Column(name = "cbs_code", length = 45)
    private String cbsCode;

    @Column(name = "cbs_description", length = 45)
    private String cbsDescription;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCkycId() {
        return ckycId;
    }

    public void setCkycId(String ckycId) {
        this.ckycId = ckycId;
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

    // Optional: Override toString, hashCode, equals methods

}
