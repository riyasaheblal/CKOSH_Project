package com.kyc.service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.CkycAssignedRequest;

public interface CkycAssignedLegalService {

	public ResponseBean getCkycAssignedRecords(CkycAssignedRequest request);

}
