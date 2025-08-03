package com.kyc.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.DownloadReportResponse;
import com.kyc.model.ExternalDownloadPojo;
import com.kyc.model.SendOtpreq;
@Service
public interface ExternalDownloadService {
	DownloadReportResponse validateOtp(SendOtpreq request);
	 Map<String, String> readDownloadResponse1(String jsonResponse);
	 
	 public ResponseBean download(ExternalDownloadPojo request);
}
