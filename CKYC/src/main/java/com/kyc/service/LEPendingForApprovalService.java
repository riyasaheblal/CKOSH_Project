package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.PendingForApprovalRequest;

@Service
public interface LEPendingForApprovalService {
	ResponseBean getLegalPendingForApprovalRecords(PendingForApprovalRequest request);
	ResponseBean updateLegalApprovedRecords(PendingForApprovalRequest request);
}
