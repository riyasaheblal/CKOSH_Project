package com.kyc.BankRepository;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.FIReconResponse;


public interface FIReconResponseRepo extends JpaRepository<FIReconResponse, Integer> {
    
	@Query("SELECT f FROM  FIReconResponse f ORDER BY id DESC")
	List<FIReconResponse> findFIReconDetails(@Param("start") int start, @Param("length") int length, Pageable pageable);

	@Query("SELECT f FROM FIReconResponse f WHERE id = :id")
	FIReconResponse findFIReconDetailsById(@Param("id") Integer id);

	@Query("SELECT count(*) f FROM FIReconResponse")
	int countOfReconDetails();
	
	@Query("SELECT count(*) f FROM FIReconResponse WHERE responseDate BETWEEN :fromDate AND :toDate")
	int countOfReconDetailsDateWise(@Param("fromDate") LocalDate startDate, 
		    @Param("toDate") LocalDate endDate);
	
	@Query("SELECT f FROM FIReconResponse f WHERE responseDate BETWEEN :fromDate AND :toDate")
	List<FIReconResponse> findFIReconDetailsDateWise(
	    @Param("fromDate") LocalDate startDate, 
	    @Param("toDate") LocalDate endDate, 
	    Pageable pageable
	);


}
