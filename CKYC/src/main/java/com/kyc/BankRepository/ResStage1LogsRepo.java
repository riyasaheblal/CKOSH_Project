package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.ResponseStage1Logs;
import java.util.List;

@Repository
public interface ResStage1LogsRepo  extends JpaRepository<ResponseStage1Logs, Integer>{

	
	 @Query("SELECT r.responseFileName FROM ResponseStage1Logs r")
	    List<String> findAllResponseFileNames();

}
