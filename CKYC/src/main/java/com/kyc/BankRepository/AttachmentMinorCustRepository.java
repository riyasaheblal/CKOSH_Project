package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.AttachmentMinorCust;

public interface AttachmentMinorCustRepository extends JpaRepository<AttachmentMinorCust, Integer>{
	
	@Query(value="select * from Attachment_MinorCust where  Attachment_details_Customer_id=:customerId order by logged_date desc limit 2;",nativeQuery=true)
	List<AttachmentMinorCust> getRelatedPersonDocuments(@Param("customerId") String customerId);
	
	@Query("select attachmentDetailsType from AttachmentMinorCust a where a.attachmentDetailsCustomerId in :customerId  order by a.loggedDate desc limit 3")
	List<String> getMinorCustomerImages(Long customerId);
}
