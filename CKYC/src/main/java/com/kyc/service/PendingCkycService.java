package com.kyc.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.PendingCkycAssignedRequest;
import com.kyc.model.PendingCkycAssignedResponse;

@Service
public interface PendingCkycService {

	ResponseBean getPendingCkycAssignedRecords(PendingCkycAssignedRequest request);
	ResponseEntity<byte[]> exportToExcel(PendingCkycAssignedRequest request);
	List<PendingCkycAssignedResponse>  getExcelData(PendingCkycAssignedRequest request);
}
