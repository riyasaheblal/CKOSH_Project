package com.kyc.model;


import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SFTP_Details")
public class SFTPDetails {

    @Id
    @Column(name = "institute_id", length = 255)
    private String instituteId;

    @Column(name = "username", length = 45)
    private String username;

    @Column(name = "password", length = 255)
    private String password;

    @Column(name = "timestamp")
    private Date timestamp;

    @Column(name = "email_id", length = 50)
    private String emailId;

    @Column(name = "expiry_date")
    private Date expiryDate;

    // Getters and Setters
    public String getInstituteId() {
        return instituteId;
    }

    public void setInstituteId(String instituteId) {
        this.instituteId = instituteId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }
}
