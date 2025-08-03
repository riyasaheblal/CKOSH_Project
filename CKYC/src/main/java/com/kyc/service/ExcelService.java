package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.ExcelRequestStructure;

@Service
public interface ExcelService {

	ResponseBean generateExcel(ExcelRequestStructure request);

}
