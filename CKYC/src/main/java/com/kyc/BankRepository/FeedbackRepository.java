package com.kyc.BankRepository;

import java.sql.Timestamp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.Feedback;

import io.swagger.v3.oas.annotations.Parameter;
import jakarta.transaction.Transactional;



@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {

	@Modifying
	@Transactional
	@Query(nativeQuery = true, value = "INSERT INTO Bank_Feedback (userId,Description,Feedback_Type,user_role,Bank_Name,user,isFilePresent,timestamp,userConsent) values (:userId,:remarks,:feedbackType,:userRole,:bankName,:user,:isFilePresent,:timestamp,:userConsent)")
	void storeUserFeedback(@Param("userId") String userName,@Param("remarks") String remarks,
			@Param("feedbackType") String feedbackType,
			@Param("userRole") String userRole,
			@Param("bankName") String bankName,
			@Param("user") String user,
			@Param("isFilePresent") String isFilePresent,
			@Param("timestamp") Timestamp stamp,
			@Param("userConsent") String userConsent
			);

	@Query(nativeQuery = true, value = "SELECT * from Bank_Feedback WHERE userId = :userid")
	Feedback findByUserId(@Param("userid") String userId);

	@Modifying
	@Transactional
	@Query(nativeQuery = true, value = "UPDATE BankMaster.Bank_Master SET BankFeedback = 'Y' where Bank_Master_Short_Name = :bankName")
	int updateBankMasterFeedbackFlag(@Param("bankName") String bankName);

}
