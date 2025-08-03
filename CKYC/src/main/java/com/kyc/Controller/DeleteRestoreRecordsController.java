package com.kyc.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.jsonwebtoken.security.SignatureException;

import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DeleteRestoreRecordsBulkRequest;
import com.kyc.model.DeleteRestoreRecordsRequest;
import com.kyc.service.DeleteRestoreRecords;
import com.kyc.serviceimpl.AdminAccess;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;
@CrossOrigin
@RestController
@RequestMapping("/")
class DeleteRestoreRecordsController
{


	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private DeleteRestoreRecords deleteRestoreRecords_Service;
	@Autowired
	private AdminAccess admin;
	@Autowired
	private errorcodeutility errorcode;

	@PostMapping("/deleteRestoreBulkRecords")
	public ResponseEntity <?> deleteRestoreBulkRecords (@RequestParam(value = "file", required = false) MultipartFile file ,@RequestParam(value = "token", required = false) String  token ,@RequestParam("type") String  type ,@RequestParam("value") String value)
	{
		System.out.println("========================================================  deleteRestoreBulkRecords   API CALLED ===========================================");
		System.out.println();
		DeleteRestoreRecordsRequest request =  new DeleteRestoreRecordsRequest();
		DeleteRestoreRecordsBulkRequest bulkRequest =  new DeleteRestoreRecordsBulkRequest();
		bulkRequest.setFile(file);
		bulkRequest.setToken(token);
		bulkRequest.setValue(value);
		bulkRequest.setType(type);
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
		try
		{
			response = deleteRestoreRecords_Service.getRecords(request,bulkRequest);
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity <ResponseBean> (response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}





	@PostMapping("/deleteRestoreRecords")
	public ResponseEntity <?> deleteRestoreRecords (@RequestBody DeleteRestoreRecordsRequest request)
	{
		ResponseBean response = new ResponseBean();
		String token = request.getToken();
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

		DeleteRestoreRecordsBulkRequest bulkRequest =  new DeleteRestoreRecordsBulkRequest();

		try
		{
			response = deleteRestoreRecords_Service.getRecords(request,bulkRequest);
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity <ResponseBean> (response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

}