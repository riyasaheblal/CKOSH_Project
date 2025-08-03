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
import com.kyc.model.CkycAssignedRequest;
import com.kyc.model.PendingRecordsRequest;
import com.kyc.service.CkycAssignedService;
import com.kyc.serviceimpl.jwtutil;

import io.jsonwebtoken.security.SignatureException;

@CrossOrigin
@RestController
@RequestMapping("/")
public class CkycAssignedController {
	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	CkycAssignedRequest request;
	@Autowired
	CkycAssignedService ckycAssignedService ;

	@PostMapping("/ckycAssigned")
	public ResponseEntity<?> getCkycAssignedRecords(@RequestBody CkycAssignedRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			response = ckycAssignedService.getCkycAssignedRecords(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
}
