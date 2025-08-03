package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.model.ResidencyStatusMapping;

public interface ResidencyStatusMappingRepo extends JpaRepository<ResidencyStatusMapping, Integer> {

//	@Query("SELECT r FROM ResidencyStatusMapping r WHERE r.ckycId = :residentialStatus LIMIT 1")
//	ResidencyStatusMapping getResidencyStatusMapping(@Param("residentialStatus") String residentialStatus);
	
	@Query(
			  value = "SELECT * FROM ResidencyStatusMapping WHERE ckyc_id = :residentialStatus ORDER BY id ASC LIMIT 1",
			  nativeQuery = true
			)
			ResidencyStatusMapping getResidencyStatusMapping(@Param("residentialStatus") String residentialStatus);



}
