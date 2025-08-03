package com.kyc.Bankentity;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "ResponseUploadlogs")
public class ResponseUploadlogs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "responsefilename", length = 200)
    private String responseFileName;

    @Column(name = "upload_date")
    private Timestamp uploadDate;

    @Column(name = "uploadedby", length = 100)
    private String uploadedBy;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getResponseFileName() {
        return responseFileName;
    }

    public void setResponseFileName(String responseFileName) {
        this.responseFileName = responseFileName;
    }

   
    public Timestamp getUploadDate() {
		return uploadDate;
	}

	public void setUploadDate(Timestamp uploadDate) {
		this.uploadDate = uploadDate;
	}

	public String getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    
    
    public ResponseUploadlogs() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ResponseUploadlogs( String responseFileName, Timestamp t, String uploadedBy) {
		super();
		
		this.responseFileName = responseFileName;
		this.uploadDate = t;
		this.uploadedBy = uploadedBy;
	}

	// Optional: Override toString, hashCode, and equals methods

    @Override
    public String toString() {
        return "ResponseUploadlogs{" +
                "id=" + id +
                ", responseFileName='" + responseFileName + '\'' +
                ", uploadDate=" + uploadDate +
                ", uploadedBy='" + uploadedBy + '\'' +
                '}';
    }
}

