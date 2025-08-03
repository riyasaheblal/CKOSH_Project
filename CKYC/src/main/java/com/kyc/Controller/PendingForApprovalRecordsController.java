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
import com.kyc.model.PendingCkycAssignedRequest;
import com.kyc.model.PendingForApprovalRequest;
import com.kyc.service.PendingCkycService;
import com.kyc.service.PendingForApprovalService;
import com.kyc.serviceimpl.jwtutil;

import io.jsonwebtoken.security.SignatureException;

@CrossOrigin
@RestController
@RequestMapping("/")
public class PendingForApprovalRecordsController {

	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;

	@Autowired
	private PendingForApprovalRequest request;

	@Autowired
	private PendingForApprovalService pendingForApprovalService;

	@PostMapping("/pendingForApproval")
	public ResponseEntity<?> getPendingForApprovalRecords(@RequestBody PendingForApprovalRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			response = pendingForApprovalService.getPendingForApprovalRecords(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/approvedDeclined")
	public ResponseEntity<?> updatePendingApprovedRecords(@RequestBody PendingForApprovalRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			response = pendingForApprovalService.updateApprovedRecords(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	
	
	
	
}
