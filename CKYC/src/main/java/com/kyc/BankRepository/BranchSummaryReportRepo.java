package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.BranchSummaryReport;
import com.kyc.Bankentity.Branch_Master;

@Repository
public interface BranchSummaryReportRepo extends JpaRepository<BranchSummaryReport, String> {

	@Query(value = "select *  from BranchSummaryReport", nativeQuery = true)
	List<BranchSummaryReport> findBranchSummary();

	@Query(value = "select b  from BranchSummaryReport b")
	Page<BranchSummaryReport> findBranchSummary_01(Pageable pageable);

	@Query(value = "select b  from BranchSummaryReport b WHERE b.branchId =:branchId AND b.branchName =:branchName")
	List<BranchSummaryReport> findBranchSummaryByBranchIdAdName(@Param("branchId") String branchId,
			@Param("branchName") String branchName);
	
	
	@Query(value = "select b  from BranchSummaryReport b")
	List<BranchSummaryReport> findBranchSummaryReport();
	
	
	
	@Query("SELECT br FROM BranchSummaryReport br WHERE br.branchId IN :branchIds")
    List<BranchSummaryReport> findBranchSummaryByBranchIds(@Param("branchIds") List<String> branchIds, Pageable pageable);
	
	
	

}
