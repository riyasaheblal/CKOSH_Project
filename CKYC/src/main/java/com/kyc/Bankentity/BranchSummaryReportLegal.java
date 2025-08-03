package com.kyc.Bankentity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "BranchSummaryReport_Legal")
public class BranchSummaryReportLegal {

    @Id
    @Column(name = "Branch_id", nullable = false, length = 20)
    private String branchId;

    @Column(name = "Branch_Name", length = 45)
    private String branchName;

    @Column(name = "PendingNewRecords", length = 45)
    private String pendingNewRecords;

    @Column(name = "DeletedCIF", length = 45)
    private String deletedCif;

    @Column(name = "PendingforApproval", length = 45)
    private String pendingForApproval;

    @Column(name = "CKYCProcessing", length = 45)
    private String ckycProcessing;

    @Column(name = "BatchGenerated", length = 45)
    private String batchGenerated;

    @Column(name = "FailedRecord", length = 45)
    private String failedRecord;

    @Column(name = "CKYCNumberAssigned", length = 45)
    private String ckycNumberAssigned;

    @Column(name = "Awaiting_CKYCNumber", length = 255)
    private String awaitingCkycNumber;

    // Getters and Setters
    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getPendingNewRecords() {
        return pendingNewRecords;
    }

    public void setPendingNewRecords(String pendingNewRecords) {
        this.pendingNewRecords = pendingNewRecords;
    }

    public String getDeletedCif() {
        return deletedCif;
    }

    public void setDeletedCif(String deletedCif) {
        this.deletedCif = deletedCif;
    }

    public String getPendingForApproval() {
        return pendingForApproval;
    }

    public void setPendingForApproval(String pendingForApproval) {
        this.pendingForApproval = pendingForApproval;
    }

    public String getCkycProcessing() {
        return ckycProcessing;
    }

    public void setCkycProcessing(String ckycProcessing) {
        this.ckycProcessing = ckycProcessing;
    }

    public String getBatchGenerated() {
        return batchGenerated;
    }

    public void setBatchGenerated(String batchGenerated) {
        this.batchGenerated = batchGenerated;
    }

    public String getFailedRecord() {
        return failedRecord;
    }

    public void setFailedRecord(String failedRecord) {
        this.failedRecord = failedRecord;
    }

    public String getCkycNumberAssigned() {
        return ckycNumberAssigned;
    }

    public void setCkycNumberAssigned(String ckycNumberAssigned) {
        this.ckycNumberAssigned = ckycNumberAssigned;
    }

    public String getAwaitingCkycNumber() {
        return awaitingCkycNumber;
    }

    public void setAwaitingCkycNumber(String awaitingCkycNumber) {
        this.awaitingCkycNumber = awaitingCkycNumber;
    }
}

