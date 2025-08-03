package com.kyc.model;

public class BankMaster1 {

	private String bankMasterName;
	private String bankMasterShortName;
	private byte[] bankLogo;
	private String bankMasterInstitution;
	private String recentModification;
	private String projectVersion;
    private BankUserFlag flag;
   
	
    
    
	
	
	
	public String getProjectVersion() {
		return projectVersion;
	}
	public void setProjectVersion(String projectVersion) {
		this.projectVersion = projectVersion;
	}
	public BankUserFlag getFlag() {
		return flag;
	}
	public void setFlag(BankUserFlag flag) {
		this.flag = flag;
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

	
	public String getRecentModification() {
		return recentModification;
	}
	public void setRecentModification(String recentModification) {
		this.recentModification = recentModification;
	}
	
	
	
	
}
