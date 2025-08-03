package com.kyc.Bankentity;

import jakarta.persistence.*;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "User_Master")
public class UserMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idUser_Master")
	private Integer idUserMaster;

	@Column(name = "User_Master_First_Name", length = 45)
	private String firstName;

	@Column(name = "User_Master_Last_Name", length = 45)
	private String lastName;

	@Column(name = "User_Master_User_Name", length = 500)
	private String userName;

	@Column(name = "User_Master_Password", length = 45)
	private String password;

	@Column(name = "User_Master_Role")
	private Integer role;

	@Column(name = "User_Master_Branch", length = 45)
	private String branch;

	@Column(name = "User_Master_CKYC_ID", length = 45)
	private String ckycId;

	@Column(name = "User_Master_CKYC_Region_Code", length = 45)
	private String ckycRegionCode;

	@Column(name = "User_Master_CKYC_Branch_Code")
	private String ckycBranchCode;

	@Column(name = "User_Master_Bank_ID")
	private Integer bankId;

	@Column(name = "User_Master_Email_id", length = 250)
	private String emailId;

	@Column(name = "User_Master_Institution_Id", length = 45)
	private String institutionId;

	@Column(name = "User_Master_Logged_Date", insertable = false, updatable = false)
	private Timestamp loggedDate;

	@Column(name = "User_Master_New_Login", length = 2)
	private String newLogin;

	@Column(name = "User_Master_CBS_UserId", length = 500)
	private String cbsUserId;

	@Column(name = "is_deleted", length = 2)
	private String isDeleted = "N";

	@Column(name = "User_Mastercol", length = 100)
	private String userMastercol;

	@Column(name = "User_Mastercol1", length = 100)
	private String userMastercol1;

	@Column(name = "User_Mastercol2", length = 100)
	private String userMastercol2;

	@Column(name = "User_Mastercol3", length = 100)
	private String userMastercol3;

	@Column(name = "User_Mastercol4", length = 100)
	private String userMastercol4;

	@Column(name = "Pendency_Report_Download")
	private Date pendencyReportDownload;

	@Column(name = "Delete_Report_Download")
	private Date deleteReportDownload;

	@Column(name = "Failed_Report_Download", length = 45)
	private Date failedReportDownload;

	@Column(name = "Pendency_Report_Download_Legal")
	private Date pendencyReportDownloadLegal;

	@Column(name = "Failed_Report_Download_Legal")
	private Date failedReportDownloadLegal;

	@Column(name = "Password_Change_Date")
	private Date passwordChangeDate;

	@Column(name = "User_Master_Recent_Password", length = 45)
	private String recentPassword;

	@Transient
	@Column(name = "User_Mastercol5", length = 45)
	private String userMastercol5;

	@Column(name = "Delete_Report_Download_Legal")
	private Date deleteReportDownloadLegal;

	@Column(name = "Restore_Report_Download")
	private Date restoreReportDownload;

	@Column(name = "BranchSummary_Report_Download")
	private Date branchSummaryReportDownload;

	@Column(name = "ProgressiveSummary_Report_Download")
	private Date progressiveSummaryReportDownload;

	@Column(name = "CkycAssigned_Report_Download")
	private Date ckycAssignedReportDownload;

	@Column(name = "Legal_Restored_Report_Download")
	private Date restpredReportDownloadLegal;

	@Column(name = "Legal_BranchSummary_Report_Download")
	private Date legalBranchSummaryReportDownloadLegal;

	@Column(name = "Legal_ProgressiveSummary_Report_Download")
	private Date legalProgressiveSummaryReportDownload;

	@Column(name = "Legal_CkycAssigned_Report_Download")
	private Date legalCkycAssignedReportDownloadLegal;

	@Column(name = "signinAttempt")
	private Integer signInAttempt;

	@Column(name = "lastlogin")
	private LocalDateTime lastLogin;

	@Column(name = "mobile_no", nullable = false, length = 10)
	private String mobileNo;

	@Column(name = "validationcode")
	private String validationCode;

	@Column(name = "validateotptime")
	private LocalDateTime validateOtpTime;

	@Column(name = "Probable_Match")
	private Date probableMatch;

	@Column(name = "Lapsed_Report_Download")
	private Date lapsedReportDownload;

	@Column(name = "PendingCKYC_Report")
	private Date pendingCkycReport;

	@Column(name = "Pending_Approval_Report")
	private Date pendingApprovalReport;

	@Column(name = "Legal_Pending_Approval_Report")
	private Date legalPendingApprovalReport;

	@Column(name = "ReadyForBatch_Report")
	private Date readyForBatchReport;

	@Column(name = "LegalReadyForBatch_Report")
	private Date legalReadyForBatchReport;

	@Column(name = "user_list_report")
	private Date userListReport;

	@Column(name = "legal_pending_ckyc")
	private Date legalPendingCkycReport;

	@Column(name = "legal_lapsed_record")
	private Date legalLapsedRecord;

	@Column(name = "legal_probable_record")
	private Date legalProbableMatch;

	@Column(name = "branch_id", length = 255)
	private String branchId;

	public Date getLegalPendingCkycReport() {
		return legalPendingCkycReport;
	}

	public void setLegalPendingCkycReport(Date legalPendingCkycReport) {
		this.legalPendingCkycReport = legalPendingCkycReport;
	}

	public Date getLegalLapsedRecord() {
		return legalLapsedRecord;
	}

	public void setLegalLapsedRecord(Date legalLapsedRecord) {
		this.legalLapsedRecord = legalLapsedRecord;
	}

	public Date getLegalProbableMatch() {
		return legalProbableMatch;
	}

	public void setLegalProbableMatch(Date legalProbableMatch) {
		this.legalProbableMatch = legalProbableMatch;
	}

	public String getBranchId() {
		return branchId;
	}

	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	public void setSignInAttempt(Integer signInAttempt) {
		this.signInAttempt = signInAttempt;
	}

	public Date getProbableMatch() {
		return probableMatch;
	}

	public void setProbableMatch(Date probableMatch) {
		this.probableMatch = probableMatch;
	}

	public Date getLapsedReportDownload() {
		return lapsedReportDownload;
	}

	public void setLapsedReportDownload(Date lapsedReportDownload) {
		this.lapsedReportDownload = lapsedReportDownload;
	}

	public Date getPendingCkycReport() {
		return pendingCkycReport;
	}

	public void setPendingCkycReport(Date pendingCkycReport) {
		this.pendingCkycReport = pendingCkycReport;
	}

	public Date getPendingApprovalReport() {
		return pendingApprovalReport;
	}

	public void setPendingApprovalReport(Date pendingApprovalReport) {
		this.pendingApprovalReport = pendingApprovalReport;
	}

	public Date getLegalPendingApprovalReport() {
		return legalPendingApprovalReport;
	}

	public void setLegalPendingApprovalReport(Date legalPendingApprovalReport) {
		this.legalPendingApprovalReport = legalPendingApprovalReport;
	}

	public Date getReadyForBatchReport() {
		return readyForBatchReport;
	}

	public void setReadyForBatchReport(Date readyForBatchReport) {
		this.readyForBatchReport = readyForBatchReport;
	}

	public Date getLegalReadyForBatchReport() {
		return legalReadyForBatchReport;
	}

	public void setLegalReadyForBatchReport(Date legalReadyForBatchReport) {
		this.legalReadyForBatchReport = legalReadyForBatchReport;
	}

	public Date getUserListReport() {
		return userListReport;
	}

	public void setUserListReport(Date userListReport) {
		this.userListReport = userListReport;
	}

	public LocalDateTime getValidateOtpTime() {
		return validateOtpTime;
	}

	public void setValidateOtpTime(LocalDateTime validateOtpTime) {
		this.validateOtpTime = validateOtpTime;
	}

	public String getValidationCode() {
		return validationCode;
	}

	public void setValidationCode(String validationCode) {
		this.validationCode = validationCode;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public LocalDateTime getLastLogin() {
		return lastLogin;
	}

	public void setLastLogin(LocalDateTime lastLogin) {
		this.lastLogin = lastLogin;
	}

	public Integer getSignInAttempt() {
		return signInAttempt;
	}

	public void setSignInAttempt(int signInAttempt) {
		this.signInAttempt = signInAttempt;
	}

	public Date getLegalCkycAssignedReportDownloadLegal() {
		return legalCkycAssignedReportDownloadLegal;
	}

	public void setLegalCkycAssignedReportDownloadLegal(Date legalCkycAssignedReportDownloadLegal) {
		this.legalCkycAssignedReportDownloadLegal = legalCkycAssignedReportDownloadLegal;
	}

	public Date getLegalProgressiveSummaryReportDownload() {
		return legalProgressiveSummaryReportDownload;
	}

	public void setLegalProgressiveSummaryReportDownload(Date legalProgressiveSummaryReportDownload) {
		this.legalProgressiveSummaryReportDownload = legalProgressiveSummaryReportDownload;
	}

	public Date getLegalBranchSummaryReportDownloadLegal() {
		return legalBranchSummaryReportDownloadLegal;
	}

	public void setLegalBranchSummaryReportDownloadLegal(Date legalBranchSummaryReportDownloadLegal) {
		this.legalBranchSummaryReportDownloadLegal = legalBranchSummaryReportDownloadLegal;
	}

	public Date getRestpredReportDownloadLegal() {
		return restpredReportDownloadLegal;
	}

	public void setRestpredReportDownloadLegal(Date restpredReportDownloadLegal) {
		this.restpredReportDownloadLegal = restpredReportDownloadLegal;
	}

	public Date getCkycAssignedReportDownload() {
		return ckycAssignedReportDownload;
	}

	public void setCkycAssignedReportDownload(Date ckycAssignedReportDownload) {
		this.ckycAssignedReportDownload = ckycAssignedReportDownload;
	}

	public Date getProgressiveSummaryReportDownload() {
		return progressiveSummaryReportDownload;
	}

	public void setProgressiveSummaryReportDownload(Date progressiveSummaryReportDownload) {
		this.progressiveSummaryReportDownload = progressiveSummaryReportDownload;
	}

	public Date getBranchSummaryReportDownload() {
		return branchSummaryReportDownload;
	}

	public void setBranchSummaryReportDownload(Date branchSummaryReportDownload) {
		this.branchSummaryReportDownload = branchSummaryReportDownload;
	}

	public Date getRestoreReportDownload() {
		return restoreReportDownload;
	}

	public void setRestoreReportDownload(Date restoreReportDownload) {
		this.restoreReportDownload = restoreReportDownload;
	}

	public Integer getIdUserMaster() {
		return idUserMaster;
	}

	public void setIdUserMaster(Integer idUserMaster) {
		this.idUserMaster = idUserMaster;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Integer getRole() {
		return role;
	}

	public void setRole(Integer role) {
		this.role = role;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getCkycId() {
		return ckycId;
	}

	public void setCkycId(String ckycId) {
		this.ckycId = ckycId;
	}

	public String getCkycRegionCode() {
		return ckycRegionCode;
	}

	public void setCkycRegionCode(String ckycRegionCode) {
		this.ckycRegionCode = ckycRegionCode;
	}

	public String getCkycBranchCode() {
		return ckycBranchCode;
	}

	public void setCkycBranchCode(String ckycBranchCode) {
		this.ckycBranchCode = ckycBranchCode;
	}

	public Integer getBankId() {
		return bankId;
	}

	public void setBankId(Integer bankId) {
		this.bankId = bankId;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getInstitutionId() {
		return institutionId;
	}

	public void setInstitutionId(String institutionId) {
		this.institutionId = institutionId;
	}

	public Timestamp getLoggedDate() {
		return loggedDate;
	}

	public void setLoggedDate(Timestamp loggedDate) {
		this.loggedDate = loggedDate;
	}

	public String getNewLogin() {
		return newLogin;
	}

	public void setNewLogin(String newLogin) {
		this.newLogin = newLogin;
	}

	public String getCbsUserId() {
		return cbsUserId;
	}

	public void setCbsUserId(String cbsUserId) {
		this.cbsUserId = cbsUserId;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getUserMastercol() {
		return userMastercol;
	}

	public void setUserMastercol(String userMastercol) {
		this.userMastercol = userMastercol;
	}

	public String getUserMastercol1() {
		return userMastercol1;
	}

	public void setUserMastercol1(String userMastercol1) {
		this.userMastercol1 = userMastercol1;
	}

	public String getUserMastercol2() {
		return userMastercol2;
	}

	public void setUserMastercol2(String userMastercol2) {
		this.userMastercol2 = userMastercol2;
	}

	public String getUserMastercol3() {
		return userMastercol3;
	}

	public void setUserMastercol3(String userMastercol3) {
		this.userMastercol3 = userMastercol3;
	}

	public String getUserMastercol4() {
		return userMastercol4;
	}

	public void setUserMastercol4(String userMastercol4) {
		this.userMastercol4 = userMastercol4;
	}

	public Date getPendencyReportDownload() {
		return pendencyReportDownload;
	}

	public void setPendencyReportDownload(Date pendencyReportDownload) {
		this.pendencyReportDownload = pendencyReportDownload;
	}

	public Date getDeleteReportDownload() {
		return deleteReportDownload;
	}

	public void setDeleteReportDownload(Date deleteReportDownload) {
		this.deleteReportDownload = deleteReportDownload;
	}

	public Date getFailedReportDownload() {
		return failedReportDownload;
	}

	public void setFailedReportDownload(Date failedReportDownload) {
		this.failedReportDownload = failedReportDownload;
	}

	public Date getPendencyReportDownloadLegal() {
		return pendencyReportDownloadLegal;
	}

	public void setPendencyReportDownloadLegal(Date pendencyReportDownloadLegal) {
		this.pendencyReportDownloadLegal = pendencyReportDownloadLegal;
	}

	public Date getFailedReportDownloadLegal() {
		return failedReportDownloadLegal;
	}

	public void setFailedReportDownloadLegal(Date failedReportDownloadLegal) {
		this.failedReportDownloadLegal = failedReportDownloadLegal;
	}

	public Date getPasswordChangeDate() {
		return passwordChangeDate;
	}

	public void setPasswordChangeDate(Date passwordChangeDate) {
		this.passwordChangeDate = passwordChangeDate;
	}

	public String getRecentPassword() {
		return recentPassword;
	}

	public void setRecentPassword(String recentPassword) {
		this.recentPassword = recentPassword;
	}

	public String getUserMastercol5() {
		return userMastercol5;
	}

	public void setUserMastercol5(String userMastercol5) {
		this.userMastercol5 = userMastercol5;
	}

	public Date getDeleteReportDownloadLegal() {
		return deleteReportDownloadLegal;
	}

	public void setDeleteReportDownloadLegal(Date deleteReportDownloadLegal) {
		this.deleteReportDownloadLegal = deleteReportDownloadLegal;
	}

	public UserMaster(Integer idUserMaster, String firstName, String lastName, String userName, String password,
			Integer role, String branch, String ckycId, String ckycRegionCode, String ckycBranchCode, Integer bankId,
			String emailId, String institutionId, Timestamp loggedDate, String newLogin, String cbsUserId,
			String isDeleted, String userMastercol, String userMastercol1, String userMastercol2, String userMastercol3,
			String userMastercol4, Date pendencyReportDownload, Date deleteReportDownload, Date failedReportDownload,
			Date pendencyReportDownloadLegal, Date failedReportDownloadLegal, Date passwordChangeDate,
			String recentPassword, String userMastercol5, Date deleteReportDownloadLegal) {
		super();
		this.idUserMaster = idUserMaster;
		this.firstName = firstName;
		this.lastName = lastName;
		this.userName = userName;
		this.password = password;
		this.role = role;
		this.branch = branch;
		this.ckycId = ckycId;
		this.ckycRegionCode = ckycRegionCode;
		this.ckycBranchCode = ckycBranchCode;
		this.bankId = bankId;
		this.emailId = emailId;
		this.institutionId = institutionId;
		this.loggedDate = loggedDate;
		this.newLogin = newLogin;
		this.cbsUserId = cbsUserId;
		this.isDeleted = isDeleted;
		this.userMastercol = userMastercol;
		this.userMastercol1 = userMastercol1;
		this.userMastercol2 = userMastercol2;
		this.userMastercol3 = userMastercol3;
		this.userMastercol4 = userMastercol4;
		this.pendencyReportDownload = pendencyReportDownload;
		this.deleteReportDownload = deleteReportDownload;
		this.failedReportDownload = failedReportDownload;
		this.pendencyReportDownloadLegal = pendencyReportDownloadLegal;
		this.failedReportDownloadLegal = failedReportDownloadLegal;
		this.passwordChangeDate = passwordChangeDate;
		this.recentPassword = recentPassword;
		this.userMastercol5 = userMastercol5;
		this.deleteReportDownloadLegal = deleteReportDownloadLegal;
	}

	public UserMaster() {
		super();
		// TODO Auto-generated constructor stub
	}

	// Getters and Setters

	// toString() method for easy logging and debugging

}
