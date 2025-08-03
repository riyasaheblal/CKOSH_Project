package com.kyc.Bankentity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "FI_Recon_Reports")
public class FIReconReports {
	
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name = "Institution_Code", length = 45)
    private String institutionCode;

    @Lob
    @Column(name = "FI_Recon_Reports_File_Path")
    private String filePath;

    @Lob
    @Column(name = "FI_Recon_Reports_File_Name")
    private String fileName;

    @Column(name = "FI_Recon_Reports_Date")
    @Temporal(TemporalType.DATE)
    private Date reconDate;

    @Column(name = "Reports_Upload_Date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date uploadDate;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getInstitutionCode() {
		return institutionCode;
	}

	public void setInstitutionCode(String institutionCode) {
		this.institutionCode = institutionCode;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public Date getReconDate() {
		return reconDate;
	}

	public void setReconDate(Date reconDate) {
		this.reconDate = reconDate;
	}

	public Date getUploadDate() {
		return uploadDate;
	}

	public void setUploadDate(Date uploadDate) {
		this.uploadDate = uploadDate;
	}
    
    

}
