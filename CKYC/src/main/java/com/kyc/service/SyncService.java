package com.kyc.service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.SyncRequestBody;
import org.springframework.http.ResponseEntity;

public interface SyncService {
	ResponseBean syncData(SyncRequestBody requestBody);
}
