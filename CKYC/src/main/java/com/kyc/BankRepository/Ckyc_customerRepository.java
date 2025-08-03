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
import com.kyc.model.CIFData;
import com.kyc.model.CKYC_Branch;

import jakarta.transaction.Transactional;

@Repository
public interface Ckyc_customerRepository extends JpaRepository<CKYC_Customer, Integer> {


	//Santosh .s
	@Query(value="select * from ckyc_data where ckyc_number = :ckycNumber and status != 11 ", nativeQuery = true)
	CKYC_Customer findByCkycNumber(String ckycNumber);


	//mahesh
	@Query(value = "select * from ckyc_data where status=7", nativeQuery = true)
	List<CKYC_Customer> findProbableMatchCustomers(@Param("recordStatus") int[] statusArray, Pageable pageable);

	@Query(value = "select count(*) from ckyc_data where status =7", nativeQuery = true)
	int findProbableMatchCustomersCount(@Param("recordStatus") int[] statusArray);

	//Swapnil
	//	@Modifying
	//	@Transactional
	//	@Query(value = "Update ckyc_data set branch_id=:newBranch where customer_id=:custId")
	//	int updateBranchByCustId(@Param("custId") long CustId, @Param("newBranch") int branch);
	@Transactional
	@Modifying
	@Query("UPDATE CKYC_Customer c SET c.branchId = :branch WHERE c.customerId = :custId")
	public int updateBranchByCustId(@Param("custId") long custId, @Param("branch") int branch);

	List<CKYC_Customer> findByCustomerId(Long customerId);



	@Query("SELECT new com.kyc.model.CKYC_Branch(c.branchId) " +
			"FROM CKYC_Customer c " +
			"WHERE COALESCE(c.periodicResponseUploadDate, c.responseOneTime) " +
			"BETWEEN :start AND :end")
	List<CKYC_Branch> getAlldataInd(@Param("start") LocalDateTime start,
			@Param("end") LocalDateTime end);


	@Modifying
	@Transactional
	@Query(value = "UPDATE ckyc_data SET ckyc_number = :ckycNumber, digital_kyc_flag = 'AP', status = 8" +
			"WHERE customer_id IN (:customerIds) AND status IN (1, 2, 3, 4, 5, 9, 12, 10, 11)", nativeQuery = true)
	int bulkUpdateCKYCNoCustomerId(@Param("ckycNumber") String ckycNumber, @Param("customerIds") List<String> customerIds);


	@Query(value = "select * from ckyc_data where customer_id = :customerId and status in (:status)", nativeQuery = true)
	CKYC_Customer getsinglecust(@Param("customerId") String customerId, @Param("status") List<Integer> statusList);

	@Query(value = "select * from ckyc_data where customer_id = :customerId and status in (:status) and branch_id = :branchId",nativeQuery = true)
	List<CKYC_Customer> findPendingForApprovalCustomerBranch(@Param("customerId") String customerId,
			@Param("status") int[] status,@Param ("branchId")String branchId);

	@Query(value = "select * from ckyc_data where customer_id = :customerId and status in (:status)",nativeQuery = true)
	List<CKYC_Customer> findPendingForApprovalCustomer(@Param("customerId") String customerId,
			@Param("status") int[] statusArray);

	@Query("SELECT cc FROM CKYC_Customer cc WHERE cc.branchId IN :branchIds AND cc.status = 11")
	List<CKYC_Customer> findDeletedBybranchIds(@Param("branchIds") List<String> branchIds, Pageable pageable);

