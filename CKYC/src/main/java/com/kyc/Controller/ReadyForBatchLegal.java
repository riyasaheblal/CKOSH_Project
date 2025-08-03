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
import com.kyc.model.ReadyForBatchLegalRequest;
import com.kyc.model.ReadyForBatchRequest;
import com.kyc.serviceimpl.ReadyForBatchLegalServiceImpl;
import com.kyc.serviceimpl.ReadyForBatchServiceImpl;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

import io.jsonwebtoken.security.SignatureException;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@CrossOrigin
@RequestMapping("/")
public class ReadyForBatchLegal {
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private ReadyForBatchLegalServiceImpl serviceimple;
	@Autowired
	private ReadyForBatchServiceImpl serviceimple1;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private jwtutil jwt;
	
	
	@Operation(summary = "get data in table",
			description = "Request required: role,branchCode,start,length,token")
	@PostMapping("/leReadyForBatch")
	public ResponseEntity<?> getReadyForBatch (@RequestBody ReadyForBatchLegalRequest Request){

		ResponseBean response = new ResponseBean();
		System.out.println(Request.getToken());
		try {
			response = serviceimple.getRecords(Request);
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}	catch(Exception ex)
		{
			ex.printStackTrace()
			;			response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("Internal Server Error");
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);
	}
	
	
	@Operation(summary = "Checking SFTP Connection",
			description = "Request required: button,recordInBatches,token")
	@PostMapping("/leBatchButton")
	public ResponseEntity<?> handleFileUpload(@RequestBody ReadyForBatchRequest Request) {
		ResponseBean response=new ResponseBean();
		String token = Request.getToken();

		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);  
		}			
		try {
			String batchId = jwt.extractuserId(token);
			String bankCode = jwt.extractBankCode(token);
			System.out.println(batchId);

			response= serviceimple1.batchbutton(batchId, "legal",bankCode,Request,"L");

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
		}

		return ResponseEntity.ok(response);
	}

	
	
	@Operation(summary = "Updating Password and Expirydate",
			description = "Request required: password,confirmPwd,pwdExpiryDate,emailId,token")
	@PostMapping("/leSftpPage")
	public ResponseEntity<?> SftpCred(@RequestBody ReadyForBatchRequest Request) {
		ResponseBean response=new ResponseBean();
		String token = Request.getToken();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);  
		}			
		try {
			String batchId = jwt.extractuserId(token);
			String bankCode = jwt.extractBankCode(token);
			System.out.println(batchId);

			response= serviceimple1.SFTPcred(batchId,bankCode,Request);

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
		}

		return ResponseEntity.ok(response);
	}


}
