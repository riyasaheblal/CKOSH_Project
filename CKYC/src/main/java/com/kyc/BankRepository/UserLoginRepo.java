package com.kyc.BankRepository;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.hibernate.query.NativeQuery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.kyc.Bankentity.RoleMaster;
import com.kyc.Bankentity.UserMaster;

@Repository
public interface UserLoginRepo extends JpaRepository<UserMaster, Integer> {

	
	@Query("SELECT u.isDeleted FROM UserMaster u WHERE u.userName = :username")
	String getIsDeleted(@Param("username") String username);



	@Query("SELECT u.role FROM UserMaster u WHERE u.userName = :username")
	String findroleByUsername(@Param("username") String username);
	
	@Query("SELECT u.mobileNo FROM UserMaster u WHERE u.userName = :username")
	String findMobileByUsername(@Param("username") String username);


	//santosh Rakh
	@Query(value = "SELECT apicallreqtime FROM User_Master where User_Master_User_Name=:userId and User_Master_Password=:pwd", nativeQuery = true)
	String apireqtime(@Param("userId") String userId,@Param("pwd") String pwd);

	// for 20 min expiry time 
	@Modifying
	@Transactional
	@Query(value = "UPDATE User_Master u SET apicallreqtime = :localDateTime WHERE User_Master_User_Name = :username and User_Master_Password=:updatePassword", nativeQuery = true)
	int updateApiRequest(@Param("username") String  username , @Param("updatePassword") String updatePassword, LocalDateTime localDateTime);


	//Swapnil
	@Query(value = "select User_setting from User_Master WHERE User_Master_User_Name=:user", nativeQuery = true)
	String getSetting(@Param("user") String userName);

	@Modifying
	@Transactional
	@Query(value = "UPDATE User_Master SET User_setting = JSON_SET(IFNULL(User_setting, '{}'), "
			+ "'$.theme', :theme, "
			+ "'$.showDateFlag', :showDateFlag, "
			+ "'$.colorCombination', JSON_OBJECT('primary', :primaryColor, 'secondary', :secondaryColor, 'tertiary', :tertiaryColor, 'quaternary', :quaternaryColor), "
			+ "'$.dataString', JSON_OBJECT('pendingNewRecord', :pendingNewRecord)) "
			+ "WHERE User_Master_User_Name = :user", nativeQuery = true)
	int updateSetting(
			@Param("user") String user,
			@Param("theme") String theme,
			@Param("showDateFlag") boolean showDateFlag,
			@Param("primaryColor") String primaryColor,
			@Param("secondaryColor") String secondaryColor,
			@Param("tertiaryColor") String tertiaryColor,
			@Param("quaternaryColor") String quaternaryColor,
			@Param("pendingNewRecord") int pendingNewRecord
			);












	@Query(value = "SELECT CAST(mobile_no AS CHAR) FROM User_Master WHERE User_Master_User_Name=:username AND User_Master_Password=:userpwd AND mobile_no != ''", nativeQuery = true)
	String checkMobileNo(@Param("username") String username, @Param("userpwd") String userpwd);


	@Query(value = "SELECT User_Master_Institution_Id FROM User_Master WHERE User_Master_User_Name=:username AND User_Master_Password=:userpwd", nativeQuery = true)
	String checkinstitution(@Param("username") String username, @Param("userpwd") String userpwd);

	@Transactional
	@Modifying
	@Query(value = "UPDATE User_Master SET ckyc_assigned_flag='Y',ckyc_bulk_assigned_date_time =:localDateTime, from_ckyc_date =:fromDate, to_ckyc_date =:toDate, branch_id =:branchIdValue ,ckycAssignedEntity=:entity WHERE User_Master_User_Name =:userId", nativeQuery = true)
	int insertflag(@Param("localDateTime") LocalDateTime localDateTime, 
			@Param("fromDate") String fromDate, 
			@Param("toDate") String toDate, 
			@Param("branchIdValue") String branchIdValue, 
			@Param("entity") String entity, 
			@Param("userId") String userId);



