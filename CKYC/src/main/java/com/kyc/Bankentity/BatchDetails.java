package com.kyc.Bankentity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Batch_Details")
public class BatchDetails {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "Batch_ID", length = 45)
	    private String batchId;

	    @Column(name = "institution_id", columnDefinition = "TEXT")
	    private String institutionId;

	    @Column(name = "record_type")
	    private Integer recordType;

	    @Column(name = "record_ids", columnDefinition = "TEXT")
	    private String recordIds;

	    @Column(name = "zip_file_name", columnDefinition = "TEXT")
	    private String zipFileName;

	    @Column(name = "status")
	    private Integer status;

	    @Column(name = "created_by", columnDefinition = "TEXT")
	    private String createdBy;

	    @Column(name = "created_at", columnDefinition = "TEXT")
	    private String createdAt;

	    @Column(name = "updated_at", columnDefinition = "TEXT")
	    private String updatedAt;

	    @Column(name = "deleted_at", columnDefinition = "TEXT")
	    private String deletedAt;

	    @Column(name = "operation_message", columnDefinition = "TEXT")
	    private String operationMessage;

	    @Column(name = "Batch_Detailscol", length = 100)
	    private String batchDetailscol;

	    @Column(name = "Batch_Detailscol1", length = 100)
	    private String batchDetailscol1;

	    @Column(name = "Batch_Detailscol2", length = 100)
	    private String batchDetailscol2;

	    @Column(name = "Batch_Detailscol3", length = 100)
	    private String batchDetailscol3;

	    @Column(name = "Batch_Detailscol4", length = 100)
	    private String batchDetailscol4;

	    @Column(name = "Batch_Detailscol5", length = 100)
	    private String batchDetailscol5;

	    @Column(name = "batch_pushed_to_ckycindia", length = 5)
	    private String batchPushedToCkycIndia;

	    @Column(name = "batch_pushed_to_web", length = 5)
	    private String batchPushedToWeb;

	    @Column(name = "response_stage_1_uploaded_flag", length = 45)
	    private String responseStage1UploadedFlag;

	    @Column(name = "batch_type_flag", length = 2)
	    private String batchTypeFlag;

	    @Column(name = "Batch_Date_Update_By", length = 255)
	    private String batchDateUpdateBy;
	    

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getBatchId() {
			return batchId;
		}

		public void setBatchId(String batchId) {
			this.batchId = batchId;
		}

		public String getInstitutionId() {
			return institutionId;
		}

		public void setInstitutionId(String institutionId) {
			this.institutionId = institutionId;
		}

		public Integer getRecordType() {
			return recordType;
		}

		public void setRecordType(Integer recordType) {
			this.recordType = recordType;
		}

		public String getRecordIds() {
			return recordIds;
		}

		public void setRecordIds(String recordIds) {
			this.recordIds = recordIds;
		}

		public String getZipFileName() {
			return zipFileName;
		}

		public void setZipFileName(String zipFileName) {
			this.zipFileName = zipFileName;
		}

		public Integer getStatus() {
			return status;
		}

		public void setStatus(Integer status) {
			this.status = status;
		}

		public String getCreatedBy() {
			return createdBy;
		}

		public void setCreatedBy(String createdBy) {
			this.createdBy = createdBy;
		}

		public String getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(String createdAt) {
			this.createdAt = createdAt;
		}

		public String getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(String updatedAt) {
			this.updatedAt = updatedAt;
		}

		public String getDeletedAt() {
			return deletedAt;
		}

		public void setDeletedAt(String deletedAt) {
			this.deletedAt = deletedAt;
		}

		public String getOperationMessage() {
			return operationMessage;
		}

		public void setOperationMessage(String operationMessage) {
			this.operationMessage = operationMessage;
		}

		public String getBatchDetailscol() {
			return batchDetailscol;
		}

		public void setBatchDetailscol(String batchDetailscol) {
			this.batchDetailscol = batchDetailscol;
		}

		public String getBatchDetailscol1() {
			return batchDetailscol1;
		}

		public void setBatchDetailscol1(String batchDetailscol1) {
			this.batchDetailscol1 = batchDetailscol1;
		}

		public String getBatchDetailscol2() {
			return batchDetailscol2;
		}

		public void setBatchDetailscol2(String batchDetailscol2) {
			this.batchDetailscol2 = batchDetailscol2;
		}

		public String getBatchDetailscol3() {
			return batchDetailscol3;
		}

		public void setBatchDetailscol3(String batchDetailscol3) {
			this.batchDetailscol3 = batchDetailscol3;
		}

		public String getBatchDetailscol4() {
			return batchDetailscol4;
		}

		public void setBatchDetailscol4(String batchDetailscol4) {
			this.batchDetailscol4 = batchDetailscol4;
		}

		public String getBatchDetailscol5() {
			return batchDetailscol5;
		}

		public void setBatchDetailscol5(String batchDetailscol5) {
			this.batchDetailscol5 = batchDetailscol5;
		}

		public String getBatchPushedToCkycIndia() {
			return batchPushedToCkycIndia;
		}

		public void setBatchPushedToCkycIndia(String batchPushedToCkycIndia) {
			this.batchPushedToCkycIndia = batchPushedToCkycIndia;
		}

		public String getBatchPushedToWeb() {
			return batchPushedToWeb;
		}

		public void setBatchPushedToWeb(String batchPushedToWeb) {
			this.batchPushedToWeb = batchPushedToWeb;
		}

		public String getResponseStage1UploadedFlag() {
			return responseStage1UploadedFlag;
		}

		public void setResponseStage1UploadedFlag(String responseStage1UploadedFlag) {
			this.responseStage1UploadedFlag = responseStage1UploadedFlag;
		}

		public String getBatchTypeFlag() {
			return batchTypeFlag;
		}

		public void setBatchTypeFlag(String batchTypeFlag) {
			this.batchTypeFlag = batchTypeFlag;
		}

		public String getBatchDateUpdateBy() {
			return batchDateUpdateBy;
		}

		public void setBatchDateUpdateBy(String batchDateUpdateBy) {
			this.batchDateUpdateBy = batchDateUpdateBy;
		}
	    
	    

}
