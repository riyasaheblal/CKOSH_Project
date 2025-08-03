package com.kyc.BankRepository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.FIReconReports;
import com.kyc.Bankentity.FIReconResponse;

public interface FIReconReportsRepo extends JpaRepository<FIReconReports, Integer> {
	
	@Query("SELECT fr FROM  FIReconReports fr ORDER BY id DESC")
	List<FIReconReports> findFIReconReportsDetails(@Param("start") int start, @Param("length") int length, Pageable pageable);

	@Query("SELECT fr FROM FIReconReports fr WHERE id = :id")
	FIReconReports findFIReconReportsDetailsById(@Param("id") Integer id);

	@Query("SELECT count(*) fr FROM FIReconReports")
	int countOfReconReportsDetails();
	
	@Query("SELECT count(*) fr FROM FIReconReports WHERE reconDate BETWEEN :fromDate AND :toDate")
	int countOfReconReportsDetailsDateWise(@Param("fromDate") Date startDate, 
		    @Param("toDate") Date endDate);
	
	@Query("SELECT fr FROM FIReconReports fr WHERE reconDate BETWEEN :fromDate AND :toDate")
	List<FIReconReports> findFIReconReportsDetailsDateWise(
	    @Param("fromDate") Date startDate, 
	    @Param("toDate") Date endDate, 
	    Pageable pageable
	);

}
