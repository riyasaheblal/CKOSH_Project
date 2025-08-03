package com.kyc.Bankentity;

import jakarta.persistence.*;

@Entity
@Table(name = "LegalEntityDocumentType")
public class LegalEntityDocumentType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "DocumentName", length = 200, nullable = false)
    private String documentName;

    @Column(name = "document_type", length = 80, nullable = false)
    private String documentType;

    @Column(name = "classification_type", nullable = false)
    private int classificationType;

    // Constructors
    public LegalEntityDocumentType() {}

    public LegalEntityDocumentType(String documentName, String documentType, int classificationType) {
        this.documentName = documentName;
        this.documentType = documentType;
        this.classificationType = classificationType;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public int getClassificationType() {
        return classificationType;
    }

    public void setClassificationType(int classificationType) {
        this.classificationType = classificationType;
    }
}

