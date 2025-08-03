package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.CkycPoaMappingLegal;

public interface CkycPoaMappingLegalRepo extends JpaRepository<CkycPoaMappingLegal, Integer>{

	 @Query("SELECT c.ckycDescription FROM CkycPoaMappingLegal c WHERE c.ckycId = :constitutionType ORDER BY c.id DESC limit 1")
	   String findLastOccurrenceByCkycCode(@Param("constitutionType") String constitutionType);
	 	 

	 @Query(value="SELECT distinct(ckyc_id),ckyc_description FROM ckyc_poa_mapping_legal_entity",nativeQuery = true)
		List<Object[]> getCERSAI_POA_Mapping();
		
		@Query(value="SELECT distinct(ckyc_id),document_type FROM ckyc_poa_mapping_legal_entity",nativeQuery = true)
		List<Object[]> getpoadoc();
	
}
