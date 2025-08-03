package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.LegalEntityDocumentType;

public interface LegalDocumentTypeRepository  extends JpaRepository<LegalEntityDocumentType, Integer>{

	@Query(value="SELECT DocumentName, document_type FROM LegalEntityDocumentType WHERE classification_type = 2 OR classification_type = :classificationType", nativeQuery = true)
	List<Object[]> getDocument_type_Mapping(@Param("classificationType") int classificationType);

}
