package com.kyc.service;

import org.springframework.http.ResponseEntity;

import com.kyc.beans.ResponseBean;
import com.kyc.model.DownloadReconRequest;
import com.kyc.model.FIReconRequest;

public interface FIReconResponseService {

	ResponseBean getFIReconDetails(FIReconRequest request);

    public ResponseEntity<?> downloadReconFile(DownloadReconRequest request);

}
