package com.kyc.BankRepository;

import java.sql.Timestamp;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CKYC_Customer_legal;

import jakarta.transaction.Transactional;

/**
 *
 * @author santosh.r
 */

@Repository
public interface LEFailedRecordsRepository extends JpaRepository<CKYC_Customer_legal, Integer> {
	// querry is used to fetch the legal failed customer detail for ckyc
	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.customerId =:#{#customer.customerId} and c.branchId = :#{#customer.branchId} and c.recordType = :#{#customer.recordType} ")
	List<CKYC_Customer_legal> findbycifBranch(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] statusArray);

	// for type 2 if user search the customer by date
	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.responseOneTime between :start_Date and :end_Date")
	List<CKYC_Customer_legal> findFailedRecordsByDate(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] statusArray, @Param("start_Date") LocalDateTime start_Date,
			@Param("end_Date") LocalDateTime end_Date, Pageable pageable);

	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.actionDate between :start_Date and :end_Date")
	int findBranchCountall(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	// for admin, if admin search by customer id
	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.customerId =:#{#customer.customerId}")
	List<CKYC_Customer_legal> findbycif(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] statusArray);

	// for admin if admin search by date
	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.responseOneTime between :startDate and :endDate")
	List<CKYC_Customer_legal> findFailedRecodsByAdmin(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] status, @Param("startDate") LocalDateTime startDate,
			@Param("endDate") LocalDateTime endDate, Pageable pageable);

	// for admin if admin search by date count
	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.responseOneTime between :startDate and :endDate")
	int findFailedRecodsCountByAdmin(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] status,
			@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId}")
	List<CKYC_Customer_legal> findBranchFailedWithoutDate(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] statusArray, Pageable pageable);

	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId}")
	int findBranchFailedCountWithoutDate(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] statusArray);

	@Modifying
	@Transactional
	@Query(value = "update ckyc_data_relatedcustomer c set c.status = :status , c.lastUpdateBy = :username ,c.errordetails = null,c.ckyc_datacol2 = :date where c.customer_id = :customerId and c.id = :rowId", nativeQuery = true)
	int leUpdateFailedRecords(@Param("status") int status, @Param("date") String date,
			@Param("customerId") String customerId, @Param("rowId") String rowId, @Param("username") String username);

	// querry is used to fetch the legal failed customer detail for ckyc
		@Query("select c from CKYC_Customer_legal c where c.status in :status and c.branchId = :#{#customer.branchId} and c.recordType = :#{#customer.recordType} ")
		List<CKYC_Customer_legal> findDataByBranch(@Param("customer") CKYC_Customer_legal customer,
				@Param("status") int[] statusArray, Pageable pageable);
		
		@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.branchId = :#{#customer.branchId} and c.recordType = :#{#customer.recordType} ")
		int countDataByBranch(@Param("customer") CKYC_Customer_legal customer,
				@Param("status") int[] statusArray);
	
}
