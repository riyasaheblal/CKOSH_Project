package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.kyc.Bankentity.BranchSummaryReportLegal;

public interface BranchSummaryReportLegalRepo extends JpaRepository<BranchSummaryReportLegal, String> {

	@Query("SELECT brl FROM BranchSummaryReportLegal brl WHERE brl.branchId IN :branchIds")
	List<BranchSummaryReportLegal> findBranchSummaryLegalByBranchIds(List<String> branchIds, Pageable pageable);

}
