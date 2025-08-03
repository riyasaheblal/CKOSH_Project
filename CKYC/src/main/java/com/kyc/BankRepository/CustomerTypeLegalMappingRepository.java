package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.CustomerTypeMapping;
import com.kyc.Bankentity.CustomerTypeMappingLegal;


@Repository
public interface CustomerTypeLegalMappingRepository  extends JpaRepository<CustomerTypeMappingLegal, Integer>{

	@Query(value="select ckyc_code,cbs_description from customer_type_mapping",nativeQuery=true)
	List <Object []> customerTypeMapping();

}
