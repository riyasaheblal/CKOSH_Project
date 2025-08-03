package com.kyc.BankRepository;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.kyc.model.BranchSummaryReportModel;
import com.kyc.model.CkycAssignedDownload;
import com.kyc.model.DeleteReportModel;
import com.kyc.model.FailedReportDownload;
import com.kyc.model.LapsedRecordExccel;
import com.kyc.model.LegalBranchSummaryModel;
import com.kyc.model.LegalCkycAssignedDownload;
import com.kyc.model.LegalFailedReport;
import com.kyc.model.LegalPendencyReport;
import com.kyc.model.PendencyReportDownload;
import com.kyc.model.PendingCkycAssignedDownload;
import com.kyc.model.PendingCkycModel;
import com.kyc.model.ProbableMatchModel;
import com.kyc.model.ProgressiveSummaryModel;
import com.kyc.model.UserManagementModel;

@Component
public class ExcelRepo {

    private final JdbcTemplate jdbcTemplate;

	@Autowired
	public ExcelRepo(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// Method to fetch branch summary data using raw SQL
	public List<BranchSummaryReportModel> findAllBranchSummaryReports() {
		String sql = "SELECT Branch_id, Branch_Name, PendingNewRecords, DeletedCIF, PendingforApproval, CKYCProcessing, BatchGenerated, "
				+ "FailedRecord, CKYCNumberAssigned, Awaiting_CKYCNumber FROM BranchSummaryReport";

		// Using BeanPropertyRowMapper to map result to BranchSummaryReportModel
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BranchSummaryReportModel.class));
	}

	public List<ProgressiveSummaryModel> findProgressiveSummary() {
		String sql = "SELECT id, branch, t1_approved_count, t2_approved_Count from Status";

		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ProgressiveSummaryModel.class));
	}

	public List<PendencyReportDownload> downloadPendencyReport() {
		String sql = "SELECT \r\n"
				+ "    customer_id, \r\n"
				+ "    branch_id, \r\n"
				+ "    CONCAT(\r\n"
				+ "        IFNULL(fullname->>'$.prefix', ''), ' ',\r\n"
				+ "        IFNULL(fullname->>'$.firstName', ''), ' ',\r\n"
				+ "        IFNULL(fullname->>'$.middleName', ''), ' ',\r\n"
				+ "        IFNULL(fullname->>'$.lastName', '')\r\n"
				+ "    ) AS Full_Name,\r\n"
				+ "    CreateDt\r\n"
				+ "FROM ckyc_data\r\n"
				+ "WHERE status IN (1, 2) \r\n"
				+ "ORDER BY branch_id;\r\n"
				+ "";

		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PendencyReportDownload.class));

	}
	
	
	public List<PendencyReportDownload> downloadPendencyReportForCheckerMaker(String branchId) {
		String sql = "SELECT\r\n"
				+ "            customer_id,\r\n"
				+ "            branch_id,\r\n"
				+ "	           CONCAT(\r\n"
				+ "                  IFNULL(fullname->>'$.prefix', ''), ' ',\r\n"
				+ "				     IFNULL(fullname->>'$.firstName', ''), ' ',\r\n"
				+ "				     IFNULL(fullname->>'$.middleName', ''), ' ',\r\n"
				+ "				     IFNULL(fullname->>'$.lastName', '')\r\n"
				+ "	 ) AS Full_Name,\r\n"
				+ "	 CreateDt\r\n"
				+ "\r\n"
				+ "FROM ckyc_data WHERE branch_id = ? AND  status IN (1, 2) order by branch_id";

		//return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PendencyReportDownload.class));
		
		 return jdbcTemplate.query(
		            sql,
		            new Object[]{branchId}, // Pass the fromDate and toDate parameters
		            new BeanPropertyRowMapper<>(PendencyReportDownload.class)
		    );

	}
	
	
	
	
	
	public List<FailedReportDownload> failedReportDownload() {
	    String sql = "SELECT "
	            + "    customer_id, "
	            + "    branch_id, "
	            + "    CONCAT( "
	            + "        IFNULL(fullname->>'$.prefix', ''), ' ', "
	            + "        IFNULL(fullname->>'$.firstName', ''), ' ', "
	            + "        IFNULL(fullname->>'$.middleName', ''), ' ', "
	            + "        IFNULL(fullname->>'$.lastName', '') "
	            + "    ) AS Full_Name, "
	            + "    errordetails "
	            + "FROM ckyc_data "
	            + "WHERE status IN (9) "
	            + "ORDER BY branch_id";

	    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(FailedReportDownload.class));
	}

	
	
	public List<FailedReportDownload> failedReportDownloadForCheckerMaker(String branchId) {
	    String sql = "SELECT "
	            + "    customer_id, "
	            + "    branch_id, "
	            + "    CONCAT( "
	            + "        IFNULL(fullname->>'$.prefix', ''), ' ', "
	            + "        IFNULL(fullname->>'$.firstName', ''), ' ', "
	            + "        IFNULL(fullname->>'$.middleName', ''), ' ', "
	            + "        IFNULL(fullname->>'$.lastName', '') "
	            + "    ) AS Full_Name, "
	            + "    errordetails "
	            + "FROM ckyc_data "
	            + "WHERE branch_id = ? AND status IN (9) "
	            + "ORDER BY branch_id";

	    return jdbcTemplate.query(
	            sql,
	            new Object[]{branchId}, // Pass the branchId parameter
	            new BeanPropertyRowMapper<>(FailedReportDownload.class)
	    );
	}

	
	
	public List<CkycAssignedDownload> ckycAssignedDownload(String fromDate, String toDate) {
	    // SQL query with IFNULL to handle potential NULL values in fullname fields
	    String sql = "SELECT " +
	            "    customer_id, " +
	            "    branch_id, " +
	            "    customer_contactInfo->>'$.mobileNo' AS mobileNo, " +
	            "    CONCAT(" +
	            "        IFNULL(fullname->>'$.prefix', ''), ' ', " +
	            "        IFNULL(fullname->>'$.firstName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.middleName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.lastName', '') " +
	            "    ) AS Full_Name, " +
	            "    ckyc_number, " +
	            "    sys_referenceNo, " +
	            "    COALESCE(response_one_time, periodic_response_upload_date) AS response_time " +
	            "FROM ckyc_data " +
	            "WHERE status = 8 " +
	            "AND response_one_time BETWEEN ? AND ? " + // Use placeholders for dates
	            "ORDER BY branch_id";

	    // Execute the query with fromDate and toDate parameters
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{fromDate, toDate}, // Pass the fromDate and toDate parameters
	            new BeanPropertyRowMapper<>(CkycAssignedDownload.class)
	    );
	}
	
	
	public List<CkycAssignedDownload> ckycAssignedDownloadForBranch(String branchId, String fromDate, String toDate) {
	    // SQL query with IFNULL to handle potential NULL values in fullname fields
	    String sql = "SELECT " +
	            "    customer_id, " +
	            "    branch_id, " +
	            "    customer_contactInfo->>'$.mobileNo' AS mobileNo, " +
	            "    CONCAT(" +
	            "        IFNULL(fullname->>'$.prefix', ''), ' ', " +
	            "        IFNULL(fullname->>'$.firstName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.middleName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.lastName', '') " +
	            "    ) AS Full_Name, " +
	            "    ckyc_number, " +
	            "    sys_referenceNo, " +
	            "    COALESCE(response_one_time, periodic_response_upload_date) AS response_time " +
	            "FROM ckyc_data " +
	            "WHERE status = 8 " +
	            "AND branch_id = ? AND response_one_time BETWEEN ? AND ?";

	    // Execute the query with fromDate and toDate parameters
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{branchId, fromDate, toDate}, // Pass the fromDate and toDate parameters
	            new BeanPropertyRowMapper<>(CkycAssignedDownload.class)
	    );
	}

	
	
	public List<CkycAssignedDownload> ckycAssignedDownloadByBranchId(String branchId) {
	    // SQL query with IFNULL to handle potential NULL values in fullname fields
	    String sql = "SELECT " +
	            "    customer_id, " +
	            "    branch_id, " +
	            "    customer_contactInfo->>'$.mobileNo' AS mobileNo, " +
	            "    CONCAT(" +
	            "        IFNULL(fullname->>'$.prefix', ''), ' ', " +
	            "        IFNULL(fullname->>'$.firstName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.middleName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.lastName', '') " +
	            "    ) AS Full_Name, " +
	            "    ckyc_number, " +
	            "    sys_referenceNo, " +
	            "    COALESCE(response_one_time, periodic_response_upload_date) AS response_time " +
	            "FROM ckyc_data " +
	            "WHERE status = 8 AND branch_id = ?";  // Use a placeholder for the branchId

	    // Execute the query with the provided branchId parameter
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{branchId},  // Pass the parameter for branchId
	            new BeanPropertyRowMapper<>(CkycAssignedDownload.class)
	    );
	}

	
	
	
	
	
	public List<PendingCkycAssignedDownload> penddingCkycAssignedDownloadByBranchId(String branchId) {
	    // SQL query with IFNULL to handle potential NULL values in fullname fields
	    String sql = "SELECT " +
	            "    customer_id, " +
	            "    branch_id, " +
	            "    customer_contactInfo->>'$.mobileNo' AS mobileNo, " +
	            "    CONCAT(" +
	            "        IFNULL(fullname->>'$.prefix', ''), ' ', " +
	            "        IFNULL(fullname->>'$.firstName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.middleName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.lastName', '') " +
	            "    ) AS Full_Name, " +
	            "    sys_referenceNo, " +
	            "    COALESCE(response_one_time, periodic_response_upload_date) AS response_time " +
	            "FROM ckyc_data " +
	            "WHERE status = 10 AND branch_id = ?";  // Use a placeholder for the branchId

	    // Execute the query with the provided branchId parameter
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{branchId},  // Pass the parameter for branchId
	            new BeanPropertyRowMapper<>(PendingCkycAssignedDownload.class)
	    );
	}

	
	
	public List<PendingCkycAssignedDownload> penddingCkycAssignedDownloadByDateWise(String fromDate, String toDate) {
	    // SQL query with IFNULL to handle potential NULL values in fullname fields
	    String sql = "SELECT " +
	            "    customer_id, " +
	            "    branch_id, " +
	            "    customer_contactInfo->>'$.mobileNo' AS mobileNo, " +
	            "    CONCAT(" +
	            "        IFNULL(fullname->>'$.prefix', ''), ' ', " +
	            "        IFNULL(fullname->>'$.firstName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.middleName', ''), ' ', " +
	            "        IFNULL(fullname->>'$.lastName', '') " +
	            "    ) AS Full_Name, " +
	            "    sys_referenceNo, " +
	            "    COALESCE(response_one_time, periodic_response_upload_date) AS response_time " +
	            "FROM ckyc_data " +
	            "WHERE status = 10 " +
	            "AND response_one_time BETWEEN ? AND ? " + // Use placeholders for dates
	            "ORDER BY branch_id";

	    // Execute the query with fromDate and toDate parameters
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{fromDate, toDate}, // Pass the fromDate and toDate parameters
	            new BeanPropertyRowMapper<>(PendingCkycAssignedDownload.class)
	    );
	}


	
	
	
	public List<CkycAssignedDownload> ckycAssignedDownloadByDateWiseAndBranchId(String fromDate, String toDate, String branchId) {
	    // SQL query with placeholders for fromDate and toDate
	    String sql = "SELECT " +
	            "    customer_id, " +
	            "    branch_id, " +
	            "    customer_contactInfo->>'$.mobileNo' AS mobileNo, " +
	            "    CONCAT(" +
	            "        fullname->>'$.prefix', ' ', " +
	            "        fullname->>'$.firstName', ' ', " +
	            "        fullname->>'$.middleName', ' ', " +
	            "        fullname->>'$.lastName' " +
	            "    ) AS Full_Name, " +
	            "    ckyc_number, " +
	            "    sys_referenceNo, " +
	            "    COALESCE(response_one_time, periodic_response_upload_date) AS response_time " +
	            "FROM ckyc_data " +
	            "WHERE status = 8 " +
	            "AND branch_id = ? AND response_one_time BETWEEN ? AND ?";

	    // Execute the query with fromDate and toDate parameters
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{branchId, fromDate, toDate}, // Pass the fromDate and toDate parameters
	            new BeanPropertyRowMapper<>(CkycAssignedDownload.class)
	    );
	}
	
	
	

	
	
	
	
	
	public List<PendingCkycAssignedDownload> penddingCkycAssignedDownloadByDateWiseAndBranchId(String fromDate, String toDate, String branchId) {
	    // SQL query with placeholders for fromDate and toDate
	    String sql = "SELECT " +
	            "    customer_id, " +
	            "    branch_id, " +
	            "    customer_contactInfo->>'$.mobileNo' AS mobileNo, " +
	            "    CONCAT(" +
	            "        fullname->>'$.prefix', ' ', " +
	            "        fullname->>'$.firstName', ' ', " +
	            "        fullname->>'$.middleName', ' ', " +
	            "        fullname->>'$.lastName' " +
	            "    ) AS Full_Name, " +
	            "    sys_referenceNo, " +
	            "    COALESCE(response_one_time, periodic_response_upload_date) AS response_time " +
	            "FROM ckyc_data " +
	            "WHERE status = 10 " +
	            "AND branch_id = ? AND response_one_time BETWEEN ? AND ?";

	    // Execute the query with fromDate and toDate parameters
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{branchId, fromDate, toDate}, // Pass the fromDate and toDate parameters
	            new BeanPropertyRowMapper<>(PendingCkycAssignedDownload.class)
	    );
	}
	
	//legal ckyc assigned
	public List<LegalCkycAssignedDownload> legalCkycAssignedDownloadByDateWiseAndBranchId(String fromDate, String toDate, String branchId) {
	    // SQL query with placeholders for fromDate and toDate
	    String sql = "SELECT \r\n"
	    		+ "    customer_id, \r\n"
	    		+ "    branch_id,\r\n"
	    		+ "    customer_contactInfo->>'$.mobileNo2' AS mobileNo,\r\n"
	    		+ "    fullname->>'$.legalentityname' AS fullName,\r\n"
	    		+ "    ckyc_number,\r\n"
	    		+ "    sys_referenceNo,\r\n"
	    		+ "   COALESCE(periodic_response_upload_date, response_one_time ) AS response_time\r\n"
	    		+ "FROM ckyc_data_relatedcustomer\r\n"
	    		+ "WHERE status =8 " +
	    		"AND branch_id = ? AND response_one_time BETWEEN ? AND ?";;

	    // Execute the query with fromDate and toDate parameters
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{branchId, fromDate, toDate}, // Pass the fromDate and toDate parameters
	            new BeanPropertyRowMapper<>(LegalCkycAssignedDownload.class)
	    );
	}
	
	
	
	
	
	public List<LegalCkycAssignedDownload> legalckycAssignedDownloadByBranchId(String branchId) {
	    // SQL query with placeholders for fromDate and toDate
	    String sql = "SELECT \r\n"
	    		+ "    customer_id, \r\n"
	    		+ "    branch_id,\r\n"
	    		+ "    customer_contactInfo->>'$.mobileNo2' AS mobileNo,\r\n"
	    		+ "    fullname->>'$.legalentityname' AS fullName,\r\n"
	    		+ "    ckyc_number,\r\n"
	    		+ "    sys_referenceNo,\r\n"
	    		+ "   COALESCE(periodic_response_upload_date, response_one_time ) AS response_time\r\n"
	    		+ "FROM ckyc_data_relatedcustomer\r\n"
	    		+ "WHERE status =8 " +
	    		"AND branch_id = ?";;

	    // Execute the query with fromDate and toDate parameters
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{branchId}, // Pass the fromDate and toDate parameters
	            new BeanPropertyRowMapper<>(LegalCkycAssignedDownload.class)
	    );
	}
	
	
	
	
	public List<LegalCkycAssignedDownload> legalckycAssignedDownload(String fromDate, String toDate) {
	    // SQL query with placeholders for fromDate and toDate
	    String sql = "SELECT \r\n"
	    		+ "    customer_id, \r\n"
	    		+ "    branch_id,\r\n"
	    		+ "    customer_contactInfo->>'$.mobileNo2' AS mobileNo,\r\n"
	    		+ "    fullname->>'$.legalentityname' AS fullName,\r\n"
	    		+ "    ckyc_number,\r\n"
	    		+ "    sys_referenceNo,\r\n"
	    		+ "   COALESCE(periodic_response_upload_date, response_one_time ) AS response_time\r\n"
	    		+ "FROM ckyc_data_relatedcustomer\r\n"
	    		+ "WHERE status =8 " +
	    		"AND response_one_time BETWEEN ? AND ?";;

	    // Execute the query with fromDate and toDate parameters
	    return jdbcTemplate.query(
	            sql,
	            new Object[]{fromDate, toDate}, // Pass the fromDate and toDate parameters
	            new BeanPropertyRowMapper<>(LegalCkycAssignedDownload.class)
	    );
	}
	
	
	public List<UserManagementModel> useManagement(){
		String sql = "SELECT \r\n"
				+ "    ROW_NUMBER() OVER (ORDER BY User_Master_Role) AS Serial_Number,\r\n"
				+ "    User_Master_User_Name,\r\n"
				+ "    CASE \r\n"
				+ "        WHEN User_Master_Role = 1 THEN 'Admin'\r\n"
				+ "        WHEN User_Master_Role = 50 THEN 'Branch Checker'\r\n"
				+ "        WHEN User_Master_Role = 40 THEN 'Branch Maker'\r\n"
				+ "        WHEN User_Master_Role = 2 THEN 'Viewer'\r\n"
				+ "        WHEN User_Master_Role = 3 THEN 'CPC Checker'\r\n"
				+ "        WHEN User_Master_Role = 4 THEN 'CPC Maker'\r\n"
				+ "        ELSE 'Unknown Role'  -- Optional, in case there are other values in User_Master_Role\r\n"
				+ "    END AS User_Role,\r\n"
				+ "    User_Master_Branch,\r\n"
				+ "    CONCAT(User_Master_First_Name, ' ', User_Master_Last_Name) AS Full_Name,\r\n"
				+ "    CASE \r\n"
				+ "        WHEN is_deleted = 'Y' THEN 'INACTIVE'\r\n"
				+ "        WHEN is_deleted = 'N' THEN 'ACTIVE'\r\n"
				+ "        ELSE 'UNKNOWN'  -- Optional, in case there are other values in is_deleted\r\n"
				+ "    END AS Status\r\n"
				+ "FROM \r\n"
				+ "    User_Master order by User_Master_Role ;" ;
		
		
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(UserManagementModel.class));
	}
	
	
	//query for probable match
	
	
	public List<ProbableMatchModel> probableMatchExcel() {
	    String sql = "select \r\n"
	            + "     id, \r\n"
	            + "     customer_id,\r\n"
	            + "     branch_id,\r\n"
	            + "      CONCAT(\r\n"
	            + "        IFNULL(fullname->>'$.prefix', ''), ' ', \r\n"
	            + "        IFNULL(fullname->>'$.firstName', ''), ' ', \r\n"
	            + "        IFNULL(fullname->>'$.middleName', ''), ' ', \r\n"
	            + "        IFNULL(fullname->>'$.lastName', '')\r\n"
	            + "    ) AS Full_Name,\r\n"
	            + "    periodic_response_upload_date, \r\n"
	            + "    sys_referenceNo \r\n"
	            + "FROM  ckyc_data \r\n"
	            + "WHERE Record_status = 4 \r\n"
	            + "AND periodic_response_upload_date >= date_sub(now(), interval 8 day);\r\n";
	    
	    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ProbableMatchModel.class));
	}

	
	
	//legal branch summary report
	
	public List<LegalBranchSummaryModel> legalBranchSummary(){
		String sql = "select \r\n"
				+ "      Branch_id,\r\n"
				+ "      Branch_Name,\r\n"
				+ "      PendingNewRecords,\r\n"
				+ "      DeletedCIF,\r\n"
				+ "      PendingforApproval,\r\n"
				+ "      CKYCProcessing,\r\n"
				+ "      BatchGenerated,\r\n"
				+ "      FailedRecord,\r\n"
				+ "      CKYCNumberAssigned,\r\n"
				+ "      Awaiting_CKYCNumber\r\n"
				+ "      \r\n"
				+ "FROM BranchSummaryReport_Legal;" ;
		
		
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(LegalBranchSummaryModel.class));
	}
	//legal pendency report
	public List<LegalPendencyReport> legalPendencyReport(){
		String sql = "select \r\n"
				+ "     customer_id,\r\n"
				+ "     branch_id,\r\n"
				+ "     fullname->>'$.legalentityname' AS fullName,\r\n"
				+ "     CreateDt FROM\r\n"
				+ "     \r\n"
				+ "ckyc_data_relatedcustomer where status in (1,2) AND legal_type = 'M' order by branch_id;\r\n"
				+ "" ;
		
		
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(LegalPendencyReport.class));
	}
	
	
	//legal failed report
	
	public List<LegalFailedReport> legalFailedReport(){
		String sql = "select \r\n"
				+ "     customer_id,\r\n"
				+ "     branch_id,\r\n"
				+ "     fullname->>'$.legalentityname' AS fullName,\r\n"
				+ "     errordetails FROM\r\n"
				+ "     \r\n"
				+ "ckyc_data_relatedcustomer where status in (9) AND legal_type = 'M' order by branch_id;\r\n"
				+ "" ;
		
		
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(LegalFailedReport.class));
	}
	
	//lapsed record
	
	public List<LapsedRecordExccel> lapsedRecordExcel(){
		String sql = "SELECT \r\n"
				+ "    branch_id,\r\n"
				+ "    customer_id,\r\n"
				+ "    CONCAT(\r\n"
				+ "        IFNULL(fullname->>'$.prefix', ''), ' ', \r\n"
				+ "        IFNULL(fullname->>'$.firstName', ''), ' ', \r\n"
				+ "        IFNULL(fullname->>'$.middleName', ''), ' ', \r\n"
				+ "        IFNULL(fullname->>'$.lastName', '')\r\n"
				+ "    ) AS Full_Name, \r\n"
				+ "    ckyc_datacol1\r\n"
				+ "FROM \r\n"
				+ "    ckyc_data c\r\n"
				+ "WHERE \r\n"
				+ "    (\r\n"
				+ "        c.status = 5 AND \r\n"
				+ "        CAST(c.ckyc_datacol1 AS UNSIGNED) <= \r\n"
				+ "        (\r\n"
				+ "            SELECT \r\n"
				+ "                MAX(TRIM(LEADING '0' FROM b.Batch_ID)) AS batch \r\n"
				+ "            FROM \r\n"
				+ "                Batch_Details b\r\n"
				+ "            WHERE \r\n"
				+ "                STR_TO_DATE(b.created_at, '%d-%m-%Y') < DATE_SUB(NOW(), INTERVAL 1 MONTH)\r\n"
				+ "        )\r\n"
				+ "    )\r\n"
				+ "    OR \r\n"
				+ "    (c.status = 10 AND c.record_status = 2)\r\n"
				+ "    OR \r\n"
				+ "    (c.status = 10 AND c.Record_status = 4)\r\n"
				+ "    OR \r\n"
				+ "    (c.status = 10 AND STR_TO_DATE(c.response_one_time, '%Y-%m-%d') < DATE_SUB(NOW(), INTERVAL 1 MONTH));\r\n"
				+ "" ;
		
		
		return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(LapsedRecordExccel.class));
	}
	
	public List<LapsedRecordExccel> lapsedRecordExcelByBranchId(String branchId) {
	    String sql = "SELECT \r\n"
	    		+ "    branch_id,\r\n"
	    		+ "    customer_id,\r\n"
	    		+ "    TRIM(CONCAT(\r\n"
	    		+ "        IFNULL(fullname->>'$.prefix', ''), ' ', \r\n"
	    		+ "        IFNULL(fullname->>'$.firstName', ''), ' ', \r\n"
	    		+ "        IFNULL(fullname->>'$.middleName', ''), ' ', \r\n"
	    		+ "        IFNULL(fullname->>'$.lastName', '')\r\n"
	    		+ "    )) AS Full_Name, \r\n"
	    		+ "    ckyc_datacol1\r\n"
	    		+ "FROM \r\n"
	    		+ "    ckyc_data c\r\n"
	    		+ "WHERE \r\n"
	    		+ "    branch_id = ? \r\n"
	    		+ "    AND (\r\n"
	    		+ "        (c.status = 5 \r\n"
	    		+ "        AND CAST(c.ckyc_datacol1 AS UNSIGNED) <= (\r\n"
	    		+ "            SELECT \r\n"
	    		+ "                MAX(TRIM(LEADING '0' FROM b.Batch_ID)) AS batch \r\n"
	    		+ "            FROM \r\n"
	    		+ "                Batch_Details b\r\n"
	    		+ "            WHERE \r\n"
	    		+ "                STR_TO_DATE(b.created_at, '%d-%m-%Y') < DATE_SUB(NOW(), INTERVAL 1 MONTH)\r\n"
	    		+ "        ))\r\n"
	    		+ "        OR (c.status = 10 AND c.record_status = 2)\r\n"
	    		+ "        OR (c.status = 10 AND c.record_status = 4)\r\n"
	    		+ "        OR (c.status = 10 AND STR_TO_DATE(c.response_one_time, '%Y-%m-%d') < DATE_SUB(NOW(), INTERVAL 1 MONTH))\r\n"
	    		+ "    );\r\n"
	    		;

	    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(LapsedRecordExccel.class), branchId);
	}

	
	

	
	//delete record
	
	public List<DeleteReportModel> deleteCIFReport() {
	    String sql = "SELECT \r\n"
	            + "     id, \r\n"
	            + "     customer_id, \r\n"
	            + "     branch_id, \r\n"
	            + "     CONCAT(\r\n"
	            + "        IFNULL(fullname->>'$.prefix', ''), ' ', \r\n"
	            + "        IFNULL(fullname->>'$.firstName', ''), ' ', \r\n"
	            + "        IFNULL(fullname->>'$.middleName', ''), ' ', \r\n"
	            + "        IFNULL(fullname->>'$.lastName', '')\r\n"
	            + "    ) AS Full_Name \r\n"
	            + "FROM ckyc_data \r\n"
	            + "WHERE status = 11";
	    
	    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(DeleteReportModel.class));
	}
	
	
	public List<PendingCkycModel> pendingCkyc() {
        String sql = "SELECT " +
                "id, " +
                "customer_id, " +
                "branch_id, " +
                "CONCAT(" +
                "IFNULL(fullname->>'$.prefix', ''), ' ', " +
                "IFNULL(fullname->>'$.firstName', ''), ' ', " +
                "IFNULL(fullname->>'$.middleName', ''), ' ', " +
                "IFNULL(fullname->>'$.lastName', '')" +
                ") AS Full_Name, " +
                "IFNULL(customer_contactInfo->>'$.mobileNo', 'N/A') AS mobileNo, " +  // Extract mobileNo from JSON safely
                "sys_referenceNo, " +
                "response_one_time " +
                "FROM ckyc_data " +
                "WHERE status = 10 order by branch_id";

        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PendingCkycModel.class));
    }
	
	
	public List<PendingCkycModel> pendingCkycByBranchId(String branchId) {
	    String sql = "SELECT " +
	            "id, " +
	            "customer_id, " +
	            "branch_id, " +
	            "CONCAT(" +
	            "IFNULL(fullname->>'$.prefix', ''), ' ', " +
	            "IFNULL(fullname->>'$.firstName', ''), ' ', " +
	            "IFNULL(fullname->>'$.middleName', ''), ' ', " +
	            "IFNULL(fullname->>'$.lastName', '')" +
	            ") AS fullName, " +  // Ensure alias matches Java field
	            "IFNULL(customer_contactInfo->>'$.mobileNo', 'N/A') AS mobileNo, " +  
	            "IFNULL(sys_referenceNo, 'N/A') AS sysReferenceNo, " +
	            "response_one_time AS responseOneTime " +
	            "FROM ckyc_data " +
	            "WHERE status = 10 AND branch_id = ?";  // Use '?' as a placeholder for parameters

	    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PendingCkycModel.class), branchId);
	}
	
	
	public List<PendingCkycModel> pendingCkycByDateWise(String fromDate, String toDate) {
	    String sql = "SELECT " +
	            "id, " +
	            "customer_id, " +
	            "branch_id, " +
	            "CONCAT(" +
	            "IFNULL(fullname->>'$.prefix', ''), ' ', " +
	            "IFNULL(fullname->>'$.firstName', ''), ' ', " +
	            "IFNULL(fullname->>'$.middleName', ''), ' ', " +
	            "IFNULL(fullname->>'$.lastName', '')" +
	            ") AS fullName, " +  
	            "IFNULL(customer_contactInfo->>'$.mobileNo', 'N/A') AS mobileNo, " +  
	            "IFNULL(sys_referenceNo, 'N/A') AS sysReferenceNo, " +
	            "response_one_time AS responseOneTime " +
	            "FROM ckyc_data " +
	            "WHERE status = 10 " +
	            "AND response_one_time BETWEEN ? AND ?";  // Using '?' for parameter placeholders

	    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PendingCkycModel.class), fromDate, toDate);
	}



	

}
