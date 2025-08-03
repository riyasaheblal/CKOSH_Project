package com.kyc.BankMasterentity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Recent_Modification")
public class RecentModification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "change_description", length = 300)
    private String changeDescription;

    @Column(name = "user_role", length = 45)
    private String userRole;

    @Column(name = "flag", length = 45)
    private String flag;

    @Column(name = "date")
    private LocalDateTime date;

    @Column(name = "file_name", length = 50)
    private String fileName;

    @Column(name = "version_number", length = 100)
    private String versionNumber;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getChangeDescription() {
        return changeDescription;
    }

    public void setChangeDescription(String changeDescription) {
        this.changeDescription = changeDescription;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getVersionNumber() {
        return versionNumber;
    }

    public void setVersionNumber(String versionNumber) {
        this.versionNumber = versionNumber;
    }

    // Optional: Override toString, hashCode, and equals methods

    @Override
    public String toString() {
        return "RecentModification{" +
                "id=" + id +
                ", changeDescription='" + changeDescription + '\'' +
                ", userRole='" + userRole + '\'' +
                ", flag='" + flag + '\'' +
                ", date=" + date +
                ", fileName='" + fileName + '\'' +
                ", versionNumber='" + versionNumber + '\'' +
                '}';
    }
}
