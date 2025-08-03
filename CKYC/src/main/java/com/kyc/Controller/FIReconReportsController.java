package com.kyc.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DownloadReconReportRequest;
import com.kyc.model.DownloadReconRequest;
import com.kyc.model.FIReconReportRequest;
import com.kyc.model.FIReconRequest;
import com.kyc.service.FIReconReportsService;
import com.kyc.service.FIReconResponseService;
import com.kyc.serviceimpl.jwtutil;

import io.jsonwebtoken.security.SignatureException;

@CrossOrigin
@RestController
@RequestMapping("/")
public class FIReconReportsController {
	
	@Autowired
	private jwtutil jwt;
	
	@Autowired
	private errorcodeutility errodcode;
	
	@Autowired
	private FIReconReportsService fIReconReportsService;
	
	
	@PostMapping("/getFIReconReportsDetails")
	public ResponseEntity<?> getFIReconReportsDetails(@RequestBody FIReconReportRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			response = fIReconReportsService.getFIReconReportsDetails(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/downloadReconReportFile")
	public ResponseEntity<?> downloadReconReportFile(@RequestBody DownloadReconReportRequest request) {
        return fIReconReportsService.downloadReconReportFile(request);
    }


}