	@Query("select count(c) from CKYC_Customer c where c.status = 4 ")
	int getAllCustomerForReadyBatch(@Param("bankCode") String bankCode);

	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.responseOneTime between :start_Date and :end_Date")
	int findCountOfPendingCkycAssigned(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.branchId =:#{#customer.branchId}")
	int findCountOfPendingCkycAssignedByBranchId(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.responseOneTime between :start_Date and :end_Date")
	Page<CKYC_Customer> findPendingCkycDateWise(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray, @Param("start_Date") LocalDateTime start_Date,
			@Param("end_Date") LocalDateTime end_Date, Pageable pageable);

	@Query(value = "select c from CKYC_Customer c where c.status = 11")
	List<CKYC_Customer> deletedCIF(Pageable pageable);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.branchId =:branchId ")
	Page<CKYC_Customer> getDetailsByBranchId(@Param("customer") CKYC_Customer customer,
			@Param("branchId")String branchId, @Param("status") int[] statusArray, Pageable pageable);

	@Query("select c from CKYC_Customer c where c.customerId =:customerid and id=:id")
	CKYC_Customer findbycifNumber(@Param("customerid") String customerid, @Param("id") Integer id);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.customerId =:#{#customer.customerId}")
	List<CKYC_Customer> findbycif(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray);

	@Query("select c from CKYC_Customer c where c.status in :status and c.customerId =:#{#customer.customerId} and c.branchId = :#{#customer.branchId} and c.recordType = :#{#customer.recordType} ")
	List<CKYC_Customer> findbycifBranch(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and IFNULL(c.periodicResponseUploadDate,c.responseOneTime)  between :start_Date and :end_Date")
	List<CKYC_Customer> findbydateall1(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date,
			Pageable pageable);


	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.actionDate  between :start_Date and :end_Date")
	List<CKYC_Customer> findbydateall(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.amendDate between :start_Date and :end_Date and c.declineReason is null")
	List<CKYC_Customer> findbydateamend(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date,
			Pageable pageable);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.actionDate between :start_Date and :end_Date and c.declineReason is not null")
	List<CKYC_Customer> findbydatedecline(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date,
			Pageable pageable);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.actionDate between :start_Date and :end_Date")
	List<CKYC_Customer> findbydateadminAll(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray, @Param("start_Date") LocalDateTime start_Date,
			@Param("end_Date") LocalDateTime end_Date, Pageable pageable);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType}  "
			+ "and c.amendDate between :start_Date and :end_Date and c.declineReason is null")
	List<CKYC_Customer> findbydateadminAmend(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray, @Param("start_Date") LocalDateTime start_Date,
			@Param("end_Date") LocalDateTime end_Date, Pageable pageable);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.actionDate between :start_Date and :end_Date and c.declineReason is not null")
	List<CKYC_Customer> findbydateadminDecline(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray, @Param("start_Date") LocalDateTime start_Date,
			@Param("end_Date") LocalDateTime end_Date, Pageable pageable);





	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.actionDate between :start_Date and :end_Date")
	int findBranchCountall(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.amendDate between :start_Date and :end_Date and c.declineReason is null")
	int findBranchcountamend(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.actionDate between :start_Date and :end_Date and c.declineReason is not null")
	int findBranchcountdecline(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);


	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.actionDate between :start_Date and :end_Date and c.declineReason is not null")
	List<CKYC_Customer> findBranchCMdecline(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);



	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.actionDate between :start_Date and :end_Date")
	int findBranchCountallAdmin(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ " and c.amendDate between :start_Date and :end_Date and c.declineReason is null")
	int findcountAmendAdmin(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId}")
	int findBranchFailedCountWithoutDate(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray);

	@Query("SELECT c FROM CKYC_Customer c WHERE  c.recordType = :recordType AND c.branchId = :branchId AND c.status IN :status")
	List<CKYC_Customer> findBranchFailedWithoutDate(
			@Param("recordType") Integer recordType,
			@Param("branchId") String branchId, 
			@Param("status") int[] status, 
			Pageable pageable);


	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.actionDate between :start_Date and :end_Date and c.declineReason is not null")
	int findcountDeclineAdmin(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("start_Date") LocalDateTime start_Date, @Param("end_Date") LocalDateTime end_Date);

	@Query("select c from CKYC_Customer c where c.status in :status and  c.branchId = :branch")
	List<CKYC_Customer> findCkycAssignedByBranch(@Param("status") int[] statusArray, @Param("branch") String branch);

	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.branchId = :branch")
	int findCkycAssignedCountByBranch(@Param("status") int[] statusArray, @Param("branch") String branch);

	@Modifying
	@Transactional
	@Query(value = "UPDATE ckyc_data set status =:status WHERE customer_id = :customer_id  and id=:id", nativeQuery = true)
	int setStatus(@Param("customer_id") String customer_id, @Param("id") Integer id, @Param("status") Integer status);

	@Modifying
	@Transactional
	@Query(value = "UPDATE ckyc_data "
			+ "SET customer_details = JSON_SET(customer_details, '$.maiden_name', CAST(:maidenName AS JSON)), "
			+ "status =:status ," + "lastupdateby =:user ," + "updateBy_maker =:user ,"
			+ "lastupdatetime =:lastupdatetime ,"
			+ "residential_address = JSON_SET(residential_address, '$.city_town_village', :city), "
			+ "corresponding_address = JSON_SET(corresponding_address, '$.city_town_village',  :corrCity), "
			+ "customer_contactInfo = JSON_SET(customer_contactInfo, " + "  '$.homePhoneNo', :homePhoneNo, "
			+ "  '$.officePhoneNo', :officePhoneNo, " + "  '$.faxNo', :faxNo, " + "  '$.remarks', :remarks), "
			+ "customer_details = JSON_SET(customer_details, " + "    '$.identityProof.expiryDate', :expiryDate, "
			+ "    '$.identityProof.isIdentityProofSubmitted', :isIdentityProofSubmitted), " +

			"guardiandetails =JSON_SET(guardiandetails," + "'$.ckycNumber',:guardiandCkycNumber,"
			+ " '$.maiden_name', CAST(:guardianMaiden AS JSON), "
			+ " '$.residentialAddress.city_town_village', :guardianCity , " + "'$.nationality',:guardianNationality,"
			+ "'$.currentAddress.city_town_village', :guardianCurrentCity )" +
			//				"status= :status ) " +

			"WHERE customer_id = :customer_id", nativeQuery = true)
	int updateCustomer(@Param("customer_id") String customer_id,

			@Param("maidenName") String maidenNameJson, @Param("status") int Status, @Param("user") String user,
			@Param("lastupdatetime") Timestamp lastupdatetime, @Param("city") String city,
			@Param("corrCity") String corrAddress, @Param("homePhoneNo") String homePhoneNo,
			@Param("officePhoneNo") String officePhoneNo, @Param("faxNo") String faxNo,
			@Param("remarks") String remarks, @Param("expiryDate") String expiryDate,
			@Param("isIdentityProofSubmitted") String isIdentityProofSubmitted,
			@Param("guardiandCkycNumber") String guardiandCkycNumber, @Param("guardianMaiden") String guardianMaiden,
			@Param("guardianCity") String guardianCity, @Param("guardianNationality") String guardianNationality,
			@Param("guardianCurrentCity") String guardianCurrentCity
			// @Param("status") int Status
			);

	//	@Query(value = "select * from ckyc_data where Record_Status in :recordStatus and periodic_response_upload_date >= date_sub(now(), interval 8 day)", nativeQuery = true)
	//	List<CKYC_Customer> findProbableMatchCustomers(@Param("recordStatus") int[] statusArray, Pageable pageable);
	//
	//	@Query(value = "select count(*) from ckyc_data where Record_Status in :recordStatus and periodic_response_upload_date >= date_sub(now(), interval 8 day)", nativeQuery = true)
	//	int findProbableMatchCustomersCount(@Param("recordStatus") int[] statusArray);

	//getReadyForBatchpagabel
	@Query("select c from CKYC_Customer c where c.status =:status order by c.lastUpdateTime desc")
	List<CKYC_Customer> getReadyForBatch(@Param("status") int status, Pageable pageable);

	@Query("select c from CKYC_Customer c where c.status =:status and c.branchId =:branch order by c.lastUpdateTime desc")
	List<CKYC_Customer> getReadyForBatchBranch(@Param("status") int status, @Param("branch") int branch,
			Pageable pageable);

	@Query("select count(c) from CKYC_Customer c where c.status =:status and c.branchId =:branch order by c.lastUpdateTime desc")
	int ReadyForBatchCountBranch(@Param("status") int status, @Param("branch") int branch);

	@Query("select count(c) from CKYC_Customer c where c.status =:status order by c.lastUpdateTime desc")
	int getReadyForBatchCount(@Param("status") int status);

	//lapsedrecords query

	@Query("SELECT COUNT(c) > 0 FROM CKYC_Customer c WHERE c.customerId = :customerId")
	boolean checkCustormExistIndbOrnot(@Param("customerId") String customerId);

	@Modifying
	@Transactional
	@Query("UPDATE CKYC_Customer c "
			+ "SET c.status = 4, c.lastUpdateTime = :timestamp, c.lastUpdateBy = :lastupdateby "
			+ "WHERE c.customerId IN :customerIds AND c.id IN :rowIds AND c.recordType = 1")
	int updateStatusForCustomers(@Param("customerIds") List<String> customerIds1, @Param("rowIds") List<String> rowIds,
			@Param("timestamp") Timestamp timestamp, @Param("lastupdateby") String lastupdateby);

	@Query(value = "SELECT * " + "FROM ckyc_data c " + "WHERE (c.status = :status AND "
			+ " CAST(c.ckyc_datacol1 AS UNSIGNED) <= "
			+ "   (SELECT MAX(CAST(TRIM(LEADING '0' FROM b.Batch_ID) AS UNSIGNED)) " + "    FROM Batch_Details b "
			+ "    WHERE STR_TO_DATE(b.created_at, '%d-%m-%Y') < DATE_SUB(NOW(), INTERVAL 1 MONTH)) " + ") "
			+ "OR (c.status = 10 AND c.record_status = 2) " + "OR (c.status = 10 AND c.record_status = 4) "
			+ "OR (c.status = 10 AND STR_TO_DATE(c.response_one_time, '%Y-%m-%d') < DATE_SUB(NOW(), INTERVAL 1 MONTH))", nativeQuery = true)
	Page<CKYC_Customer> findLapsedRecord(@Param("status") int[] status, Pageable pageable);

	@Query(value = "SELECT count(*) " + "FROM ckyc_data c " + "WHERE (c.status = :status "
			+ "AND CAST(c.ckyc_datacol1 AS UNSIGNED) <= " + "(SELECT MAX(TRIM(LEADING '0' FROM b.Batch_ID)) AS batch "
			+ "FROM Batch_Details b "
			+ "WHERE STR_TO_DATE(b.created_at, '%d-%m-%Y') < DATE_SUB(NOW(), INTERVAL 1 MONTH)) " + ") "
			+ "OR (c.status = 10 AND c.record_status = 2) " + "OR (c.status = 10 AND c.Record_status = 4) "
			+ "OR (c.status = 10 AND STR_TO_DATE(c.response_one_time, '%Y-%m-%d') < DATE_SUB(NOW(), INTERVAL 1 MONTH))", nativeQuery = true)
	int findCountOfLapsedRecord(@Param("status") int[] status);

	@Modifying
	@Transactional
	@Query("UPDATE CKYC_Customer c "
			+ "SET c.status = 4, c.lastUpdateTime = :timestamp, c.lastUpdateBy = :lastupdateby,c.errorDetails = null "
			+ "WHERE c.customerId IN :customerIds AND c.recordType = 1")
	int updateStatusForCustomers(@Param("customerIds") List<String> customerIds,
			@Param("timestamp") Timestamp timestamp, @Param("lastupdateby") String lastupdateby);

	//Riya update  Existing CKYC number
	// Update query for updating CKYC data 05/12/2024
	//	@Query(value = "SELECT customer_id,ckycNumber FROM ckyc_data WHERE customer_id = :customerId", nativeQuery = true)
	//	String getCIFSearch(@Param("customerId") String customerId);




	@Modifying
	@Transactional
	@Query(value = "UPDATE ckyc_data SET ckyc_number = :ckycNumber, digital_kyc_flag = 'AP', status = 8, lastupdatetime = :lastUpdateTime, lastupdateby = :lastUpdateBy WHERE customer_id = :customerId", nativeQuery = true)
	int updateByCkycNumByCustId(@Param("ckycNumber") String ckycNumber,
			@Param("lastUpdateTime") LocalDateTime lastUpdateTime, @Param("lastUpdateBy") String lastUpdateBy,
			@Param("customerId") String customerId);

	@Modifying
	@Transactional
	@Query(value = "UPDATE ckyc_data SET ckyc_number = :ckycNumber, digital_kyc_flag = 'AP', status = 8 "
			+ "WHERE customer_id = :customerId AND status IN (1, 2, 3, 4, 5, 9, 12, 10, 11)", nativeQuery = true)
	int updateCKYCNoCustomerId(@Param("ckycNumber") String ckycNumber, @Param("customerId") String customerId);

	//mayur failed records	
	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId} "
			+ "and c.responseOneTime between :start_Date and :end_Date")
	List<CKYC_Customer> findFailedRecordsByDate(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray, @Param("start_Date") LocalDateTime start_Date,
			@Param("end_Date") LocalDateTime end_Date, Pageable pageable);

	@Query(value = "SELECT * FROM ckyc_data WHERE customer_id = :customerId", nativeQuery = true)
	List<CKYC_Customer> getCIFSearch(@Param("customerId") String customerId);

	//	@Query(value = "SELECT * FROM ckyc_data WHERE ckyc_number = :customerId",nativeQuery = true)
	//	List<CKYC_Customer> getCkycSearch(@Param("customerId") String customerId);



	@Query("SELECT new com.kyc.model.CIFData(c.customerId, c.ckycNumber) FROM CKYC_Customer c WHERE c.ckycNumber = :ckycNumber")
	List<CIFData> getCkycSearch(@Param("ckycNumber") String ckycNumber);


	@Query("SELECT c FROM CKYC_Customer c " +
			"WHERE c.status IN :status " +
			"AND c.recordType = :#{#customer.recordType} " +
			"AND c.responseOneTime IS NOT NULL " +
			"AND c.responseOneTime BETWEEN :startDate AND :endDate")
	List<CKYC_Customer> findFailedRecodsByAdmin(
			@Param("customer") CKYC_Customer customer,
			@Param("status") int[] status, 
			@Param("startDate") LocalDateTime startDate,
			@Param("endDate") LocalDateTime endDate, 
			Pageable pageable);


	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.responseOneTime is not null and c.responseOneTime between :startDate and :endDate")
	int findFailedRecodsCountByAdmin(@Param("customer") CKYC_Customer customer, @Param("status") int[] status,
			@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId}")
	List<CKYC_Customer> findBranchFailedWithoutDate(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray, Pageable pageable);

	@Modifying
	@Transactional
	@Query(value = "update ckyc_data c set c.status = :status , c.lastUpdateBy = :username ,c.errordetails = null,c.ckyc_datacol2 = :date where c.customer_id = :customerId and c.id = :rowId", nativeQuery = true)
	int updateFailedRecords(@Param("status") int status, @Param("date") String date,
			@Param("customerId") String customerId, @Param("rowId") String rowId, @Param("username") String username);

	//mayur ckyc assigne

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and  IFNULL(c.periodicResponseUploadDate,c.responseOneTime)  between :startDate and :endDate order by c.branchId asc")
	List<CKYC_Customer> findCkycAssignedByDateAdmin(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray, @Param("startDate") LocalDateTime startDate,
			@Param("endDate") LocalDateTime endDate, Pageable pageable);

	@Query("select count(c.status) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and  IFNULL(c.periodicResponseUploadDate,c.responseOneTime) between :startDate and :endDate")
	int findCkycAssignedCountByDateAdmin(@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray,
			@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

	@Query("select c from CKYC_Customer c where c.status in :status and  c.branchId = :branch")
	List<CKYC_Customer> findCkycAssignedByBranch(@Param("status") int[] statusArray, @Param("branch") String branch,
			@Param("pageable") Pageable pageable);

	//pending for approval
	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :#{#customer.branchId}")
	List<CKYC_Customer> findPendingForApprovalByBranch(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray, Pageable pageable);

	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.branchId =:branchId")
	int findCountOfPendingForApprovalByBranch(@Param("branchId") String branch,
			@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.branchId = :branchId")
	List<CKYC_Customer> findPendingForApprovalByBranch(@Param("branchId") String branch,
			@Param("customer") CKYC_Customer customer, @Param("status") int[] statusArray, Pageable pageable);

	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and c.branchId =:#{#customer.branchId}")
	int findCountOfPendingForApprovalByBranch(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray);

	@Query("select c from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType}")
	List<CKYC_Customer> findPendingForApprovalAdmin(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray, Pageable pageable);



	@Query("select count(c) from CKYC_Customer c where c.customerId = :customerId")
	int ckycdata(String customerId);


	@Query("select count(c) from CKYC_Customer c where c.status in :status and c.recordType = :#{#customer.recordType} ")
	int findCountOfPendingForApprovalAdmin(@Param("customer") CKYC_Customer customer,
			@Param("status") int[] statusArray);

	@Modifying
	@Transactional
	@Query(value = "update ckyc_data c set c.status = :status , c.action_date =:now ,c.updateBy_checker = :updatedBy ,c.decline_reason = :declineReason where c.customer_id = :customerId and c.id = :rowId ", nativeQuery = true)
	int updateApprovedRecords(@Param("status") int status, @Param("declineReason") String declineReason,
			@Param("updatedBy") String updatedBy, @Param("customerId") String customerId, @Param("rowId") String rowId,@Param("now") LocalDateTime now);

	@Query(value = "select status from ckyc_data where customer_id = :customerId", nativeQuery = true)
	Integer findCustomerStatus(@Param("customerId") String customerId);

	//changes done by shubham 
	@Query(value = "SELECT id, change_description, user_role, flag, date, version_number FROM BankMaster.Recent_Modification ORDER BY date DESC", nativeQuery = true)
	List<Object[]> getRecentFixes(Pageable pageable);

	@Query(value = "Select count(*) from BankMaster.Recent_Modification ORDER BY date DESC", nativeQuery = true)
	int getTotalRecentFixes();

	//chnages done by mahesh

	@Query(value = "select count(*) from ckyc_data where branch_id = :branchId AND status = 10", nativeQuery = true)
	int countByBranchId(@Param("branchId") String branchId);

	@Query(value = "select count(*) from ckyc_data where status = 10 AND response_one_time BETWEEN  :startDate and :endDate", nativeQuery = true)
	int countByDate(@Param("startDate") String startDate, @Param("endDate") String endDate);

	@Query(value = "select count(c) from CKYC_Customer c where  c.branchId IN :branchIds AND c.status = 11")
	int deletedCIFCount(@Param("branchIds") List<String> branchIds);
	
	@Query(value = "select count(c) from CKYC_Customer c where  c.branchId IN :branchIds AND c.status IN (1,2)")
	int indiPendingCound(List<String> branchIds);
	
	@Query(value = "select count(c) from CKYC_Customer c where  c.branchId IN :branchIds AND c.status IN (9)")
	int indiFailedCound(List<String> branchIds);
	



	//shubham
	// Ckyc_customerRepository.java -

	@Query(value = "select * from ckyc_data where customer_id = :customerId and status != 11 ", nativeQuery = true)
	CKYC_Customer findCustomerStatusIndividual(@Param("customerId") String customerId);


	//mayur
	@Query(value = "SELECT table_name, customer_id, branch_id, legal_type, legal_cust_status, individual_cust_status FROM (SELECT 'ckyc_data' AS table_name, customer_id, branch_id, NULL AS legal_type, NULL AS legal_cust_status, status AS individual_cust_status FROM ckyc_data WHERE customer_id = :customerId UNION ALL SELECT 'ckyc_data_relatedcustomer' AS table_name, customer_id, branch_id, legal_type, status AS legal_cust_status, NULL AS individual_cust_status FROM ckyc_data_relatedcustomer WHERE customer_id = :customerId) AS combined_results", nativeQuery = true)
	List <String> findRecords_CKYC(@Param("customerId") String customerId);

	@Modifying
	@Transactional
	@Query(value = "Update ckyc_data set status = 11 where customer_id = :customerId and status != 8", nativeQuery = true)
	Integer deleteIndividualRecord(@Param("customerId") String customerId);

	@Modifying
	@Transactional
	@Query(value = "INSERT INTO CKYC_Restored_Records_Individual (customer_id, branch_id, restored_on, updated_by) VALUES (:customerId, :branchId, :restoredOn, :updatedBy)", nativeQuery = true)
	Integer insertRestoredRecords_Individual(@Param("customerId") String customerId, @Param("branchId") String branchId, @Param("restoredOn") Timestamp restoredOn, @Param("updatedBy") String updatedBy);

	@Modifying
	@Transactional
	@Query(value = "Update ckyc_data set status = 1 where customer_id = :customerId and status = 11", nativeQuery = true)
	Integer restoreIndividualRecord(@Param("customerId") String customerId);

	@Query(value = "Select customer_id FROM CKYC_Restored_Records_Individual where customer_id = :customerId", nativeQuery = true)
	List <String> findRestored_Records_Individual(@Param("customerId") String customerId);

	@Query(value = "select * from ckyc_data  WHERE customer_id = :customerId and status != 11 ", nativeQuery = true)
	CKYC_Customer findbycif_Individual(@Param("customerId")String customerId);

	@Query(value= "select customer_id, status from ckyc_data where customer_id IN (:customerId)", nativeQuery = true)
	List <String> bulkIndividualDeleteRestoreStatus(@Param("customerId")List customerId);


	@Query(value = "select c from CKYC_Customer c WHERE c.status IN (1,2) AND c.branchId IN :branchIds")
	List<CKYC_Customer> indiPendingRecord(List<String> branchIds, Pageable pageable);
	
	@Query(value = "select c from CKYC_Customer c WHERE c.status IN (9) AND c.branchId IN :branchIds")
	List<CKYC_Customer> indiFailedRecord(List<String> branchIds, Pageable pageable);



















}
