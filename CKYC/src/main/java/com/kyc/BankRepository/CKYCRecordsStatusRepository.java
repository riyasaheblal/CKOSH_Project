package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.kyc.Bankentity.CKYCRecordsStatus;

public interface CKYCRecordsStatusRepository  extends JpaRepository<CKYCRecordsStatus, Integer>{

	
	@Query(value = "select status_description from ckyc_records_status where status_id = :status", nativeQuery = true)
	String getStatusDesc(@Param("status") int status);
}
