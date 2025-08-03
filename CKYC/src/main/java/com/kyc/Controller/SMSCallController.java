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
import com.kyc.model.AddPincodeReq;
import com.kyc.model.SMSRequest;
import com.kyc.service.AddPincodeService;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

@CrossOrigin
@RestController
@RequestMapping("/")
public class SMSCallController {

	
	@Autowired
	private jwtutil jwt;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private AddPincodeService  addPincCodeService;
	@Autowired
	private errorcodeutility errorcode;
	
	@PostMapping("/smsCall")
	public ResponseEntity<?> addpincode(@RequestBody SMSRequest req){
	String token = req.getToken();
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response); 
		}	
		try {
			String userid = jwt.extractuserId(token);
			System.out.println("Add_Pincode.addpincode()" + userid);
		//	response= addPincCodeService.addpincodeckyc(pincode,districtName, statecode,token,userid,stateName,button);      		
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}
	
}
