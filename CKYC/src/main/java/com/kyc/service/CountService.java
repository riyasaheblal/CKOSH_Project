package com.kyc.service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.CountRequest;

public interface CountService {
	
	public ResponseBean calculateCount(CountRequest request);

}
