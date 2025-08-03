package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.*;
import com.kyc.Bankentity.CkycPoiMapping;

public interface CkycPoiMappingRepository extends JpaRepository<CkycPoiMapping, Integer>{
	@Query(value="select ckyc_code,ckyc_description from CKYC_poi_mapping",nativeQuery = true)
	List<Object[]> poiMapping();
	
	@Query(value="select ckyc_code,document_type from CKYC_poi_mapping",nativeQuery = true)
	List<Object[]> poidoctype();
}
