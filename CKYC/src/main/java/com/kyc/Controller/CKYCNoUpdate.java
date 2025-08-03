package com.kyc.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.ReqCkycAgainstCust;
import com.kyc.serviceimpl.AddCkycAgainstCustService;
import com.kyc.serviceimpl.FileUploadService;
import com.kyc.serviceimpl.tokenValidator;

import io.swagger.v3.oas.annotations.Operation;

@CrossOrigin
@RestController
@RequestMapping("/")
public class CKYCNoUpdate {

	@Autowired
	private FileUploadService fileUploadService;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private AddCkycAgainstCustService  addCkycAgainstCustService;
	@Autowired
	private errorcodeutility errorcode;
	
	@Operation(summary = "Update an employee",
		       description = "Body  .form-data\r\n"
		       		+ "FileUpload1:: select file and upload file\r\n"
		       		+ "Token: select tect and insert token")
	@PostMapping("/ckycUpload")
	public ResponseEntity<?> handleFileUpload(@RequestParam("fileUpload1") MultipartFile file, @RequestParam("token") String token) {
		ResponseBean response=new ResponseBean();
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);  
		}			
		try {
			response= fileUploadService.processFileUpload(file, token);

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
		}

		return ResponseEntity.ok(response);
	}

	
	@Operation(description = "type 1: check customer validity , type 2:Going to add CKYC NUMBER ")
	@PostMapping("/addCkycNumber")
	public ResponseEntity<?> addCkyAaginstCust(@RequestBody ReqCkycAgainstCust req){
		String ckycNumber = req.getCkycNumber();
		String customerId = req.getCustomerId();
		String token = req.getToken();	
		String type=req.getType();
		ResponseBean response = new ResponseBean();

		System.out.println("CKYCNoUpdate.addCkyAaginstCust():: "+ckycNumber);
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);  
		}			
		try {
			response = addCkycAgainstCustService.addckycAginstcust(ckycNumber,customerId, token,type);

		} catch (Exception e) {

			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return ResponseEntity.ok(response);

	}






}
