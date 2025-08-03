package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;

import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.model.CKYCDataResponse;
import com.kyc.model.CKYC_Branch;

import jakarta.transaction.Transactional;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface Ckyc_customer_legal_Repository extends JpaRepository<CKYC_Customer_legal, Integer> {

	
	//Santosh .s
	@Query(nativeQuery = true, value = "select * from ckyc_data_relatedcustomer where ckyc_number = :ckycNumber")
	CKYC_Customer_legal findByCkycNo(String ckycNumber);
	
	//Swapnil
	List<CKYC_Customer_legal> findByCustomerId(Long customerId);
	
	@Query(nativeQuery = true, value = "select * from ckyc_data_relatedcustomer where status = 6 and legal_type='M'")
	List<CKYC_Customer_legal> getleLapsed();
	
	@Query("SELECT COUNT(c) > 0 FROM CKYC_Customer_legal c WHERE c.customerId = :customerId")
	boolean checkCustormExistIndbOrnot(@Param("customerId") String customerId);
	
	public List<CKYC_Customer_legal> findByCustomerId(long customerId);
	
	@Query(nativeQuery = true, value = "SELECT * FROM ckyc_data_relatedcustomer")
	public List<CKYC_Customer_legal> findallList(Pageable pageable);
	
	@Query(nativeQuery = true, value = "select count(customer_id) from ckyc_data_relatedcustomer where status = 6 and legal_type='M'")
	public int getcount();

	@Modifying
	@Transactional
	@Query(value = "Update CKYC_Customer_legal set branchId=:newBranch where customerId=:custId")
	int updateBranchByCustId(@Param("custId") long CustId, @Param("newBranch") int branch);

	@Query(value = "select * from ckyc_data_relatedcustomer where status = 7 and legal_type = 'M'", nativeQuery = true)
	List<CKYC_Customer_legal> findleProbableMatchCustomers(@Param("recordStatus") int[] statusArray, Pageable pageable);
	
	@Query(value = "select count(*) from ckyc_data_relatedcustomer where status = 7 and legal_type='M'", nativeQuery = true)
	int findleProbableMatchCustomersCount(@Param("recordStatus") int[] statusArray);
	
	
	
	@Query("SELECT new com.kyc.model.CKYC_Branch(c.branchId) " +
		       "FROM CKYC_Customer_legal c " +
		       "WHERE COALESCE(c.periodicResponseUploadDate, c.responseOneTime) " +
		       "BETWEEN :start AND :end")
		List<CKYC_Branch> getAlldataInd(@Param("start") LocalDateTime start,
		                                @Param("end") LocalDateTime end);

	
	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.customerId =:#{#customer.customerId} and c.legalType= :legalType")
	List<CKYC_Customer_legal> findbycif(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray, @Param("legalType") String legalType);
	
	
//	@Query("select c.constitutionType from CKYC_Customer_legal c where c.legalType = 'R' and c.customerId = :customerid and c.primaryId = :primaryId")
//	String ckycdatareleated(@Param("customerid") String customerid, @Param("primaryId") String primaryId);

	
	@Query("SELECT new com.kyc.model.CKYCDataResponse(c.constitutionType, c.id) FROM CKYC_Customer_legal c WHERE c.customerId = :customerid AND c.primaryId = :primaryId")
	List<CKYCDataResponse> findCKYCDataRelated(@Param("customerid") String customerid, @Param("primaryId") String primaryId);

	
	@Query(value = "select count(*) from  ckyc_data_relatedcustomer where  status =:status and branch_id = :branch", nativeQuery = true)
	int findCountPendingForApprovalBranch(@Param("status") int[] status, @Param("branch") String branch);

	@Query(value = "select * from ckyc_data_relatedcustomer where customer_id = :customerId and status in (:status)", nativeQuery = true)
	List<CKYC_Customer_legal> findPendingForApprovalCustomer(String customerId, int[] status);

	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.legalType='M'")
	List<CKYC_Customer_legal> findPendingForApprovalAdmin(CKYC_Customer_legal customer, int[] status,
			Pageable pageable);
	
	@Modifying
	@Transactional
	@Query(value = "update ckyc_data_relatedcustomer c set c.status = :status , c.updateBy_checker = :updatedBy ,c.decline_reason = :declineReason,  c.action_date =:now  where c.customer_id = :customerId and c.id = :rowId ", nativeQuery = true)
	int updateLegalApprovedRecords(int status, String declineReason, String updatedBy, String customerId, String rowId, LocalDateTime now);
	
	@Query(value = "select count(*) from  ckyc_data_relatedcustomer where  status =:status", nativeQuery = true)
	int findCountPendingForApprrovalAdmin(@Param("status") int status);
	
	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :branchId")
	List<CKYC_Customer_legal> findLegalPendingForApprovalByBranch(String branchId, CKYC_Customer_legal customer,
			int[] status, Pageable pageable);
	
	@Query("select c from CKYC_Customer_legal c where c.status =:status and c.branchId =:branch order by c.lastUpdateTime desc")
	List<CKYC_Customer_legal> getReadyForBatchBranch( @Param("status") int status,@Param("branch") int branch,Pageable pageable);
	
	@Query("select c from CKYC_Customer_legal c where c.status =:status and c.legalType='M' order by c.lastUpdateTime desc")
	List<CKYC_Customer_legal> getReadyForBatch( @Param("status") int status,Pageable pageable);
	
	@Query("select count(c) from CKYC_Customer_legal c where c.status =:status and c.branchId =:branch  ")
	int ReadyForBatchCountBranch( @Param("status") int status,@Param("branch") int branch);
	
//	@Query("select count(c) from CKYC_Customer_legal c where c.status =:status and c.branchId =:branch and c.legalType='M' ")
//	int ReadyForBatchCountBranch( @Param("status") int status,@Param("branch") int branch);
	
	@Query("select count(c) from CKYC_Customer_legal c where c.status =:status and c.legalType='M' ")
	int getReadyForBatchCount( @Param("status") int status);
	
	
	
	
	@Query("SELECT c.status FROM CKYC_Customer_legal c WHERE c.recordType = 1 AND c.customerId = :custId")
    int getRelatedCifStatus(@Param("custId") String custId);  

	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.legalType='M' and c.recordType = :#{#customer.recordType} "
			+ "and c.actionDate between :start_Date and :end_Date and c.declineReason is not null")
	int findcountDeclineAdmin(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);





	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.legalType='M' and c.recordType = :#{#customer.recordType} "
			+ "and c.actionDate between :start_Date and :end_Date and c.declineReason is not null")
	List<CKYC_Customer_legal> findbydateadminDecline(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] statusArray, @Param("start_Date") LocalDateTime start_Date,
			@Param("end_Date") LocalDateTime end_Date, Pageable pageable);




	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.legalType='M'and c.recordType = :#{#customer.recordType} "
			+ " and c.amendDt between :start_Date and :end_Date and c.declineReason is null")
	int findcountAmendAdmin(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);


	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.legalType='M' and c.recordType = :#{#customer.recordType}  "
			+ "and c.amendDt between :start_Date and :end_Date and c.declineReason is null")
	List<CKYC_Customer_legal> findbydateadminAmend(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] statusArray, @Param("start_Date") LocalDateTime start_Date,
			@Param("end_Date") LocalDateTime end_Date, Pageable pageable);


	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.legalType='M'and c.recordType = :#{#customer.recordType} "
			+ "and c.actionDate between :start_Date and :end_Date")
	int findBranchCountallAdmin(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.legalType='M' ")
	int findStatus(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray);


	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.legalType='M' and c.recordType = :#{#customer.recordType}")
	List<CKYC_Customer_legal> findbylegalstatus(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] statusArray, Pageable pageable);

	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.legalType='M'and c.recordType = :#{#customer.recordType} "
			+ "and c.actionDate between :start_Date and :end_Date")
	List<CKYC_Customer_legal> findbydateadminAll(@Param("customer") CKYC_Customer_legal customer,
			@Param("status") int[] statusArray, @Param("start_Date") LocalDateTime start_Date,
			@Param("end_Date") LocalDateTime end_Date, Pageable pageable);





	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.legalType='M' and c.branchId = :#{#customer.branchId} "
			+ "and c.actionDate between :start_Date and :end_Date and c.declineReason is not null")
	int findBranchcountdecline(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.legalType = 'M' and c.branchId = :#{#customer.branchId} " +
			"and c.actionDate between :start_Date and :end_Date and c.declineReason is not null")
	List<CKYC_Customer_legal> findbydatedecline(@Param("customer") CKYC_Customer_legal customer, 
			@Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, 
			@Param("end_Date") LocalDateTime end_Date,
			Pageable pageable);

	@Query("SELECT count(c) FROM CKYC_Customer_legal c " +
			"WHERE c.status IN :status " +
			"AND c.recordType IN :#{#customer.recordType} " +
			"AND c.branchId = :#{#customer.branchId} " +
			"AND c.legalType = :legalType")
	int countByStatusAndBranchAndLegalType(@Param("customer") CKYC_Customer_legal customer, 
			@Param("status") int[] status,@Param("legalType") String legalType);

	@Query("SELECT c FROM CKYC_Customer_legal c " +
			"WHERE c.status IN :status " +
			"AND c.recordType IN :#{#customer.recordType} " +
			"AND c.branchId = :#{#customer.branchId} " +
			"AND c.legalType = :legalType")
	List<CKYC_Customer_legal> findByStatusAndBranchAndLegalType(@Param("customer") CKYC_Customer_legal customer, 
			@Param("status") int[] status, 
			Pageable pageable, @Param("legalType") String legalType);


	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.legalType='M' and c.branchId = :#{#customer.branchId} "
			+ "and c.amendDt between :start_Date and :end_Date and c.declineReason is null")
	int findBranchcountamend(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.legalType = 'M' and c.branchId = :#{#customer.branchId} " +
			"and c.amendDt between :start_Date and :end_Date and c.declineReason is null")
	List<CKYC_Customer_legal> findbydateamend(@Param("customer") CKYC_Customer_legal customer, 
			@Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, 
			@Param("end_Date") LocalDateTime end_Date,
			Pageable pageable);


	@Query("select count(c) from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} " +
			"and c.branchId = :#{#customer.branchId} and c.actionDate between :start_Date and :end_Date and c.legalType = :legalType")
	int findBranchCountall(@Param("customer") CKYC_Customer_legal customer, 
			@Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, 
			@Param("end_Date") LocalDateTime end_Date,@Param("legalType") String legalType);

	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.customerId = :#{#customer.customerId} and c.branchId = :#{#customer.branchId} and c.recordType = :#{#customer.recordType} and c.legalType = :legalType")
	List<CKYC_Customer_legal> findbycifBranch(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray, @Param("legalType") String legalType);

	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and "
			+ "c.branchId = :#{#customer.branchId} "
			+ "and c.actionDate between :start_Date and :end_Date and c.legalType = :legalType")
	List<CKYC_Customer_legal> findbydateall(@Param("customer") CKYC_Customer_legal customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date,
			Pageable pageable,@Param("legalType") String legalType);


	@Query("select c from CKYC_Customer_legal c where c.customerId =:customerid and c.id=:id")
	CKYC_Customer_legal findbycifNumberlegal(@Param("customerid") String customerid, @Param("id") Integer id);


	@Modifying
	@Transactional
	@Query(value = "UPDATE ckyc_data_relatedcustomer " +
	        "SET lastupdateby = :user, " +
	        "lastupdatetime = :lastupdatetime, " +
	        "status = :status, " +
	        "updateBy_maker = :user " + // Removed the extra comma here
	        "WHERE customer_id = :customer_id " +
	        "AND id = :id", nativeQuery = true)
	int updateCustomer(@Param("customer_id") String customer_id,
	                   @Param("id") Integer id,
	                   @Param("user") String user,
	                   @Param("lastupdatetime") Timestamp lastupdatetime,
	                   @Param("status") String status);


