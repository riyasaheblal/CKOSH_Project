package com.kyc.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.service.FeedbackService;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

@CrossOrigin
@RestController
@RequestMapping("/")
public class FeedbackController {

	@Autowired
	private jwtutil jwt;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private FeedbackService feedbackService;

	@PostMapping("/feedback")
	public ResponseEntity<ResponseBean> getFeedback(@RequestParam(required = false) MultipartFile file,
			@RequestParam(required = true) String token,
			@RequestParam String user,
			@RequestParam String remarks,
			@RequestParam String feedbackType,
			@RequestParam String userRole,
			@RequestParam String bankName,
			@RequestParam String userConsent) {
		
		// additional part to handle nulls from front end in any case.( initially request used to have @RequestPart now changed to @RequestParam )
		Map<String, String> request = new HashMap<>();
		request.put("token", token);
		request.put("user", user);
		request.put("remarks", remarks);
		request.put("feedbackType", feedbackType);
		request.put("userRole", userRole);
		request.put("bankName", bankName);
		request.put("userConsent",userConsent);

		ResponseBean response = new ResponseBean();
		String tokenReq = request.getOrDefault("token", "");
		if (tokenReq.equals("") || !tokenvalidation.validateToken(tokenReq)) {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}
		
		String userId = jwt.extractuserId(tokenReq);		
		String userReq = request.getOrDefault("user", userId);
		String remarksReq = request.getOrDefault("remarks", null);
		String feedbackTypeReq = request.getOrDefault("feedbackType", null);
		String userRoleReq = request.getOrDefault("userRole", null);
		String bankNameReq = request.getOrDefault("bankName", null);
		String userConsentReq = request.getOrDefault("userConsent", "N");
		
		if(userReq.equals("") || userReq == null) {
			userReq = userId;
		}
		if (feedbackTypeReq == null || remarksReq == null || userRoleReq == null || bankNameReq == null) {
			response.setMessage("required Fields cannot be empty!");
			response.setErrorCode(errorcode.ERRORCODE);
			return ResponseEntity.ok(response);
		}
		try {
			response = feedbackService.storeUserFeedback(userReq,userId, remarksReq, feedbackTypeReq, userRoleReq, bankNameReq, file, userConsentReq);
			return ResponseEntity.ok(response);
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Something went wrong while submitting feedback..Try again later");
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
