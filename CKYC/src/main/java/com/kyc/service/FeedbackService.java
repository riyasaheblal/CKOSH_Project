package com.kyc.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kyc.beans.ResponseBean;

@Service
public interface FeedbackService {
	
	ResponseBean storeUserFeedback(String user, String userId, String remarks, String feedbackType, String userRole, String bankName, MultipartFile file, String userConsent);
}
