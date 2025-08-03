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
import com.kyc.service.AddPincodeService;
import com.kyc.serviceimpl.AdminAccess;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

import io.swagger.v3.oas.annotations.Operation;

@CrossOrigin
@RestController
@RequestMapping("/")
public class Add_Pincode {


	@Autowired
	private jwtutil jwt;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private AddPincodeService  addPincCodeService;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private AdminAccess admin;

	@Operation(description = "Request Required::: pincode,token,districtName,stateCode,stateName,button ")
	@PostMapping("/addPincode")
	public ResponseEntity<?> addpincode(@RequestBody AddPincodeReq req){
		String pincode = req.getPincode();
		String districtName = req.getDistrictName();
		String stateName = req.getStateName();	
		String statecode=req.getStateCode();
		String token=req.getToken();
		String button=req.getButton();
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response); 
		}

		boolean adminRole = admin.Adminrole(token);
		if (!adminRole) {
			response.setMessage("This is not an admin user");
			response.setErrorCode(errorcode.ERRORCODE);
			return ResponseEntity.ok(response);
		}
		try {
			String userid = jwt.extractuserId(token);
			System.out.println("Add_Pincode.addpincode()" + userid);
			response= addPincCodeService.addpincodeckyc(pincode,districtName, statecode,token,userid,stateName,button);      		
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}


	@Operation(description = "Request Required::: token")
	@PostMapping("/state")
	public ResponseEntity<?> selectstate(@RequestBody AddPincodeReq req){

		String token=req.getToken();;
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);  
		}	
		boolean adminRole = admin.Adminrole(token);
		if (!adminRole) {
			response.setMessage("This is not an admin user");
			response.setErrorCode(errorcode.ERRORCODE);
			return ResponseEntity.ok(response);
		}
		try {
			response = addPincCodeService.getstate();

		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}

	@Operation(description = "Request Required::: token")
	@PostMapping("/failedPincode")
	public ResponseEntity<?> failedpincode(@RequestBody AddPincodeReq req){

		String token=req.getToken();;
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);  
		}	
		boolean adminRole = admin.Adminrole(token);
		if (!adminRole) {
			response.setMessage("This is not an admin user");
			response.setErrorCode(errorcode.ERRORCODE);
			return ResponseEntity.ok(response);
		}
		try {
			response = addPincCodeService.getfailedpincode();

		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);

	}


	@Operation(description = "Request Required::: token,pincode,districtName")
	@PostMapping("/incorrectPincode")
	public ResponseEntity<?> incorrectpincode(@RequestBody AddPincodeReq req){
		String failedpincode = req.getPincode();
		String districtName = req.getDistrictName();
		String token=req.getToken();;
		ResponseBean response = new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);  
		}
		boolean adminRole = admin.Adminrole(token);
		if (!adminRole) {
			response.setMessage("This is not an admin user");
			response.setErrorCode(errorcode.ERRORCODE);
			return ResponseEntity.ok(response);
		}

		try {

			String userid = jwt.extractuserId(token);
			System.out.println("Add_Pincode.addpincode()" + userid);
			response= addPincCodeService.insertpincodeckyc(failedpincode,districtName,token,userid);      		
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);

	}


	//santosh s
	@PostMapping("/recentlyAddedPincodes")
	public ResponseEntity<ResponseBean> getAddedPincodes(@RequestBody AddPincodeReq req){

		String token = req.getToken();
		ResponseBean response = new ResponseBean();

		if (!tokenvalidation.validateToken(token)) {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);  
		}
		try {
			String userid = jwt.extractuserId(token);
			response= addPincCodeService.getAddedPincodes(userid);
		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}



}
