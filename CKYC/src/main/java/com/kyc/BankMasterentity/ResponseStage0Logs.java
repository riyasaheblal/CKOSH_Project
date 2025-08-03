package com.kyc.BankMasterentity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Response_Stage0_Logs")
public class ResponseStage0Logs {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "Bank_Name", length = 45)
	private String bankName;

	@Column(name = "Institution_Code", columnDefinition = "LONGTEXT")
	private String institutionCode;

	@Column(name = "Batch_ID", columnDefinition = "LONGTEXT")
	private String batchId;

	@Column(name = "Response_Stage_0_File_Path", columnDefinition = "LONGTEXT")
	private String responseStage0FilePath;

	@Column(name = "Response_Stage_0_File_Name", columnDefinition = "LONGTEXT")
	private String responseStage0FileName;

	@Column(name = "Response_Stage_0_File_Content", columnDefinition = "LONGTEXT")
	private String responseStage0FileContent;

	@Column(name = "Response_Stage_0_Processed_Status", columnDefinition = "LONGTEXT")
	private String responseStage0ProcessedStatus;

	@Column(name = "Response_Stage_0_Processed_Date")
	private Timestamp responseStage0ProcessedDate;

	@Column(name = "Batch_Push_CKYC_Status", length = 45)
	private String batchPushCKYCStatus;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getInstitutionCode() {
		return institutionCode;
	}

	public void setInstitutionCode(String institutionCode) {
		this.institutionCode = institutionCode;
	}

	public String getBatchId() {
		return batchId;
	}

	public void setBatchId(String batchId) {
		this.batchId = batchId;
	}

	public String getResponseStage0FilePath() {
		return responseStage0FilePath;
	}

	public void setResponseStage0FilePath(String responseStage0FilePath) {
		this.responseStage0FilePath = responseStage0FilePath;
	}

	public String getResponseStage0FileName() {
		return responseStage0FileName;
	}

	public void setResponseStage0FileName(String responseStage0FileName) {
		this.responseStage0FileName = responseStage0FileName;
	}

	public String getResponseStage0FileContent() {
		return responseStage0FileContent;
	}

	public void setResponseStage0FileContent(String responseStage0FileContent) {
		this.responseStage0FileContent = responseStage0FileContent;
	}

	public String getResponseStage0ProcessedStatus() {
		return responseStage0ProcessedStatus;
	}

	public void setResponseStage0ProcessedStatus(String responseStage0ProcessedStatus) {
		this.responseStage0ProcessedStatus = responseStage0ProcessedStatus;
	}

	public Timestamp getResponseStage0ProcessedDate() {
		return responseStage0ProcessedDate;
	}

	public void setResponseStage0ProcessedDate(Timestamp responseStage0ProcessedDate) {
		this.responseStage0ProcessedDate = responseStage0ProcessedDate;
	}

	public String getBatchPushCKYCStatus() {
		return batchPushCKYCStatus;
	}

	public void setBatchPushCKYCStatus(String batchPushCKYCStatus) {
		this.batchPushCKYCStatus = batchPushCKYCStatus;
	}

}
