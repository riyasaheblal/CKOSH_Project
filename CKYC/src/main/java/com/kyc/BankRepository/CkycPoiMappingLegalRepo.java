package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.CkycPoaMappingLegal;
import com.kyc.Bankentity.CkycPoiMappingLegal;

public interface CkycPoiMappingLegalRepo extends JpaRepository<CkycPoiMappingLegal, Integer>{

	 @Query("SELECT c.ckycDescription FROM CkycPoiMappingLegal c WHERE c.ckycCode = :constitutionType ORDER BY c.id DESC limit 1")
	   String findLastOccurrenceByCkycCode(@Param("constitutionType") String constitutionType);
	
		@Query(value="select ckyc_code,ckyc_description from CKYC_poi_mapping_legal_entity",nativeQuery = true)
		List<Object[]> poiMapping();
		
		@Query(value="select ckyc_code,document_type from CKYC_poi_mapping_legal_entity",nativeQuery = true)
		List<Object[]> poidoctype();
}
