package com.kyc.model;

import org.springframework.stereotype.Component;

@Component
public class bankMaster {
//	"SELECT Bank_Master_Name, Bank_Master_Short_Name, Bank_Logo, Bank_Master_Institution, 
	//batch_creation_flag,legal_batch_creation_flag, record_in_batches,loginvalidation "
//			+ "FROM Bank_Master WHERE Bank_Master_Short_Name = ?";
	private String bankMasterName;
	private String bankMasterShortName;
	private byte[] bankLogo;
	private String bankMasterInstitution;
	private String batchCreationFlag;
    private String legalBatchCreationFlag;
    private Integer recordInBatches;
	private String recentModification;
	//private String batchButtonFlag;
	private String loginValidation;
	private String bulkDeleteLimit;
	private String indiCkycFlag;
    private String legalCkycFlag;


	public String getLegalBatchCreationFlag() {
		return legalBatchCreationFlag;
	}

	public void setLegalBatchCreationFlag(String legalBatchCreationFlag) {
		this.legalBatchCreationFlag = legalBatchCreationFlag;
	}

	public String getIndiCkycFlag() {
		return indiCkycFlag;
	}

	public void setIndiCkycFlag(String indiCkycFlag) {
		this.indiCkycFlag = indiCkycFlag;
	}

	public String getLegalCkycFlag() {
		return legalCkycFlag;
	}

	public void setLegalCkycFlag(String legalCkycFlag) {
		this.legalCkycFlag = legalCkycFlag;
	}

	public String getLoginValidation() {
		return loginValidation;
	}

	public String getBulkDeleteLimit() {
		return bulkDeleteLimit;
	}

	public void setBulkDeleteLimit(String bulkDeleteLimit) {
		this.bulkDeleteLimit = bulkDeleteLimit;
	}

	

	public void setLoginValidation(String loginValidation) {
		this.loginValidation = loginValidation;
	}

	

	public Integer getRecordInBatches() {
		return recordInBatches;
	}

	public void setRecordInBatches(Integer recordInBatches) {
		this.recordInBatches = recordInBatches;
	}

	public String getRecentModification() {
		return recentModification;
	}

	public void setRecentModification(String recentModification) {
		this.recentModification = recentModification;
	}

	public String getBatchCreationFlag() {
		return batchCreationFlag;
	}

	public void setBatchCreationFlag(String batchCreationFlag) {
		this.batchCreationFlag = batchCreationFlag;
	}

	public String getBankMasterName() {
		return bankMasterName;
	}

	public void setBankMasterName(String bankMasterName) {
		this.bankMasterName = bankMasterName;
	}

	public String getBankMasterShortName() {
		return bankMasterShortName;
	}

	public void setBankMasterShortName(String bankMasterShortName) {
		this.bankMasterShortName = bankMasterShortName;
	}

	public byte[] getBankLogo() {
		return bankLogo;
	}

	public void setBankLogo(byte[] bankLogo) {
		this.bankLogo = bankLogo;
	}

	public String getBankMasterInstitution() {
		return bankMasterInstitution;
	}

	public void setBankMasterInstitution(String bankMasterInstitution) {
		this.bankMasterInstitution = bankMasterInstitution;
	}

	public bankMaster() {
		super();
		// TODO Auto-generated constructor stub
	}

	public bankMaster(String bankMasterName, String bankMasterShortName, String bankMasterInstitution,
			byte[] bankLogo,String batchCreationFlag) {
		super();
		this.bankMasterName = bankMasterName;
		this.bankMasterShortName = bankMasterShortName;
		this.bankMasterInstitution = bankMasterInstitution;
		this.bankLogo = bankLogo;this.batchCreationFlag = batchCreationFlag;
	}

	
	
	
	public bankMaster(String bankMasterName, String bankMasterShortName,  String bankMasterInstitution,byte[] bankLogo,
			String batchCreationFlag,Integer recordInBatches) {
		super();
		this.bankMasterName = bankMasterName;
		this.bankMasterShortName = bankMasterShortName;
		
		this.bankMasterInstitution = bankMasterInstitution;
		this.bankLogo = bankLogo;
		this.batchCreationFlag = batchCreationFlag;
		this.recordInBatches=recordInBatches;
	}

	
	
}
