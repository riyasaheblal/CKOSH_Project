package com.kyc.BankRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.kyc.Bankentity.AddCkycNoFileLog;


//created by riya 05/12/2024

@Repository
public interface AddCkycNoFileLogRepository extends JpaRepository<AddCkycNoFileLog, Integer> {

	@Modifying
	@Transactional
	@Query(value = "INSERT INTO add_ckyc_no_file_log (filename, fileuploadtime) " +
	               "VALUES (:filename, :fileuploadtime)", nativeQuery = true)
	int insertFileUploadData(
	        @Param("filename") String filename,
	        @Param("fileuploadtime") Timestamp fileuploadtime
	);


    @Modifying
    @Transactional
    @Query(value = "UPDATE add_ckyc_no_file_log " +
                   "SET successcount = ?1, failcount = ?2, totalcount = ?3 " +
                   "WHERE filename = ?4", nativeQuery = true)
    int updateFileUploadDataCountDetails(
            String successCount,
            String failCount,
            String totalCount,
            String filename
    );
    
    

}
