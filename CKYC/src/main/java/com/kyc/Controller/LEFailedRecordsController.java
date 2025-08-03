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
import com.kyc.model.LEFailedRecordsRequest;
import com.kyc.service.LEFailedRecordService;
import com.kyc.serviceimpl.jwtutil;

import io.jsonwebtoken.security.SignatureException;

@CrossOrigin
@RestController
@RequestMapping("/")
public class LEFailedRecordsController {
	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private LEFailedRecordService LE_failed_Records_Service;

	@PostMapping("/leFailedRecords")
	public ResponseEntity<?> getLEFailedRecords(@RequestBody LEFailedRecordsRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			response = LE_failed_Records_Service.getLE_Failed_Records(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();

			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

	@PostMapping("/leUpdateFailedRecords")
	public ResponseEntity<?> leUpdateFailedRecords(@RequestBody LEFailedRecordsRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			response = LE_failed_Records_Service.leUpdateFailedRecords(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

}