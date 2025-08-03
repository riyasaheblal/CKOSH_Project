package com.kyc.service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.LEFailedRecordsRequest;


public interface LEFailedRecordService {
	
	
	public ResponseBean getLE_Failed_Records (LEFailedRecordsRequest  request );
	public ResponseBean  leUpdateFailedRecords (LEFailedRecordsRequest request );

}
