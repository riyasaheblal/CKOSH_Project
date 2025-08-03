package com.kyc.BankRepository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CkycDataProjectionClass;
import com.kyc.Bankentity.CkycDataRelatedCustomer;

import jakarta.transaction.Transactional;


//created by riya 05/12/2024
@Repository
public interface CkycDataRelatedCustomerRepository extends JpaRepository<CkycDataRelatedCustomer, Integer> {

	
	@Modifying
	@Transactional
	@Query(value = "UPDATE ckyc_data_relatedcustomer " +
	               "SET ckyc_number = ?1, digital_kyc_flag = 'AP', status = 8" +
	               "WHERE customer_id IN ?2 AND status IN (1, 2, 3, 4, 5, 9, 12, 10, 11)", nativeQuery = true)
	int bulkUpdateCKYCNoLegalCustomerId(String ckycNumber, List<String> customerIds);

	
	@Query("select c from CkycDataRelatedCustomer c where c.customerId =:customerid and c.legalType='M'")
	CkycDataRelatedCustomer findbycifNumber(@Param("customerid") String customerid);
	
    // Corrected query for updating the ckyc_number and other fields
    @Modifying
    @Transactional
    @Query(value = "UPDATE ckyc_data_relatedcustomer " +
                   "SET ckyc_number = ?1, digital_kyc_flag = 'AP', status = 8 " +
                   "WHERE customer_id = ?2 AND status IN (1, 2, 3, 4, 5, 9, 12, 10, 11)", nativeQuery = true)
    int updateCKYCNoLegalCustomerId(String ckycNumber, String customerId);
    
    
    
    // Corrected query for fetching the constitutiontype
    @Query(value = "SELECT constitutiontype FROM ckyc_data_relatedcustomer WHERE customer_id = ?1", nativeQuery = true)
    String getConstitutionType(String customerId);


    @Query(value = "select c from CkycDataRelatedCustomer c where c.status = 11 AND c.legalType = 'M'")
	List<CkycDataRelatedCustomer> deletedLegalCIF(Pageable pageable);


    @Query("SELECT cc FROM CkycDataRelatedCustomer cc WHERE cc.branchId IN :branchIds AND cc.status = 11 AND cc.legalType = 'M'")
	List<CkycDataRelatedCustomer> deletedLegalCIF(@Param("branchIds") List<String> branchIds, Pageable pageable);
  


    @Query(value = "select count(c) from CkycDataRelatedCustomer c where c.branchId IN :branchIds AND  c.status = 11 AND c.legalType = 'M'")
	int deletedLegalCIFCount(@Param("branchIds") List<String> branchIds);





    @Query("select c from CkycDataRelatedCustomer c where c.status in :status and c.customerId =:#{#customer.customerId} and c.branchId = :#{#customer.branchId} and c.recordType = :#{#customer.recordType} ")
	List<CkycDataRelatedCustomer> findbycifBranch(CkycDataRelatedCustomer customer, int[] status);


    @Query("select c from CkycDataRelatedCustomer c where c.status in :status and c.branchId = :#{#customer.branchId} and c.recordType = :#{#customer.recordType} "
			+ "and  IFNULL(c.periodicResponseUploadDate,c.responseOneTime)  between :start_Date and :end_Date")
	List<CkycDataRelatedCustomer> findbydateall(CkycDataRelatedCustomer customer, int[] status, LocalDateTime start_Date,
			LocalDateTime end_Date, Pageable pageable);



    @Query("select count(c.status) from CkycDataRelatedCustomer c where c.status in :status and c.branchId = :#{#customer.branchId} and c.recordType = :#{#customer.recordType} "
			+ "and  IFNULL(c.periodicResponseUploadDate,c.responseOneTime) between :start_Date and :end_Date")
	int findBranchCountall(CkycDataRelatedCustomer customer, int[] status, LocalDateTime start_Date,
			LocalDateTime end_Date);



	@Query("select c from CkycDataRelatedCustomer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and  IFNULL(c.periodicResponseUploadDate,c.responseOneTime)  between :startDate and :endDate")
	List<CkycDataRelatedCustomer> findCkycAssignedByDateAdmin(CkycDataRelatedCustomer customer, int[] status,
			LocalDateTime startDate, LocalDateTime endDate, Pageable pageable);


