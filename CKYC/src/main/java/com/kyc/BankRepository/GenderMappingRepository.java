package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.kyc.Bankentity.GenderMapping;

public interface GenderMappingRepository extends JpaRepository<GenderMapping , Integer> {

	@Query(value="select ckyc_code,ckyc_description from gender_mapping",nativeQuery=true)
	List<Object[]> GenderMapping();
}
