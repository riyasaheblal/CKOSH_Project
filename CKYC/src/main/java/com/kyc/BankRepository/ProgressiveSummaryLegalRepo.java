package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.kyc.Bankentity.ProgressiveSummaryLegal;

public interface ProgressiveSummaryLegalRepo extends JpaRepository<ProgressiveSummaryLegal, Integer>{

	
	@Query("SELECT psrl FROM ProgressiveSummaryLegal psrl WHERE psrl.branch IN :branchIds")
	List<ProgressiveSummaryLegal> findLegalProgressiveSummaryByBranchIds(List<String> branchIds, Pageable pageable);

}
