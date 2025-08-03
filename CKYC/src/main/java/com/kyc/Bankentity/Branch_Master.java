package com.kyc.Bankentity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Timestamp;

@Entity
@Table(name = "Branch_Master")
public class Branch_Master {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idBranch_Master_Branch_Id")
    private Integer idBranchMasterBranchId; // Corresponds to idBranch_Master_Branch_Id column

    @Column(name = "Branch_Master_Branch_Name")
    private String branchName; // Corresponds to Branch_Master_Branch_Name column

   
    @Column(name = "Branch_Master_CBS_Branch_Id")
    private String branch_id; // Corresponds to Branch_Master_CBS_Branch_Id column

    @Column(name = "Branch_Master_CBS_Branch_Name")
    private String branch_name; // Corresponds to Branch_Master_CBS_Branch_Name column

    @Column(name = "Branch_Master_Institution_id")
    private String institutionId; // Corresponds to Branch_Master_Institution_id column

    @Column(name = "Branch_Master_Institution_Name")
    private String institutionName; // Corresponds to Branch_Master_Institution_Name column

    @Column(name = "Branch_Master_Region")
    private String region; // Corresponds to Branch_Master_Region column

    @Column(name = "Branch_Master_FrontEnd_Added")
    private String frontEndAdded; // Corresponds to Branch_Master_FrontEnd_Added column

    @Column(name = "Branch_Master_IS_DELETED")
    private String isDeleted; // Corresponds to Branch_Master_IS_DELETED column

    @Column(name = "Branch_Mastercol")
    private String branchCol1; // Corresponds to Branch_Mastercol column

    @Column(name = "Branch_Mastercol1")
    private String branchCol2; // Corresponds to Branch_Mastercol1 column

    @Column(name = "Branch_Mastercol2")
    private String branchCol3; // Corresponds to Branch_Mastercol2 column

    @Column(name = "Branch_Mastercol3")
    private String branchCol4; // Corresponds to Branch_Mastercol3 column

    @Column(name = "Branch_Mastercol4")
    private String branchCol5; // Corresponds to Branch_Mastercol4 column

    @Column(name = "Branch_Master_Cersai_Id")
    private String cersaiId; // Corresponds to Branch_Master_Cersai_Id column

    @Column(name = "Log_time")
    private Timestamp logTime;

	public Integer getIdBranchMasterBranchId() {
		return idBranchMasterBranchId;
	}

	public void setIdBranchMasterBranchId(Integer idBranchMasterBranchId) {
		this.idBranchMasterBranchId = idBranchMasterBranchId;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getBranch_id() {
		return branch_id;
	}

	public void setBranch_id(String branch_id) {
		this.branch_id = branch_id;
	}

	public String getBranch_name() {
		return branch_name;
	}

	public void setBranch_name(String branch_name) {
		this.branch_name = branch_name;
	}

	public String getInstitutionId() {
		return institutionId;
	}

	public void setInstitutionId(String institutionId) {
		this.institutionId = institutionId;
	}

	public String getInstitutionName() {
		return institutionName;
	}

	public void setInstitutionName(String institutionName) {
		this.institutionName = institutionName;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getFrontEndAdded() {
		return frontEndAdded;
	}

	public void setFrontEndAdded(String frontEndAdded) {
		this.frontEndAdded = frontEndAdded;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getBranchCol1() {
		return branchCol1;
	}

	public void setBranchCol1(String branchCol1) {
		this.branchCol1 = branchCol1;
	}

	public String getBranchCol2() {
		return branchCol2;
	}

	public void setBranchCol2(String branchCol2) {
		this.branchCol2 = branchCol2;
	}

	public String getBranchCol3() {
		return branchCol3;
	}

	public void setBranchCol3(String branchCol3) {
		this.branchCol3 = branchCol3;
	}

	public String getBranchCol4() {
		return branchCol4;
	}

	public void setBranchCol4(String branchCol4) {
		this.branchCol4 = branchCol4;
	}

	public String getBranchCol5() {
		return branchCol5;
	}

	public void setBranchCol5(String branchCol5) {
		this.branchCol5 = branchCol5;
	}

	public String getCersaiId() {
		return cersaiId;
	}

	public void setCersaiId(String cersaiId) {
		this.cersaiId = cersaiId;
	}

	public Timestamp getLogTime() {
		return logTime;
	}

	public void setLogTime(Timestamp logTime) {
		this.logTime = logTime;
	}

	public Branch_Master(Integer idBranchMasterBranchId, String branchName, String branch_id, String branch_name,
			String institutionId, String institutionName, String region, String frontEndAdded, String isDeleted,
			String branchCol1, String branchCol2, String branchCol3, String branchCol4, String branchCol5,
			String cersaiId, Timestamp logTime) {
		super();
		this.idBranchMasterBranchId = idBranchMasterBranchId;
		this.branchName = branchName;
		this.branch_id = branch_id;
		this.branch_name = branch_name;
		this.institutionId = institutionId;
		this.institutionName = institutionName;
		this.region = region;
		this.frontEndAdded = frontEndAdded;
		this.isDeleted = isDeleted;
		this.branchCol1 = branchCol1;
		this.branchCol2 = branchCol2;
		this.branchCol3 = branchCol3;
		this.branchCol4 = branchCol4;
		this.branchCol5 = branchCol5;
		this.cersaiId = cersaiId;
		this.logTime = logTime;
	}

	public Branch_Master() {
		super();
		// TODO Auto-generated constructor stub
	}



}