package com.kyc.Bankentity;
import jakarta.persistence.*;

@Entity
@Table(name = "ckyc_poa_mapping")
public class CkycPoaMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "cbs_id", length = 45, nullable = false)
    private String cbsId;

    @Column(name = "cbs_description", length = 200)
    private String cbsDescription;

    @Column(name = "ckyc_id", length = 45)
    private String ckycId;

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

    public String getCbsId() {
        return cbsId;
    }

    public void setCbsId(String cbsId) {
        this.cbsId = cbsId;
    }

    public String getCbsDescription() {
        return cbsDescription;
    }

    public void setCbsDescription(String cbsDescription) {
        this.cbsDescription = cbsDescription;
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

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    // Optional: Override toString, hashCode, equals methods

}
