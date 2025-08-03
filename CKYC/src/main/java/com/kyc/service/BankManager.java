package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;


@Service
public interface BankManager {

	public ResponseBean getbankdetails(String bankcode);
}
