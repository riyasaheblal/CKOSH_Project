package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.ResponseStage1Logs;
import com.kyc.Bankentity.ResponseUploadlogs;
@Repository
public interface ResponseUploadlogsRepo extends JpaRepository<ResponseUploadlogs, Integer>{
	
	@Query(value = "select * from ResponseUploadlogs where responsefilename =  :fileName", nativeQuery = true)
	ResponseUploadlogs getExistingFile(@Param("fileName") String fileName);
}
