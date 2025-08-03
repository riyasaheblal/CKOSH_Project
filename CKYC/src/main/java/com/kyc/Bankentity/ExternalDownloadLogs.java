package com.kyc.Bankentity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.sql.Timestamp;
@Entity
@Table(name = "ExternalDownloadLogs")
public class ExternalDownloadLogs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "ckycNumber", length = 255)
    private String ckycNumber;

    @Column(name = "timestamp")
    private Timestamp timestamp;

    @Column(name = "downloadResult", length = 255)
    private String downloadResult;

    @Column(name = "downloadedBy", length = 255)
    private String downloadedBy;

    @Column(name = "idDetailsSubmitted", length = 255)
    private String idDetailsSubmitted;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCkycNumber() {
        return ckycNumber;
    }

    public void setCkycNumber(String ckycNumber) {
        this.ckycNumber = ckycNumber;
    }

   

    public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public String getDownloadResult() {
        return downloadResult;
    }

    public void setDownloadResult(String downloadResult) {
        this.downloadResult = downloadResult;
    }

    public String getDownloadedBy() {
        return downloadedBy;
    }

    public void setDownloadedBy(String downloadedBy) {
        this.downloadedBy = downloadedBy;
    }

    public String getIdDetailsSubmitted() {
        return idDetailsSubmitted;
    }

    public void setIdDetailsSubmitted(String idDetailsSubmitted) {
        this.idDetailsSubmitted = idDetailsSubmitted;
    }

	public ExternalDownloadLogs(String ckycNumber, Timestamp timestamp, String downloadResult, String downloadedBy) {
		super();
		this.ckycNumber = ckycNumber;
		this.timestamp = timestamp;
		this.downloadResult = downloadResult;
		this.downloadedBy = downloadedBy;
	}

	
    
}
