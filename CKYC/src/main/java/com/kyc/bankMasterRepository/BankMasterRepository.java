package com.kyc.bankMasterRepository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.BankMasterentity.BankMaster;
import com.kyc.model.bankMaster;

import jakarta.transaction.Transactional;

@Repository
public interface BankMasterRepository extends JpaRepository<BankMaster, Integer> {
	
	 @Query("SELECT b.bankMasterShortName FROM BankMaster b WHERE b.bankMasterShortName IS NOT NULL")
	    List<String> findAllBankMasterShortNames();

	
	
	@Query(value = "select * from Bank_Master WHERE Bank_Master_Short_Name=:bankcode", nativeQuery = true)
	BankMaster findbybankshortname(String bankcode);
	//String  findbybankshortname(String bankcode);

	@Query("SELECT new com.kyc.model.bankMaster(b.bankMasterName, b.bankMasterShortName, b.bankMasterInstitution, b.bankLogo, b.batchCreationFlag,b.recordInBatches) "
			+ "FROM BankMaster b WHERE b.bankMasterShortName = :bankcode")
	bankMaster rootingQuery(String bankcode);

	//	@Query(value = "select Bank_Master_Institution from BankMaster.Bank_Master WHERE Bank_Master_Short_Name=:bankcode", nativeQuery = true)
	//	String findbybankshortname1(String bankcode);

	//	@Modifying
	//	@Transactional
	//	@Query(value = "update BankMaster.Bank_Master set Alias =:alias, Key_Password =:password WHERE Bank_Master_Short_Name =:bankCode", nativeQuery = true)
	//	int updateAliasInBankMaster(@Param("alias") String alias, @Param("password") String password,
	//			@Param("bankCode") String bankCode);



	@Query(value = "select Bank_Master_Institution from BankMaster.Bank_Master WHERE Bank_Master_Short_Name=:bankcode", nativeQuery = true)
	String findbybankshortname1(String bankcode);

	@Modifying
	@Transactional
	@Query(value = "update BankMaster.Bank_Master set Alias =:alias, Key_Password =:password WHERE Bank_Master_Short_Name =:bankCode", nativeQuery = true)
	int updateAliasInBankMaster(@Param("alias") String alias, @Param("password") String password,
	@Param("bankCode") String bankCode);
}
