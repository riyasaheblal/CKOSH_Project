package com.kyc.bankMasterRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.kyc.BankMasterentity.ResponseStage0Logs;
import com.kyc.model.BranchSummaryReportModel;

@Component
public class ResponseStage0LogsRepo /* extends JpaRepository<ResponseStage0Logs, Integer> */ {

//	@Query("SELECT r0 FROM  "+ bankName +".ResponseStage0Logs r0 WHERE r0.bankName = :bankName AND r0.batchId = :batchId AND r0.institutionCode = :insId")
//	ResponseStage0Logs getResponseStage0Details(@Param("bankName") String bankName, @Param("batchId") String batchId,
//			@Param("insId") String insId);

//	@Query(value = "SELECT * FROM ?1.ResponseStage0Logs WHERE bankName = ?2 AND batchId = ?3 AND institutionCode = ?4", nativeQuery = true)
//	ResponseStage0Logs getResponseStage0Details(String schemaName, String bankName, String batchId, String insId);

	private final JdbcTemplate jdbcTemplate;

	public ResponseStage0LogsRepo(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	// Method to fetch branch summary data using raw SQL
	public String getResponseStage0Details(String bankName, String batchId, String insId) {
	    String sql = "SELECT Response_Stage_0_File_Content FROM BankMaster.Response_Stage0_Logs WHERE Bank_Name=? AND Institution_Code=? AND Batch_ID = ? AND Response_Stage_0_Processed_Status = 'Y'";

	    try {
	        return jdbcTemplate.queryForObject(sql, String.class, bankName, insId, batchId);
	    } catch (EmptyResultDataAccessException e) {
	        return null; // Handle gracefully if no result found
	    }
	}
	
	
	public String getResponseStage1Details(String bankName, String batchId, String insId) {
	    String sql = "SELECT Response_Stage_1_Processed_Status FROM BankMaster.Response_Stage1_Logs WHERE Bank_Name=? AND Institution_Code=? AND Batch_ID = ? AND Response_Stage_1_Processed_Status = 'Y'";

	    try {
	        return jdbcTemplate.queryForObject(sql, String.class, bankName, insId, batchId);
	    } catch (EmptyResultDataAccessException e) {
	        return null; // Handle gracefully if no result found
	    }
	}
	
	
	public String getResponseStage1FilePath(String bankName, String batchId, String insId) {
	    String sql = "SELECT Response_Stage_1_File_Path FROM BankMaster.Response_Stage1_Logs WHERE Bank_Name=? AND Institution_Code=? AND Batch_ID = ? AND Response_Stage_1_Processed_Status = 'Y'";

	    try {
	        return jdbcTemplate.queryForObject(sql, String.class, bankName, insId, batchId);
	    } catch (EmptyResultDataAccessException e) {
	        return null; // Handle gracefully if no result found
	    }
	}
	
	public String getResponseStage1FileName(String bankName, String batchId, String insId) {
	    String sql = "SELECT Response_Stage_1_File_Name FROM BankMaster.Response_Stage1_Logs WHERE Bank_Name=? AND Institution_Code=? AND Batch_ID = ? AND Response_Stage_1_Processed_Status = 'Y'";

	    try {
	        return jdbcTemplate.queryForObject(sql, String.class, bankName, insId, batchId);
	    } catch (EmptyResultDataAccessException e) {
	        return null; // Handle gracefully if no result found
	    }
	}
	
	
	public String getRecordInBatches(String bankName) {
	    String sql = "SELECT record_in_batches FROM BankMaster.Bank_Master WHERE Bank_Master_Short_Name=? ";

	    try {
	        return jdbcTemplate.queryForObject(sql, String.class, bankName);
	    } catch (EmptyResultDataAccessException e) {
	        return null; // Handle gracefully if no result found
	    }
	}


}
