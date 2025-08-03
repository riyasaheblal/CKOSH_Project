package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.PendingForApprovalRequest;


@Service
public interface PendingForApprovalService {
	ResponseBean getPendingForApprovalRecords(PendingForApprovalRequest request);
	ResponseBean updateApprovedRecords(PendingForApprovalRequest request);
}
