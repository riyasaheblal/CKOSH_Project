package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.CkycAssignedRequest;

@Service
public interface CkycAssignedService {

	public ResponseBean getCkycAssignedRecords(CkycAssignedRequest request);

}
