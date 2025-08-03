package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.DocumentType;

public interface DocumentTypeRepository  extends JpaRepository<DocumentType, Integer>{

	@Query(value="SELECT document_name, document_type FROM document_type WHERE classification_type = 3 OR classification_type = :classificationType", nativeQuery = true)
	List<Object[]> getDocument_type_Mapping(@Param("classificationType") int classificationType);

}
