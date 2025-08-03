package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.DownloadReport;
import com.kyc.model.DownloadReportResponse;

@Service
public interface FileDownloadService {

	DownloadReportResponse fileDownload(DownloadReport request);

}
