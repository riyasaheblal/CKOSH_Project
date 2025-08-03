package com.kyc.model;

public class BankUserFlag {
	
	
	private Integer recordsInBatches;
	private String loginValidation;
	private String bulkDeleteManagementLimit;
	private String ckycExportDownloadFlag;
	private String leCkycExportDownloadFlag;
	private String indBatchCreationFlag;
	private String leBatchCreationFlag;
	
	public Integer getRecordsInBatches() {
		return recordsInBatches;
	}
	public void setRecordsInBatches(Integer recordsInBatches) {
		this.recordsInBatches = recordsInBatches;
	}
	public String getLoginValidation() {
		return loginValidation;
	}
	public void setLoginValidation(String loginValidation) {
		this.loginValidation = loginValidation;
	}
	public String getBulkDeleteManagementLimit() {
		return bulkDeleteManagementLimit;
	}
	public void setBulkDeleteManagementLimit(String bulkDeleteManagementLimit) {
		this.bulkDeleteManagementLimit = bulkDeleteManagementLimit;
	}
	public String getCkycExportDownloadFlag() {
		return ckycExportDownloadFlag;
	}
	public void setCkycExportDownloadFlag(String ckycExportDownloadFlag) {
		this.ckycExportDownloadFlag = ckycExportDownloadFlag;
	}
	public String getLeCkycExportDownloadFlag() {
		return leCkycExportDownloadFlag;
	}
	public void setLeCkycExportDownloadFlag(String leCkycExportDownloadFlag) {
		this.leCkycExportDownloadFlag = leCkycExportDownloadFlag;
	}
	public String getIndBatchCreationFlag() {
		return indBatchCreationFlag;
	}
	public void setIndBatchCreationFlag(String indBatchCreationFlag) {
		this.indBatchCreationFlag = indBatchCreationFlag;
	}
	public String getLeBatchCreationFlag() {
		return leBatchCreationFlag;
	}
	public void setLeBatchCreationFlag(String leBatchCreationFlag) {
		this.leBatchCreationFlag = leBatchCreationFlag;
	}
	public BankUserFlag(Integer recordsInBatches, String loginValidation, String bulkDeleteManagementLimit,
			String ckycExportDownloadFlag, String leCkycExportDownloadFlag, String indBatchCreationFlag,
			String leBatchCreationFlag) {
		super();
		this.recordsInBatches = recordsInBatches;
		this.loginValidation = loginValidation;
		this.bulkDeleteManagementLimit = bulkDeleteManagementLimit;
		this.ckycExportDownloadFlag = ckycExportDownloadFlag;
		this.leCkycExportDownloadFlag = leCkycExportDownloadFlag;
		this.indBatchCreationFlag = indBatchCreationFlag;
		this.leBatchCreationFlag = leBatchCreationFlag;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
