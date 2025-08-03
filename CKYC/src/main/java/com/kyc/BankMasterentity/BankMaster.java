package com.kyc.BankMasterentity;

import jakarta.persistence.*;

@Entity
@Table(name = "Bank_Master")
public class BankMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idBank_Master")
    private Integer idBankMaster;

    @Column(name = "Bank_Master_DBConnection", length = 255)
    private String bankMasterDBConnection;

    @Column(name = "Bank_Master_Institution", length = 255)
    private String bankMasterInstitution;

    @Column(name = "Bank_Master_Name", length = 255)
    private String bankMasterName;

    @Column(name = "Bank_Master_Place", length = 255)
    private String bankMasterPlace;

    @Column(name = "Bank_Master_Short_Name", length = 255)
    private String bankMasterShortName;

    @Column(name = "Bank_Master_URL_Pattern", length = 255)
    private String bankMasterURLPattern;

    @Column(name = "Data_Read_Flag", length = 255)
    private String dataReadFlag;

    @Column(name = "SFTPFilePath", length = 255)
    private String sftpFilePath;

    @Column(name = "SFTPPassword", length = 255)
    private String sftpPassword;

    @Column(name = "SFTPResponse_Flag", length = 255)
    private String sftpResponseFlag;

    @Column(name = "SFTPUsername", length = 255)
    private String sftpUsername;

    @Column(name = "SFTP_Response", length = 255)
    private String sftpResponse;

    @Column(name = "data_path_upload", length = 255)
    private String dataPathUpload;

    @Column(name = "periodic_response_upload_flag", length = 255)
    private String periodicResponseUploadFlag;

    @Column(name = "response_stage_1_upload_flag", length = 255)
    private String responseStage1UploadFlag;

    @Column(name = "batch_creation_flag", length = 45)
    private String batchCreationFlag;

    @Column(name = "ckycnumber_to_cbs", length = 45)
    private String ckycNumberToCbs;

    @Column(name = "data_creation_flag", length = 45)
    private String dataCreationFlag;

    @Column(name = "data_path", length = 45)
    private String dataPath;

    @Column(name = "max_active_sessions", length = 45)
    private String maxActiveSessions;

    @Column(name = "Reports_flag", length = 45)
    private String reportsFlag;

    @Column(name = "legal_batch_creation_flag", length = 1)
    private String legalBatchCreationFlag;

    @Column(name = "PendencyReportFlag", length = 2)
    private String pendencyReportFlag;

    @Column(name = "digital_kyc_flag", length = 2)
    private String digitalKycFlag;

    @Column(name = "FailedReportFlag", length = 2)
    private String failedReportFlag;

    @Column(name = "legal_entity_kyc_flag", length = 1)
    private String legalEntityKycFlag;

    @Column(name = "IsBranchLoginExist", length = 1)
    private String isBranchLoginExist;

    @Column(name = "enable_consolidated_bank_report", length = 45)
    private String enableConsolidatedBankReport;

    @Column(name = "AutoDataUpload", length = 2)
    private String autoDataUpload;

    @Column(name = "LegalDataReadFlag", length = 45)
    private String legalDataReadFlag;

    @Column(name = "user_creation_multiplying_factor")
    private Integer userCreationMultiplyingFactor;

    @Column(name = "record_in_batches")
    private Integer recordInBatches;

    @Column(name = "ckyc_bulk_update_limit")
    private Integer ckycBulkUpdateLimit;

    @Column(name = "bulk_delete_limit")
    private Integer bulkDeleteLimit;

    @Column(name = "DISA_short_name", length = 45)
    private String disaShortName;

    @Column(name = "enableLegalModule", length = 2)
    private String enableLegalModule;

    @Column(name = "legal_datauploadpath", length = 255)
    private String legalDataUploadPath;

    @Column(name = "res0_auto_download", length = 1)
    private String res0AutoDownload;

    @Column(name = "ADV_flag", length = 45)
    private String advFlag;

    @Column(name = "legal_type", length = 255)
    private String legalType;

    @Column(name = "deletion_at_branch", length = 1)
    private String deletionAtBranch;

    @Column(name = "Update_KYC", length = 255)
    private String updateKYC;

    @Column(name = "ADV_Short_Name", length = 45)
    private String advShortName;

    @Column(name = "auto_zip_delete_batch", length = 45)
    private String autoZipDeleteBatch;

    @Column(name = "SMS_Functionality", length = 45)
    private String smsFunctionality;

    @Column(name = "batch_updation_flag", length = 45)
    private String batchUpdationFlag;

    @Column(name = "CKYC_CBS_CKYCNumber_Update", length = 45)
    private String ckycCbsCkycNumberUpdate;

    @Column(name = "Bank_Brand_Name", length = 45)
    private String bankBrandName;

    @Column(name = "noOfBatches_ValueFromTable", length = 45)
    private String noOfBatchesValueFromTable;

    @Column(name = "data_path_upload_temp", length = 100)
    private String dataPathUploadTemp;

    @Column(name = "noOfBatches_countFromTableFlag", length = 2)
    private String noOfBatchesCountFromTableFlag;

    @Column(name = "Email_KYC", length = 45)
    private String emailKYC;

    @Lob
    @Column(name = "Bank_Logo")
    private byte[] bankLogo;

    @Column(name = "Bank_Domain", length = 255)
    private String bankDomain;

    
    @Column(name = "PhysicalWebIP")
    private String  PhysicalWebIP;
    
    @Column(name = "Key_Password")
    private String Key_Password;
    
    @Column(name = "Alias")
    private String  Alias;
	
	
	  public BankMaster(String physicalWebIP, String key_Password, String alias) {
		super();
		PhysicalWebIP = physicalWebIP;
		Key_Password = key_Password;
		Alias = alias;
	}



