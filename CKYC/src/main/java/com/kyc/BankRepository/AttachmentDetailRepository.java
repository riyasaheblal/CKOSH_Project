package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.AttachmentDetails;

@Repository
public interface AttachmentDetailRepository extends JpaRepository<AttachmentDetails, Integer> {



	@Query(value ="select * from Attachment_details where Attachment_details_Customer_id=:customerId order by logged_date desc limit 3", nativeQuery = true)
	List<AttachmentDetails> getAttachments(@Param("customerId")String customerId);

	@Query(value ="select * from Attachment_details where Attachment_details_Customer_id=:customer_Id", nativeQuery= true)
	List<AttachmentDetails> getAttachmentDetailsType(@Param("customer_Id") String customer_Id);


	@Query("select attachmentDetailsType from AttachmentDetails a where a.attachmentDetailsCustomerId in :customerId  order by a.loggedDate desc limit 3")
	List<String> getImages(@Param("customerId")Long customerId);

}
