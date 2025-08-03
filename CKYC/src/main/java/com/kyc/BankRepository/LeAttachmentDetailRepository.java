package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.LeAttachmentDetails;
@EnableJpaRepositories
@Repository
public interface LeAttachmentDetailRepository extends JpaRepository<LeAttachmentDetails, Integer> {

	@Query(value = "select * from Attachment_details_legal where Attachment_details_Customer_id=:customerId order by logged_date desc limit 3", nativeQuery = true)
	List<LeAttachmentDetails> getAttachments(@Param("customerId") String customerId);

	@Query(value = "select * from Attachment_details_legal where Attachment_details_Customer_id=:customer_Id", nativeQuery = true)
	List<LeAttachmentDetails> getAttachmentDetailsType(@Param("customer_Id") String customer_Id);

	@Query("select attachmentDetailsType from LeAttachmentDetails a where a.attachmentDetailsCustomerId in :customerId  order by a.loggedDate desc limit 3")
	List<String> getImages(@Param("customerId") Long customerId);

}
