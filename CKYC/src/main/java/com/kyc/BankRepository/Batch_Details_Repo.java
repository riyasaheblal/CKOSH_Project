package com.kyc.BankRepository;

import java.util.Map;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.AttachmentDetails;
import com.kyc.Bankentity.BatchDetails;

import jakarta.transaction.Transactional;

public interface Batch_Details_Repo extends JpaRepository<BatchDetails, Long> {

	@Query(value = "SELECT * FROM Batch_Details WHERE TRIM(LEADING '0' FROM Batch_ID) = :batch_Id", nativeQuery = true)
	BatchDetails getBatchProcessingDate(@Param("batch_Id") String batch_Id);

	@Query(value = "SELECT TRIM(LEADING '0' FROM Batch_ID) as batch,created_at FROM Batch_Details", nativeQuery = true)
	List<Object[]>  getBatchDetails();

	@Query(value = "SELECT * FROM Batch_Details WHERE Batch_ID = :batch_Id", nativeQuery = true)
	BatchDetails getBatchdetails(@Param("batch_Id") String batch_Id);

	@Modifying
	@Transactional
	@Query(value = "UPDATE Batch_Details SET zip_file_name = :newZipFilePath WHERE Batch_ID = :batchId", nativeQuery = true)
	int ZIP_File_Database_EntryCheck_Update(@Param("batchId") String batchId, @Param("newZipFilePath") String newZipFilePath);


	@Query(value = "SELECT * FROM Batch_Details order by id desc", nativeQuery = true)
	Page<BatchDetails> getDetailsInDesc(Pageable pageable);


}





