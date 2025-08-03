package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.ConstitutionMapping;
import com.kyc.Bankentity.ConstitutionMappingLegal;

public interface ConstitutionMappingIndRepo extends JpaRepository<ConstitutionMapping, Integer> {

    // Using Pageable to limit the results, without using LIMIT in JPQL
    @Query("SELECT c FROM ConstitutionMapping c WHERE c.ckycCode = :constitutionType ORDER BY c.id DESC limit 1")
    List<ConstitutionMapping> findLastOccurrenceByCkycCode(@Param("constitutionType") String constitutionType);
    
//    @Query("SELECT c.ckycDescription FROM ConstitutionMappingLegal c WHERE c.ckycCode = :constitutionType ORDER BY c.id DESC limit 1")
//    String findLastOccurrenceByCkycCode1(@Param("constitutionType") String constitutionType);

}