public String getPhysicalWebIP() {
		return PhysicalWebIP;
	}

	public void setPhysicalWebIP(String physicalWebIP) {
		PhysicalWebIP = physicalWebIP;
	}

	public String getKey_Password() {
		return Key_Password;
	}

	public void setKey_Password(String key_Password) {
		Key_Password = key_Password;
	}

	public String getAlias() {
		return Alias;
	}

	public void setAlias(String alias) {
		Alias = alias;
	}

    
    // Getters and Setters

    public Integer getIdBankMaster() {
        return idBankMaster;
    }

    public void setIdBankMaster(Integer idBankMaster) {
        this.idBankMaster = idBankMaster;
    }

    public String getBankMasterDBConnection() {
        return bankMasterDBConnection;
    }

    public void setBankMasterDBConnection(String bankMasterDBConnection) {
        this.bankMasterDBConnection = bankMasterDBConnection;
    }

    public String getBankMasterInstitution() {
        return bankMasterInstitution;
    }

    public void setBankMasterInstitution(String bankMasterInstitution) {
        this.bankMasterInstitution = bankMasterInstitution;
    }

    public String getBankMasterName() {
        return bankMasterName;
    }

    public void setBankMasterName(String bankMasterName) {
        this.bankMasterName = bankMasterName;
    }

    public String getBankMasterPlace() {
        return bankMasterPlace;
    }

    public void setBankMasterPlace(String bankMasterPlace) {
        this.bankMasterPlace = bankMasterPlace;
    }

    public String getBankMasterShortName() {
        return bankMasterShortName;
    }

    public void setBankMasterShortName(String bankMasterShortName) {
        this.bankMasterShortName = bankMasterShortName;
    }

    public String getBankMasterURLPattern() {
        return bankMasterURLPattern;
    }

    public void setBankMasterURLPattern(String bankMasterURLPattern) {
        this.bankMasterURLPattern = bankMasterURLPattern;
    }

    public String getDataReadFlag() {
        return dataReadFlag;
    }

    public void setDataReadFlag(String dataReadFlag) {
        this.dataReadFlag = dataReadFlag;
    }

    public String getSftpFilePath() {
        return sftpFilePath;
    }

    public void setSftpFilePath(String sftpFilePath) {
        this.sftpFilePath = sftpFilePath;
    }

    public String getSftpPassword() {
        return sftpPassword;
    }

    public void setSftpPassword(String sftpPassword) {
        this.sftpPassword = sftpPassword;
    }

    public String getSftpResponseFlag() {
        return sftpResponseFlag;
    }

    public void setSftpResponseFlag(String sftpResponseFlag) {
        this.sftpResponseFlag = sftpResponseFlag;
    }

    public String getSftpUsername() {
        return sftpUsername;
    }

    public void setSftpUsername(String sftpUsername) {
        this.sftpUsername = sftpUsername;
    }

    public String getSftpResponse() {
        return sftpResponse;
    }

    public void setSftpResponse(String sftpResponse) {
        this.sftpResponse = sftpResponse;
    }

    public String getDataPathUpload() {
        return dataPathUpload;
    }

    public void setDataPathUpload(String dataPathUpload) {
        this.dataPathUpload = dataPathUpload;
    }

    public String getPeriodicResponseUploadFlag() {
        return periodicResponseUploadFlag;
    }

    public void setPeriodicResponseUploadFlag(String periodicResponseUploadFlag) {
        this.periodicResponseUploadFlag = periodicResponseUploadFlag;
    }

    public String getResponseStage1UploadFlag() {
        return responseStage1UploadFlag;
    }

    public void setResponseStage1UploadFlag(String responseStage1UploadFlag) {
        this.responseStage1UploadFlag = responseStage1UploadFlag;
    }

    public String getBatchCreationFlag() {
        return batchCreationFlag;
    }

    public void setBatchCreationFlag(String batchCreationFlag) {
        this.batchCreationFlag = batchCreationFlag;
    }

    public String getCkycNumberToCbs() {
        return ckycNumberToCbs;
    }

    public void setCkycNumberToCbs(String ckycNumberToCbs) {
        this.ckycNumberToCbs = ckycNumberToCbs;
    }

    public String getDataCreationFlag() {
        return dataCreationFlag;
    }

    public void setDataCreationFlag(String dataCreationFlag) {
        this.dataCreationFlag = dataCreationFlag;
    }

    public String getDataPath() {
        return dataPath;
    }

    public void setDataPath(String dataPath) {
        this.dataPath = dataPath;
    }

    public String getMaxActiveSessions() {
        return maxActiveSessions;
    }

    public void setMaxActiveSessions(String maxActiveSessions) {
        this.maxActiveSessions = maxActiveSessions;
    }

    public String getReportsFlag() {
        return reportsFlag;
    }

    public void setReportsFlag(String reportsFlag) {
        this.reportsFlag = reportsFlag;
    }

    public String getLegalBatchCreationFlag() {
        return legalBatchCreationFlag;
    }

    public void setLegalBatchCreationFlag(String legalBatchCreationFlag) {
        this.legalBatchCreationFlag = legalBatchCreationFlag;
    }

    public String getPendencyReportFlag() {
        return pendencyReportFlag;
    }

    public void setPendencyReportFlag(String pendencyReportFlag) {
        this.pendencyReportFlag = pendencyReportFlag;
    }

    public String getDigitalKycFlag() {
        return digitalKycFlag;
    }

    public void setDigitalKycFlag(String digitalKycFlag) {
        this.digitalKycFlag = digitalKycFlag;
    }

    public String getFailedReportFlag() {
        return failedReportFlag;
    }

    public void setFailedReportFlag(String failedReportFlag) {
        this.failedReportFlag = failedReportFlag;
    }

    public String getLegalEntityKycFlag() {
        return legalEntityKycFlag;
    }

    public void setLegalEntityKycFlag(String legalEntityKycFlag) {
        this.legalEntityKycFlag = legalEntityKycFlag;
    }

    public String getIsBranchLoginExist() {
        return isBranchLoginExist;
    }

    public void setIsBranchLoginExist(String isBranchLoginExist) {
        this.isBranchLoginExist = isBranchLoginExist;
    }

    public String getEnableConsolidatedBankReport() {
        return enableConsolidatedBankReport;
    }

    public void setEnableConsolidatedBankReport(String enableConsolidatedBankReport) {
        this.enableConsolidatedBankReport = enableConsolidatedBankReport;
    }

    public String getAutoDataUpload() {
        return autoDataUpload;
    }

    public void setAutoDataUpload(String autoDataUpload) {
        this.autoDataUpload = autoDataUpload;
    }

    public String getLegalDataReadFlag() {
        return legalDataReadFlag;
    }

    public void setLegalDataReadFlag(String legalDataReadFlag) {
        this.legalDataReadFlag = legalDataReadFlag;
    }

    public Integer getUserCreationMultiplyingFactor() {
        return userCreationMultiplyingFactor;
    }

    public void setUserCreationMultiplyingFactor(Integer userCreationMultiplyingFactor) {
        this.userCreationMultiplyingFactor = userCreationMultiplyingFactor;
    }

    public Integer getRecordInBatches() {
        return recordInBatches;
    }

    public void setRecordInBatches(Integer recordInBatches) {
        this.recordInBatches = recordInBatches;
    }

    public Integer getCkycBulkUpdateLimit() {
        return ckycBulkUpdateLimit;
    }

    public void setCkycBulkUpdateLimit(Integer ckycBulkUpdateLimit) {
        this.ckycBulkUpdateLimit = ckycBulkUpdateLimit;
    }

    public Integer getBulkDeleteLimit() {
        return bulkDeleteLimit;
    }

    public void setBulkDeleteLimit(Integer bulkDeleteLimit) {
        this.bulkDeleteLimit = bulkDeleteLimit;
    }

    public String getDisaShortName() {
        return disaShortName;
    }

    public void setDisaShortName(String disaShortName) {
        this.disaShortName = disaShortName;
    }

    public String getEnableLegalModule() {
        return enableLegalModule;
    }

    public void setEnableLegalModule(String enableLegalModule) {
        this.enableLegalModule = enableLegalModule;
    }

    public String getLegalDataUploadPath() {
        return legalDataUploadPath;
    }

    public void setLegalDataUploadPath(String legalDataUploadPath) {
        this.legalDataUploadPath = legalDataUploadPath;
    }

    public String getRes0AutoDownload() {
        return res0AutoDownload;
    }

    public void setRes0AutoDownload(String res0AutoDownload) {
        this.res0AutoDownload = res0AutoDownload;
    }

    public String getAdvFlag() {
        return advFlag;
    }

    public void setAdvFlag(String advFlag) {
        this.advFlag = advFlag;
    }

    public String getLegalType() {
        return legalType;
    }

    public void setLegalType(String legalType) {
        this.legalType = legalType;
    }

    public String getDeletionAtBranch() {
        return deletionAtBranch;
    }

    public void setDeletionAtBranch(String deletionAtBranch) {
        this.deletionAtBranch = deletionAtBranch;
    }

    public String getUpdateKYC() {
        return updateKYC;
    }

    public void setUpdateKYC(String updateKYC) {
        this.updateKYC = updateKYC;
    }

    public String getAdvShortName() {
        return advShortName;
    }

    public void setAdvShortName(String advShortName) {
        this.advShortName = advShortName;
    }

    public String getAutoZipDeleteBatch() {
        return autoZipDeleteBatch;
    }

    public void setAutoZipDeleteBatch(String autoZipDeleteBatch) {
        this.autoZipDeleteBatch = autoZipDeleteBatch;
    }

    public String getSmsFunctionality() {
        return smsFunctionality;
    }

    public void setSmsFunctionality(String smsFunctionality) {
        this.smsFunctionality = smsFunctionality;
    }

    public String getBatchUpdationFlag() {
        return batchUpdationFlag;
    }

    public void setBatchUpdationFlag(String batchUpdationFlag) {
        this.batchUpdationFlag = batchUpdationFlag;
    }

    public String getCkycCbsCkycNumberUpdate() {
        return ckycCbsCkycNumberUpdate;
    }

    public void setCkycCbsCkycNumberUpdate(String ckycCbsCkycNumberUpdate) {
        this.ckycCbsCkycNumberUpdate = ckycCbsCkycNumberUpdate;
    }

    public String getBankBrandName() {
        return bankBrandName;
    }

    public void setBankBrandName(String bankBrandName) {
        this.bankBrandName = bankBrandName;
    }

    public String getNoOfBatchesValueFromTable() {
        return noOfBatchesValueFromTable;
    }

    public void setNoOfBatchesValueFromTable(String noOfBatchesValueFromTable) {
        this.noOfBatchesValueFromTable = noOfBatchesValueFromTable;
    }

    public String getDataPathUploadTemp() {
        return dataPathUploadTemp;
    }

    public void setDataPathUploadTemp(String dataPathUploadTemp) {
        this.dataPathUploadTemp = dataPathUploadTemp;
    }

    public String getNoOfBatchesCountFromTableFlag() {
        return noOfBatchesCountFromTableFlag;
    }

    public void setNoOfBatchesCountFromTableFlag(String noOfBatchesCountFromTableFlag) {
        this.noOfBatchesCountFromTableFlag = noOfBatchesCountFromTableFlag;
    }

    public String getEmailKYC() {
        return emailKYC;
    }

    public void setEmailKYC(String emailKYC) {
        this.emailKYC = emailKYC;
    }

    public byte[] getBankLogo() {
        return bankLogo;
    }

    public void setBankLogo(byte[] bankLogo) {
        this.bankLogo = bankLogo;
    }

    public String getBankDomain() {
        return bankDomain;
    }

    public void setBankDomain(String bankDomain) {
        this.bankDomain = bankDomain;
    }



	public BankMaster() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
    
}