	@Query(value = "SELECT COUNT(*) FROM User_Master WHERE ckyc_assigned_flag = 'Y' AND User_Master_User_Name =:username AND ckyc_bulk_assigned_date_time <= NOW() - INTERVAL 1 DAY", nativeQuery = true)
	int checktime(@Param("username") String username);

	@Query(value = "Select ckyc_assigned_flag from User_Master where  User_Master_User_Name=:username", nativeQuery = true)
	String checkflag(@Param("username") String username);

	@Query(value = "select User_Master_Institution_Id from User_Master where User_Master_User_Name=:username", nativeQuery = true)
	String getinstitutionId(@Param("username") String username);

	@Query(value = "SELECT * FROM User_Master WHERE User_Master_CKYC_Branch_Code = :branch and User_Master_Role!=1 ORDER BY User_Master_User_Name", nativeQuery = true)
	List<UserMaster> searchbranchuserid(@Param("branch") String branch);


	@Query("SELECT u FROM UserMaster u WHERE u.role NOT IN (1) AND u.isDeleted <> 'Y' ORDER BY u.userName")
	List<UserMaster> resetList();

	@Query("SELECT u FROM UserMaster u WHERE u.userName = :username AND u.isDeleted = 'N'")
	UserMaster findByUserNameAndNotDeleted(@Param("username") String username);

	@Modifying
	@Transactional
	@Query(nativeQuery = true, value="UPDATE User_Master SET User_Master_Password=:newPassword , User_Master_Recent_Password=:newRecentPasses , Password_Change_Date=:changeDate WHERE User_Master_User_Name=:username")
	void updateExpiredPassword(@Param("newPassword")String newPassword,@Param("newRecentPasses") String newRecentPasses,@Param("username") String userName,@Param("changeDate") java.util.Date date);


	@Query("SELECT u FROM UserMaster u WHERE u.userName = :username")
	UserMaster findbyUserName(@Param("username")String username);

	
	
	@Query("SELECT u.branch FROM UserMaster u WHERE u.userName = :username")
	String findBranchByUsername(@Param("username") String username);

	
	@Modifying
	@Transactional
	@Query(value = "UPDATE User_Master u SET User_Master_Password = :updatePassword WHERE User_Master_User_Name = :username", nativeQuery = true)
	int updatePassword(@Param("username") String  username , @Param("updatePassword") String updatePassword);


	@Query("SELECT u FROM UserMaster u WHERE u.userName = :username")
	UserMaster searchById(@Param("username") String username);

