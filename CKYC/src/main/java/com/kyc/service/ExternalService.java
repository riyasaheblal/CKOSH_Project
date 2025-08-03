package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.ExternalPojo;

@Service
public interface ExternalService {
	
	ResponseBean search(ExternalPojo request);

}
