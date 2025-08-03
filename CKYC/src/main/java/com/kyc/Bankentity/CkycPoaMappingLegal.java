package com.kyc.Bankentity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ckyc_poa_mapping_legal_entity")
public class CkycPoaMappingLegal {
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

