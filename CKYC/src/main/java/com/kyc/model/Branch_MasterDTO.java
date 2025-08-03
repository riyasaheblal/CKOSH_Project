package com.kyc.model;


public class Branch_MasterDTO {

    private String branchId;
    private String cersaiId;
    private String branchName;
    
    

	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getBranchId() {
		return branchId;
	}
	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}
	public String getCersaiId() {
		return cersaiId;
	}
	public void setCersaiId(String cersaiId) {
		this.cersaiId = cersaiId;
	}
	
	public Branch_MasterDTO(String branchId, String cersaiId, String branchName) {
		super();
		this.branchId = branchId;
		this.cersaiId = cersaiId;
		this.branchName = branchName;
	}
	public Branch_MasterDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

   
}
