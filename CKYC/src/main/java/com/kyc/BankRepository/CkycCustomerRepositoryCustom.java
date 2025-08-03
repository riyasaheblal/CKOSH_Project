package com.kyc.BankRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class CkycCustomerRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public int updateCKYCNoCustomerId(String schema, String ckycNumber, String customerId) {
        String query = "UPDATE " + schema + ".ckyc_data SET ckyc_number = :ckycNumber, digital_kyc_flag = 'AP', status = 8 "
                     + "WHERE customer_id = :customerId AND status IN (1, 2, 3, 4, 5, 9, 12, 10, 11)";

        Query nativeQuery = entityManager.createNativeQuery(query);
        nativeQuery.setParameter("ckycNumber", ckycNumber);
        nativeQuery.setParameter("customerId", customerId);
        
        return nativeQuery.executeUpdate();
    }

    @Transactional
    public int updateCKYCNoLegalCustomerId(String schema, String ckycNumber, String customerId) {
        String query = "UPDATE " + schema + ".ckyc_data_relatedcustomer SET ckyc_number = :ckycNumber, digital_kyc_flag = 'AP', status = 8 "
                     + "WHERE customer_id = :customerId AND status IN (1, 2, 3, 4, 5, 9, 12, 10, 11)";

        Query nativeQuery = entityManager.createNativeQuery(query);
        nativeQuery.setParameter("ckycNumber", ckycNumber);
        nativeQuery.setParameter("customerId", customerId);

        return nativeQuery.executeUpdate();
    }
}
