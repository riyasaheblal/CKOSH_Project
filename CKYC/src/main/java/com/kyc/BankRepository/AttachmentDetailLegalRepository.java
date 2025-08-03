package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.AttachmentDetails;
import com.kyc.model.AttachmentDetailsLegal;


@Repository
public interface AttachmentDetailLegalRepository extends JpaRepository<AttachmentDetailsLegal, Integer> {

	 @Query(value = "(SELECT * FROM Attachment_details_legal WHERE Attachment_details_Customer_id = :customerId AND Attachment_details_Type = 'Photograph' ORDER BY idAttachment_details DESC LIMIT 1) " +
             "UNION " +
             "(SELECT * FROM Attachment_details_legal WHERE Attachment_details_Customer_id = :customerId AND Attachment_details_Type = 'POI' ORDER BY idAttachment_details DESC LIMIT 1) " +
             "UNION " +
             "(SELECT * FROM Attachment_details_legal WHERE Attachment_details_Customer_id = :customerId AND Attachment_details_Type = 'POA' ORDER BY idAttachment_details DESC LIMIT 1)",
     nativeQuery = true)
List<AttachmentDetailsLegal> findAttachmentsByCustomerId(@Param("customerId") String custId);

	@Query(value ="select * from Attachment_details_legal where Attachment_details_Customer_id=:customerId order by logged_date desc limit 2", nativeQuery = true)
	List<AttachmentDetailsLegal> getAttachments(@Param("customerId")String customerId);

	@Query(value ="select * from Attachment_details_legal where Attachment_details_Customer_id=:customer_Id", nativeQuery= true)
	List<AttachmentDetailsLegal> getAttachmentDetailsType(@Param("customer_Id") String customer_Id);


	@Query("select attachmentType from AttachmentDetailsLegal a where a.customerId in :customerId  order by a.loggedDate desc limit 3")
	List<String> getImages(@Param("customerId")Long customerId);

}
