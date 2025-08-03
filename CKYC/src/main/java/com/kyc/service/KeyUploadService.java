package com.kyc.service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.KeysUploadRequest;

public interface KeyUploadService {

	ResponseBean keysUploadMethod(KeysUploadRequest request);

}
