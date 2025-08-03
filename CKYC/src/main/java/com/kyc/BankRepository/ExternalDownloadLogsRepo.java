package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kyc.BankMasterentity.BankMaster;
import com.kyc.Bankentity.ExternalDownloadLogs;

public interface ExternalDownloadLogsRepo  extends JpaRepository<ExternalDownloadLogs,Integer>{


	
	
}
