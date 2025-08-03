package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.kyc.Bankentity.CkycPoaMapping;

public interface CkycPoaMappingRepository extends JpaRepository<CkycPoaMapping, Integer>{
	
	@Query(value="SELECT distinct(ckyc_id),ckyc_description FROM ckyc_poa_mapping",nativeQuery = true)
	List<Object[]> getCERSAI_POA_Mapping();
	
	@Query(value="SELECT distinct(ckyc_id),document_type FROM ckyc_poa_mapping",nativeQuery = true)
	List<Object[]> getpoadoc();
}