	@Query("select count(c.status) from CkycDataRelatedCustomer c where c.status in :status and c.recordType = :#{#customer.recordType} "
			+ "and  IFNULL(c.periodicResponseUploadDate,c.responseOneTime) between :startDate and :endDate")
	int findCkycAssignedCountByDateAdmin(CkycDataRelatedCustomer customer, int[] status, LocalDateTime startDate,
			LocalDateTime endDate);


	
	@Query("select c from CkycDataRelatedCustomer c where c.status in :status and c.recordType = :#{#customer.recordType} and c.customerId =:#{#customer.customerId}")
	List<CkycDataRelatedCustomer> findbycif(@Param("customer") CkycDataRelatedCustomer customer, @Param("status") int[] status);


	
	
	@Query("select c from CkycDataRelatedCustomer c where c.status in :status and  c.branchId = :#{#ckyc1.branchId}")
	List<CkycDataRelatedCustomer> findCkycAssignedByBranch(int[] status, CkycDataRelatedCustomer ckyc1, Pageable pageable);


	@Query("select count(c) from CkycDataRelatedCustomer c where c.status in :status and c.branchId = :#{#ckyc1.branchId}")
	int findCkycAssignedCountByBranch(int[] status, CkycDataRelatedCustomer ckyc1);
	
	
	//mayur
	@Modifying
 	@Transactional
 	@Query(value = "Update ckyc_data_relatedcustomer set status = 11 where customer_id = :customerId and legal_type = 'M' and status != 8", nativeQuery = true)
 	Integer deleteLegalRecord_type_Main(@Param("customerId") String customerId);
	
 	@Query(value = "Select customer_id, legal_type FROM CKYC_Restored_Records_Legal where customer_id = :customerId", nativeQuery = true)
 	List <String> findRestored_Records_Legal(@Param("customerId") String customerId);
 	
 	@Modifying
 	@Transactional
 	@Query(value = "Update ckyc_data_relatedcustomer set status = 1 where customer_id = :customerId and legal_type = 'M' and status = 11", nativeQuery = true)
 	Integer restoreLegalRecord_type_Main(@Param("customerId") String customerId);
 	
	@Modifying
 	@Transactional
 	@Query(value = "INSERT INTO CKYC_Restored_Records_Legal (customer_id, legal_type, branch_id, restored_on, updated_by) VALUES (:customerId, :legalType, :branchId, :restoredOn, :updatedBy)", nativeQuery = true)
 	Integer insertRestoredRecords_Legal(@Param("customerId") String customerId, @Param("legalType") String customerType, @Param("branchId") String branchId, @Param("restoredOn") Timestamp restoredOn, @Param("updatedBy") String updatedBy);
 	
	 @Query("SELECT new com.kyc.Bankentity.CkycDataProjectionClass(c.branchId, c.legalType) FROM CkycDataRelatedCustomer c WHERE c.customerId = :customerId")
     CkycDataProjectionClass findbycif_Legal(@Param("customerId") Long customerId);
	 
     @Query(value= "select customer_id, status from ckyc_data_relatedcustomer where customer_id IN (:customerId)", nativeQuery = true)
     List <String> bulkLegalDeleteRestoreStatus(@Param("customerId")List customerId);
     
     
     
     @Query(value = "select count(c) from CkycDataRelatedCustomer c where c.legalType = 'M' AND  c.branchId IN :branchIds AND c.status IN (1,2)")
 	 int indiLegalPendingCound(List<String> branchIds);
     
     @Query(value = "select count(c) from CkycDataRelatedCustomer c where c.legalType = 'M' AND  c.branchId IN :branchIds AND c.status IN (9)")
  	 int indiLegalFailedCound(List<String> branchIds);
     
     
     @Query(value = "select c from CkycDataRelatedCustomer c WHERE c.legalType = 'M' AND c.status IN (1,2) AND c.branchId IN :branchIds")
 	 List<CkycDataRelatedCustomer> indiLegalRecord(List<String> branchIds, Pageable pageable);
     
     @Query(value = "select c from CkycDataRelatedCustomer c WHERE c.legalType = 'M' AND c.status IN (9) AND c.branchId IN :branchIds")
 	 List<CkycDataRelatedCustomer> failedLegalRecord(List<String> branchIds, Pageable pageable);

     
     
     

}
