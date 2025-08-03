package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.ExpiredPasswordRequest;


// created By Santosh Salunkhe
@Service
public interface ExpiredPasswordService {

	ResponseBean changeExpiredPassword(ExpiredPasswordRequest request);

	ResponseBean validateOTPAndUpdateForgotPassword(ExpiredPasswordRequest request);
	
	ResponseBean sendOTPForChangePasswordValidation(ExpiredPasswordRequest request);
}
