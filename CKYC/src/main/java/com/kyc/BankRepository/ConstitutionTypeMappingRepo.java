package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.kyc.Bankentity.ConstitutionMappingLegal;

import java.util.List;

@Repository
public interface ConstitutionTypeMappingRepo extends JpaRepository<ConstitutionMappingLegal, Integer> {

    // Using Pageable to limit the results, without using LIMIT in JPQL
    @Query("SELECT c FROM ConstitutionMappingLegal c WHERE c.ckycCode = :constitutionType ORDER BY c.id DESC limit 1")
    List<ConstitutionMappingLegal> findLastOccurrenceByCkycCode(@Param("constitutionType") String constitutionType);
    
    @Query("SELECT c.ckycDescription FROM ConstitutionMappingLegal c WHERE c.ckycCode = :constitutionType ORDER BY c.id DESC limit 1")
    String findLastOccurrenceByCkycCode1(@Param("constitutionType") String constitutionType);
    
    //  below query is added to fetch the cbs description (for legal type is others)
    @Query("SELECT c.cbsDescription FROM ConstitutionMappingLegal c WHERE c.ckycCode = :constitutionType ORDER BY c.id DESC limit 1")
    String findLastOccurrenceByCbsCode(@Param("constitutionType") String constitutionType);
}
