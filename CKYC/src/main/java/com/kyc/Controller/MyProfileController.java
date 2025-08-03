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
import com.kyc.model.MyProfileRequest;
import com.kyc.model.PendingCkycAssignedRequest;
import com.kyc.model.ProfileRequest;
import com.kyc.service.MyProfileService;
import com.kyc.service.PendingCkycService;
import com.kyc.serviceimpl.jwtutil;

import io.jsonwebtoken.security.SignatureException;

@CrossOrigin
@RestController
@RequestMapping("/")
public class MyProfileController {
	
	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;

	@Autowired
	private ProfileRequest request;

	@Autowired
	private MyProfileService myProfileService;
	
	
	@PostMapping("/profile")
	public ResponseEntity<?> getProfileDetails(@RequestBody ProfileRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			response = myProfileService.getProfileDetails(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

	
	
	@PostMapping("/updateProfile")
	public ResponseEntity<?> updateProfile(@RequestBody MyProfileRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			response = myProfileService.updateProfileDetails(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

}