//	@Modifying
//	@Transactional
//	@Query(value = "UPDATE ckyc_data_relatedcustomer " +
//			"SET lastupdateby = :user, " +
//			"lastupdatetime = :lastupdatetime, " +
//			"status = :status, " +
//			"updateBy_maker = :user, " +
//			"residential_address = :residentialAddress, " +
//			"customer_details = :customerDetails " +
//			"WHERE customer_id = :customer_id " +
//			"AND id = :id", nativeQuery = true)
//	int updateCustomer(@Param("customer_id") String customer_id,
//			@Param("id") Integer id,
//			@Param("user") String user,
//			@Param("lastupdatetime") Timestamp lastupdatetime,
//			@Param("status") String status,
//			@Param("residentialAddress") String residentialAddress,
//			@Param("customerDetails") String customerDetails);


	@Modifying
	@Transactional
	@Query(value = "UPDATE ckyc_data_relatedcustomer set status =:status WHERE customer_id = :customer_id  and id=:id", nativeQuery = true)
	int setStatus(@Param("customer_id") String customer_id, @Param("id") Integer id,@Param("status") Integer status);



//.shubham
	
	// Ckyc_customer_legal_Repository.java -

	@Query(value = "select  * from ckyc_data_relatedcustomer where customer_id = :customerId and status != 11 ", nativeQuery = true)
		CKYC_Customer_legal findCustomerStatusLegal(@Param("customerId") String customerId);

	@Query(value = "select * from ckyc_data_relatedcustomer where customer_id = :customerId and status in (:status)", nativeQuery = true)
	CKYC_Customer_legal getsinglecust(@Param("customerId") String cutomerId,@Param("status") List<Integer> statusList);

















}
