package com.kyc.Bankentity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CKYC_poi_mapping_legal_entity")
public class CkycPoiMappingLegal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "cbs_code", length = 45, nullable = false)
    private String cbsCode;

    @Column(name = "cbs_description", length = 45)
    private String cbsDescription;

    @Column(name = "ckyc_code", length = 45)
    private String ckycCode;

    @Column(name = "ckyc_description", length = 500)
    private String ckycDescription;

    @Column(name = "document_type", length = 45)
    private String documentType;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    // Optional: Override toString, hashCode, equals methods

}