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

import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.PendingRecordsRequest;
import com.kyc.model.ReadyForBatchRequest;
import com.kyc.model.SingleCust;
import com.kyc.serviceimpl.AdminAccess;
import com.kyc.serviceimpl.ReadyForBatchServiceImpl;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

import io.jsonwebtoken.security.SignatureException;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@CrossOrigin
@RequestMapping("/")
public class ReadyForBatch {
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private ReadyForBatchServiceImpl serviceimple;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userrepo;
    @Autowired
    private AdminAccess admin;
	
	
	@Operation(summary = "get data in table",
			description = "Request required: role,branchCode,start,length,token")
	@PostMapping("/readyForBatch")
	public ResponseEntity<?> getReadyForBatch (@RequestBody ReadyForBatchRequest Request){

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
	@PostMapping("/batchButton")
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


			UserMaster findbyUserName = userrepo.findbyUserName(batchId);
			String institutionId = findbyUserName.getInstitutionId();
			System.out.println(institutionId);

			if(Request.getButton().equals("1")) {
				response= serviceimple.batchbutton(institutionId, "ind",bankCode,Request,"I");}
			else if(Request.getButton().equals("2")) {
				response= serviceimple.batchbutton(institutionId, "legal",bankCode,Request,"L");

			}else {
				response.setMessage("Please check button it should be legal 02 or individual 01");
				response.setErrorCode(errorcode.ERRORCODE);
			}

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
		}

		return ResponseEntity.ok(response);
	}



	@Operation(summary = "Upload Batch Manually",
			description = "Request required: button,recordInBatches,token")
	@PostMapping("/uploadBatchManually")
	public ResponseEntity<?> uploadBatch(@RequestBody ReadyForBatchRequest Request) {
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
			//	String bankCode = jwt.extractBankCode(token);

			UserMaster findbyUserName = userrepo.findbyUserName(batchId);
			String institutionId = findbyUserName.getInstitutionId();
			System.out.println(institutionId);
			response = serviceimple.uploadbatchMnaulally(institutionId,Request,bankCode);

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
		}

		return ResponseEntity.ok(response);
	}


	@Operation(summary = "Updating Password and Expirydate",
			description = "Request required: password,confirmPwd,pwdExpiryDate,emailId,token")
	@PostMapping("/sftpPage")
	public ResponseEntity<?> SftpCred(@RequestBody ReadyForBatchRequest Request) {
		ResponseBean response=new ResponseBean();
		String token = Request.getToken();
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
			String batchId = jwt.extractuserId(token);
			String bankCode = jwt.extractBankCode(token);
			System.out.println(batchId);
			String getinstitutionId = userrepo.getinstitutionId(batchId);
			response= serviceimple.SFTPcred(getinstitutionId,bankCode,Request);

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
		}

		return ResponseEntity.ok(response);
	}




}
