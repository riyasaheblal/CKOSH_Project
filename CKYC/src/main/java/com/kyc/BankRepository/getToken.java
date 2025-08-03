package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.*;

@Repository
public interface getToken extends JpaRepository<outh_master, Integer>{

	//@Query("select * from outh_master  where username =:username", nativeQuery = true)
	@Query("SELECT u FROM outh_master u WHERE u.username = :username")
	outh_master findbyusername(@Param("username")String username);
}
