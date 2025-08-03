package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.CKYCRestoredRecordsIndividual;

public interface CKYCRestoredRecordsIndividualRepo extends JpaRepository<CKYCRestoredRecordsIndividual, Integer> {

	@Query(value = "select c from CKYCRestoredRecordsIndividual c")
	List<CKYCRestoredRecordsIndividual> restoredCIF(Pageable pageable);

	@Query(value = "select count(c) from CKYCRestoredRecordsIndividual c WHERE c.branchId IN :branchIds")
	int restoredCount(@Param("branchIds") List<String> branchIds);
	
	@Query(value = "select c from CKYCRestoredRecordsIndividual c WHERE c.branchId IN :branchIds")
	List<CKYCRestoredRecordsIndividual> restoredCIF(@Param("branchIds") List<String> branchIds, Pageable pageable);

//	@Query(value = "select count(c) from CKYCRestoredRecordsIndividual c")
//	int restoredCount();

}
