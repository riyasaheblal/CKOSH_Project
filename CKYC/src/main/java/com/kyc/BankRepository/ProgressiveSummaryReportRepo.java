package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.BranchSummaryReport;
import com.kyc.Bankentity.ProgressiveSummaryReport;

@Repository
public interface ProgressiveSummaryReportRepo extends JpaRepository<ProgressiveSummaryReport, Integer> {

	@Query(value = "select b  from ProgressiveSummaryReport b WHERE b.branch =:branchId")
	List<ProgressiveSummaryReport> findProgressiveSummaryByBranchssName(@Param("branchId") String branchId);

	@Query(value = "select b  from ProgressiveSummaryReport b")
	Page<ProgressiveSummaryReport> findBranchSummary_02(Pageable pageable);
	

	
	
	@Query("SELECT psr FROM ProgressiveSummaryReport psr WHERE psr.branch IN :branchIds")
	List<ProgressiveSummaryReport> findProgressiveSummaryByBranchIds(List<String> branchIds, Pageable pageable);
	
}
