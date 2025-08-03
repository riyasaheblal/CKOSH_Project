package com.kyc.Bankentity;

import jakarta.persistence.*;

@Entity
@Table(name = "document_type")
public class DocumentType {

    @Id
    @Column(name = "document_id", nullable = false)
    private Integer documentId;

    @Column(name = "document_name", length = 80)
    private String documentName;

    @Column(name = "document_type", length = 80)
    private String documentType;

    @Column(name = "classification_type")
    private Integer classificationType;

    // Getters and Setters

    public Integer getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Integer documentId) {
        this.documentId = documentId;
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

    public Integer getClassificationType() {
        return classificationType;
    }

    public void setClassificationType(Integer classificationType) {
        this.classificationType = classificationType;
    }

    // Optional: Override toString, hashCode, equals methods

    @Override
    public String toString() {
        return "DocumentType{" +
                "documentId=" + documentId +
                ", documentName='" + documentName + '\'' +
                ", documentType='" + documentType + '\'' +
                ", classificationType=" + classificationType +
                '}';
    }
}