	@Query("SELECT new com.kyc.Bankentity.RoleMaster(r.idRole_Master, r.Role_Master_Role_Name) FROM RoleMaster r")
	List<RoleMaster> getAllRoles();





	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.firstName = :firstName, u.lastName = :lastName,  u.role = :role, u.branch = :branch, u.ckycId = :ckycId, u.ckycRegionCode = :regionCode, u.ckycBranchCode = :branchcode, u.emailId = :emailId, u.isDeleted = :isDeleted WHERE u.userName = :username")
	int updateUserDetails(

			@Param("firstName") String firstName,
			@Param("lastName") String lastName,
			@Param("role") Integer role1,
			@Param("branch") String branch,
			@Param("ckycId") String ckycId,
			@Param("regionCode") String regionCode,
			@Param("emailId") String emailId,
			@Param("isDeleted") String isDeleted,
			@Param("username") String username,
			@Param("branchcode") int branchcode
			);



	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.firstName = :firstName, u.lastName = :lastName, u.emailId = :email "
			+ "WHERE u.idUserMaster = :idUser_Master AND u.userName = :userMasterUserName AND u.role = :userMasterRole")
	int updateUserDetails(String firstName, String lastName, String email, String idUser_Master, String userMasterUserName, String userMasterRole);

	@Query("SELECT u FROM UserMaster u WHERE u.idUserMaster = :idUser_Master")
	UserMaster findUserDetails(@Param("idUser_Master") String idUser_Master);


	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.password = :newPassword, u.firstName = :firstName, u.lastName = :lastName, u.emailId = :email, u.passwordChangeDate = :passwordChangeDate, "
			+ "u.recentPassword = :updatedRecentPassword WHERE u.idUserMaster = :rowId AND u.userName = :userMasterUserName "
			+ "AND u.password = :oldPassword AND u.role = :userMasterRole")
	int updateUserPassword(String rowId, String userMasterUserName, String userMasterRole,
			String oldPassword, String newPassword, LocalDate passwordChangeDate, String updatedRecentPassword, String firstName, String lastName, String email);

	@Query("SELECT u FROM UserMaster u WHERE u.idUserMaster = :rowId AND u.userName = :userMasterUserName AND u.role = :userMasterRole")
	UserMaster getUserInfo(String rowId, String userMasterUserName, String userMasterRole);



	@Query(value = "SELECT COUNT(*) FROM Branch_Master WHERE Branch_Master_IS_DELETED = 'N'", nativeQuery = true)
	int getBranchCount();

	// Get user creation limit (based on institution ID)
	//		    @Query(value = "SELECT user_creation_multiplying_factor FROM Bank_Master WHERE Bank_Master_Institution = :institutionId", nativeQuery = true)
	//		    int getUserCreationLimit(@Param("institutionId") String institutionId);

	// Query to get user count (native SQL)
	@Query(value = "SELECT COUNT(*) FROM User_Master WHERE is_deleted = 'N'", nativeQuery = true)
	int getUserCount();



	@Query(value = "SELECT COUNT(*) FROM User_Master WHERE User_Master_User_Name = :userId", nativeQuery = true)
	int userAlreadyExist(@Param("userId") String userId);

	@Transactional
	@Modifying
	@Query(value = "INSERT INTO User_Master (User_Master_First_Name, User_Master_Last_Name, User_Master_User_Name, User_Master_Password, User_Master_Role, User_Master_CKYC_ID, User_Master_CKYC_Region_Code, User_Master_CKYC_Branch_Code, User_Master_Email_id, User_Master_Institution_Id, User_Master_Branch, User_Master_CBS_UserId, User_Master_New_Login,mobile_no) " +
			"VALUES (:firstName, :lastName, :userId, :password, :role, :cersaiId, :regionCode, :branch2, :email, :extractuserId, :branch3, :userId2, 'Y', :mobileNumber)", 
			nativeQuery = true)
	void addUserToUserMaster(@Param("firstName") String firstName,
			@Param("lastName") String lastName,
			@Param("userId") String userId,
			@Param("password") String password,
			@Param("role") Integer role,
			@Param("cersaiId") String cersaiId,
			@Param("regionCode") String regionCode,
			@Param("branch2") String branch2,
			@Param("email") String email,
			@Param("extractuserId") String extractUserId,
			@Param("branch3") String branch3,
			@Param("userId2") String userId2, String mobileNumber);

	//        	userLoginRepo.addUserToUserMaster(firstName, lastName, userId, password, role, cersaiId, regionCode, branch, email, extractuserId, branch, userId);


	//	@Transactional
	//	@Modifying
	//	@Query(value = "INSERT INTO User_Master (User_Master_First_Name, User_Master_Last_Name, User_Master_User_Name, " +
	//	        "User_Master_Password, User_Master_Role, User_Master_Branch, User_Master_CKYC_ID, User_Master_Email_id,mobile_no) " +
	//	        "VALUES (:firstName, :lastName, :userId, :password, :role, :branch, :ckycid, :email,:mobileno)", 
	//	        nativeQuery = true)
	//	void addUserToUserMaster1(@Param("firstName") String firstName,
	//	                          @Param("lastName") String lastName,
	//	                          @Param("userId") String userId,
	//	                          @Param("password") String password,
	//	                          @Param("role") String role,
	//	                          @Param("branch") String branch,
	//	                          @Param("ckycid") String ckycid,
	//	                          @Param("email") String email,  
	//	                          @Param("mobileno") String mobileno);



	@Transactional
	@Modifying
	@Query(
			value = "INSERT INTO User_Master (" +
					"User_Master_First_Name, User_Master_Last_Name, User_Master_User_Name, " +
					"User_Master_Password, User_Master_Role, User_Master_Branch, " +
					"User_Master_CKYC_ID, User_Master_Email_id, mobile_no) " +
					"VALUES (:firstName, :lastName, :userId, :password, :role, :branch, :ckycid, :email, :mobileno)", 
					nativeQuery = true
			)
	void addUserToUserMaster1(
			@Param("firstName") String firstName,
			@Param("lastName") String lastName,
			@Param("userId") String userId,
			@Param("password") String password,
			@Param("role") String role,
			@Param("branch") String branch,
			@Param("ckycid") String ckycid,
			@Param("email") String email,
			@Param("mobileno") String mobileno
			);



	// Method to add user information to the history table
	@Transactional
	@Modifying
	@Query(value = "INSERT INTO User_Master_History (User_Master_History_First_Name, User_Master_History_Last_Name, User_Master_History_User_Name, User_Master_History_Password, User_Master_History_Role, " +
			"User_Master_History_CKYC_ID, User_Master_History_CKYC_Region_Code, User_Master_History_CKYC_Branch_Code, User_Master_History_Email_id, User_Master_History_Institution_Id, " +
			"User_Master_History_Action, User_Master_History_Branch, User_Master_History_CBS_UserId, mobile_no) " +
			"VALUES (:firstName, :lastName, :userId, :password, :role, :cersaiId, :regionCode, :branch2, :email, :extractuserId, :action, :branch3, :userId2, :mobileNumber)", nativeQuery = true)
	void addUserToHistoryMaster(@Param("firstName") String firstName,
			@Param("lastName") String lastName,
			@Param("userId") String userId,
			@Param("password") String password,
			@Param("role") String role,
			@Param("cersaiId") String cersaiId,
			@Param("regionCode") String regionCode,
			@Param("branch2") String branch2,
			@Param("email") String email,
			@Param("extractuserId") String extractUserId,
			@Param("action") String action,
			@Param("branch3") String branch3,
			@Param("userId2") String userId2, String mobileNumber);



	//	@Transactional
	//	@Modifying
	//	@Query(value = "UPDATE User_Master SET User_Master_Password = :defaultPassword, User_Master_New_Login = 'Y',Password_Change_Date=null, User_Master_Recent_Password = CASE WHEN User_Master_Recent_Password IS NULL OR User_Master_Recent_Password = '' THEN '123' WHEN User_Master_Recent_Password NOT LIKE '%,%' THEN CONCAT(User_Master_Recent_Password, ',123') WHEN User_Master_Recent_Password LIKE '%,%,%' THEN CONCAT(SUBSTRING_INDEX(User_Master_Recent_Password, ',', -2), ',123') ELSE CONCAT(User_Master_Recent_Password, ',123') END\r\n"
	//			+ " WHERE User_Master_User_Name = :userId", 
	//	nativeQuery = true)
	//	void resetpwd(@Param("userId") String userId, @Param("defaultPassword") String defaultPassword);

	@Transactional
	@Modifying
	@Query(value = "UPDATE User_Master SET User_Master_Password = :defaultPassword, User_Master_New_Login = 'Y',signinAttempt=0, Password_Change_Date = null, User_Master_Recent_Password = CASE WHEN User_Master_Recent_Password IS NULL OR User_Master_Recent_Password = '' THEN :defaultPassword WHEN User_Master_Recent_Password NOT LIKE '%,%' THEN CONCAT(User_Master_Recent_Password, ',', :defaultPassword) WHEN User_Master_Recent_Password LIKE '%,%,%' THEN CONCAT(SUBSTRING_INDEX(User_Master_Recent_Password, ',', -2), ',', :defaultPassword) ELSE CONCAT(User_Master_Recent_Password, ',', :defaultPassword) END WHERE User_Master_User_Name = :userId", 
	nativeQuery = true)
	void resetpwd(@Param("userId") String userId, @Param("defaultPassword") String defaultPassword);

	
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE User_Master SET User_Master_Password = :defaultPassword,mobile_no= :mobileNumber ,User_Master_New_Login = 'Y',signinAttempt=0, Password_Change_Date = null, User_Master_Recent_Password = CASE WHEN User_Master_Recent_Password IS NULL OR User_Master_Recent_Password = '' THEN :defaultPassword WHEN User_Master_Recent_Password NOT LIKE '%,%' THEN CONCAT(User_Master_Recent_Password, ',', :defaultPassword) WHEN User_Master_Recent_Password LIKE '%,%,%' THEN CONCAT(SUBSTRING_INDEX(User_Master_Recent_Password, ',', -2), ',', :defaultPassword) ELSE CONCAT(User_Master_Recent_Password, ',', :defaultPassword) END WHERE User_Master_User_Name = :userId", 
	nativeQuery = true)
	void resetMobilepwd(@Param("userId") String userId, @Param("defaultPassword") String defaultPassword,@Param("mobileNumber") String mobileNumber);


	@Query(value = "SELECT u1.idUser_Master, u1.User_Master_User_Name, r1.Role_Master_Role_Name, u1.User_Master_CKYC_Branch_Code, " +
			"u1.User_Master_First_Name, u1.User_Master_Last_Name, u1.is_deleted, u1.User_Master_Bank_ID " +
			"FROM User_Master u1 " +
			"JOIN Role_Master r1 ON u1.User_Master_Role = r1.idRole_Master ", nativeQuery = true)
	List<Object[]> downloadList();




	// Query to count all users in User_Master table
	@Query(value = "SELECT COUNT(*) FROM User_Master", nativeQuery = true)
	int getAllUsersDownloadListCount();


	//changes done by mahesh
	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.pendencyReportDownload = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updatePendencyReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);


	//mahesh changes


	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.failedReportDownload = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateFailedReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date date);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.signInAttempt = :type  WHERE u.userName =:username and u.role !=1")
	int updatebyadminunlock(@Param("username")String username,@Param("type")int type);

	

	
	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.deleteReportDownload = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateDeleteReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);



	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.restoreReportDownload = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateRestoreReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);


	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.branchSummaryReportDownload = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateBranchSummaryReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);


	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.progressiveSummaryReportDownload = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateProgressiveSummaryReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.ckycAssignedReportDownload = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateCkycAssignedReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.pendencyReportDownloadLegal = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalPendencyReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.failedReportDownloadLegal = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalFailedReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);


	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.deleteReportDownloadLegal = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalDeleteReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);


	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.restpredReportDownloadLegal = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalRestoredReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);


	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.legalBranchSummaryReportDownloadLegal = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalBranchSummaryReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.legalProgressiveSummaryReportDownload = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalProgessiveSummaryReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.legalCkycAssignedReportDownloadLegal = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalCkycAssignedReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);


	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.signInAttempt = u.signInAttempt + 1 WHERE u.idUserMaster=:idUserMaster ")
	int updatefailedsignin(Integer idUserMaster);


	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.signInAttempt = 0 WHERE u.idUserMaster = :idUserMaster")
	int updateSuccessignin(@Param("idUserMaster") Integer idUserMaster);



	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.lastLogin=:currentDateTime WHERE u.userName=:idUserMaster ")
	int updateSuccesslogout(String idUserMaster, LocalDateTime currentDateTime);



	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.probableMatch = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateProbaleMatchReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.lapsedReportDownload = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLapsedReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.pendingCkycReport = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updatePendingCkycReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.pendingApprovalReport = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updatePendingApprovalReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.legalPendingApprovalReport = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalPendingApprovalReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.readyForBatchReport = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateReadyForBatchReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.legalReadyForBatchReport = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalReadyForBatchReportDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);

	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.userListReport = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateUserListDownload(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);
	
	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.legalPendingCkycReport = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updatelegalPendingCkyc(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);
	
	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.legalLapsedRecord = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updatelegalLapsedRecord(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);
	
	@Modifying
	@Transactional
	@Query("UPDATE UserMaster u SET u.legalProbableMatch = :currentDate WHERE u.idUserMaster = :idUserMaster")
	int updateLegalProbableMatch(@Param("idUserMaster") int idUserMaster, @Param("currentDate") Date currentDate);


	@Query(value = "SELECT COUNT(*) FROM User_Master WHERE User_Master_User_Name = :userId and User_Master_Role=1", nativeQuery = true)
	int userForAdminExist(String userId);


	@Query(value = "SELECT COUNT(*) FROM User_Master WHERE User_Master_Role = :role", nativeQuery = true)
	int userRole(String role);




}
