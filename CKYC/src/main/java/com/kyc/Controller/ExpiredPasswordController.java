package com.kyc.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.Send_SMS;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.ExpiredPasswordRequest;
import com.kyc.service.ExpiredPasswordService;

// created by Santosh Salunkhe
@CrossOrigin
@RestController
@RequestMapping("/")
public class ExpiredPasswordController {

	@Autowired
	errorcodeutility errorCode;
	@Autowired
	ExpiredPasswordService service;
	@Autowired
	private Send_SMS sendOTP;

	ResponseBean response = new ResponseBean();

	@PostMapping("/changePassword")
	public ResponseEntity<?> expiredPasswordChange(@RequestBody ExpiredPasswordRequest request) {

		String type = request.getType(); // type F - forget password request and type E - Expired password request
		
		if (type.equals("F")) {
			String otpType = request.getOtpType(); // type 'request' - otp requested from client the server have to
													// provide the otp. And type 'response' - given opt to be validated
													// at server

			if (otpType.equals("request")) {
				response = service.sendOTPForChangePasswordValidation(request);
				return ResponseEntity.ok(response);
			} else if (otpType.equals("response")) {
				response = service.validateOTPAndUpdateForgotPassword(request);
				return ResponseEntity.ok(response);
			} else {
				response.setErrorCode(1);
				response.setMessage("Invalid OTP Request Type.");
				return ResponseEntity.ok(response);
			}

		} else if (type.equals("E")) {

			response = service.changeExpiredPassword(request);
			return ResponseEntity.ok(response);

		} else {
			response.setErrorCode(1);
			response.setMessage("Invalid Change Password Request Type.");
			return ResponseEntity.ok(response);
		}
	}

}
