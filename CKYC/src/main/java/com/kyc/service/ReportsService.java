package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.BranchSummaryRequest;
import com.kyc.model.ProgressiveSummaryRequest;
import com.kyc.model.SummaryDetailsRequest;

@Service
public interface ReportsService {

	ResponseBean getSummaryDetails(SummaryDetailsRequest suaamryDatailsRequest);

}
