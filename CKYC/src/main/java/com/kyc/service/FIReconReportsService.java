package com.kyc.service;

import org.springframework.http.ResponseEntity;

import com.kyc.beans.ResponseBean;
import com.kyc.model.DownloadReconReportRequest;
import com.kyc.model.DownloadReconRequest;
import com.kyc.model.FIReconReportRequest;

public interface FIReconReportsService {

	public ResponseBean getFIReconReportsDetails(FIReconReportRequest request);
	
	public ResponseEntity<?> downloadReconReportFile(DownloadReconReportRequest request);

}
