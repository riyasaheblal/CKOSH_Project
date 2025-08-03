package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.CustomerTypeMapping;

@Repository
public interface CustomerTypeMappingRepository extends JpaRepository<CustomerTypeMapping, Integer>{

	@Query(value="select ckyc_id,cbs_description from customer_type_mapping",nativeQuery=true)
	List <Object []> customerTypeMapping();
}
