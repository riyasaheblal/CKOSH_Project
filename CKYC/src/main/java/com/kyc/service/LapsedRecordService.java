package com.kyc.service;

import org.springframework.http.ResponseEntity;

import com.kyc.beans.ResponseBean;
import com.kyc.model.LapsedRecordRequest;
import com.kyc.model.LapsedReportRequest;
import com.kyc.model.PendingCkycAssignedRequest;
import com.kyc.model.ReprocessLapsedRecordRequest;

public interface LapsedRecordService {
	
	ResponseBean getLapsedRecords(LapsedRecordRequest request);

	ResponseBean reprocessLapsedRecord(ReprocessLapsedRecordRequest request);

	 ResponseEntity<byte[]>  exportToExcel(LapsedReportRequest request);
	 
	 ResponseBean getleLapsedRecords(LapsedRecordRequest request);
}
