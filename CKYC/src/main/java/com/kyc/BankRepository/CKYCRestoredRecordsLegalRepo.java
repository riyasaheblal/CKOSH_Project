package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.CKYCRestoredRecordsLegal;

public interface CKYCRestoredRecordsLegalRepo extends JpaRepository<CKYCRestoredRecordsLegal, Integer> {

	@Query(value = "select c from CKYCRestoredRecordsLegal c")
	List<CKYCRestoredRecordsLegal> restoredLegalCIF(Pageable pageable);

	@Query(value = "select count(c) from CKYCRestoredRecordsLegal c WHERE c.branchId IN :branchIds")
	int legalrestoredCount(@Param("branchIds") List<String> branchIds);
   
	@Query(value = "select c from CKYCRestoredRecordsLegal c WHERE c.branchId IN :branchIds")
	List<CKYCRestoredRecordsLegal> restoredLegalCIF(@Param("branchIds") List<String> branchIds, Pageable pageable);



}
