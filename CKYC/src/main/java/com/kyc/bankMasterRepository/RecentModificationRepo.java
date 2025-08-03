package com.kyc.bankMasterRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import com.kyc.BankMasterentity.RecentModification;

@Repository
public interface RecentModificationRepo extends JpaRepository<RecentModification, Integer> {

	@Query(value="SELECT date FROM Recent_Modification ORDER BY date DESC LIMIT 1", nativeQuery=true)
	String getRecentModDate();
}
