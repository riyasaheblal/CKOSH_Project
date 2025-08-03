package com.kyc.Bankentity;

import jakarta.persistence.*;

@Entity
@Table(name = "ckyc_records_status")
public class CKYCRecordsStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "status_id", nullable = false)
    private Integer statusId;

    @Column(name = "status_name", length = 30)
    private String statusName;

    @Column(name = "status_description", length = 45)
    private String statusDescription;

    // Getters and Setters

    public Integer getStatusId() {
        return statusId;
    }

    public void setStatusId(Integer statusId) {
        this.statusId = statusId;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public String getStatusDescription() {
        return statusDescription;
    }

    public void setStatusDescription(String statusDescription) {
        this.statusDescription = statusDescription;
    }

    // Optional: Override toString, hashCode, and equals methods

    @Override
    public String toString() {
        return "CKYCRecordsStatus{" +
                "statusId=" + statusId +
                ", statusName='" + statusName + '\'' +
                ", statusDescription='" + statusDescription + '\'' +
                '}';
    }
}
