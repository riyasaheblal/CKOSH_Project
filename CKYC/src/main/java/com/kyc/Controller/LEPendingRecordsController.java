package com.kyc.Controller;
import java.sql.Timestamp;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kyc.BankRepository.LoggingUserActionRepository;
import com.kyc.Bankentity.LoggingUserAction;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DeleteCustomerRequest;
import com.kyc.model.FormUpload;
import com.kyc.model.FormUploadLegal;
import com.kyc.model.PendingFormRequest;
import com.kyc.model.PendingRecordsRequest;
import com.kyc.model.RelatedCustomerReq;
import com.kyc.model.ReleatedResponse;
import com.kyc.service.LEPendingRecords;
import com.kyc.service.PendingRecords;
import com.kyc.serviceimpl.jwtutil;
import io.jsonwebtoken.security.SignatureException;
import io.swagger.v3.oas.annotations.Operation;
@CrossOrigin
@RestController
@RequestMapping("/")
public class LEPendingRecordsController
{
	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private LEPendingRecords pendingservice;
	@Autowired
	private LoggingUserActionRepository loggingRepo;
	
	
	@Operation(summary = "Get Pending records list",
		       description = "if type is 1: and searchid is not empty i will get data according to searchid:::  Request required: searchId,type,action,start,length =====================     "
		       		+ "if type is 2: and searchid is  empty  and action is all i will get all the data"
		       		+ "if type is 2: and search id is empty and date is not empty and action is amend "
		       		+ "if type is 2: and search id is empty and date is not empty and action is decline:::  Request required: searchId,type,action,start,length,startDate,endDate")
	@PostMapping("/lePendingRecords")
	public ResponseEntity<?> getPendingRecords (@RequestBody PendingRecordsRequest request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = pendingservice.getpendingRecords(request);
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		catch(Exception ex)
		{ex.printStackTrace( );
				response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("Internal Server Error");
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/leFormRequest")
	public ResponseEntity<?> pendingRequestForm (@RequestBody PendingFormRequest request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = pendingservice.getpendingform(request);
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}	catch(Exception ex)
		{
			response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("Internal Server Error");
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/leFormSubmit")
	public ResponseEntity<?> formUpload (@RequestBody FormUploadLegal request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = pendingservice.formUpload(request);
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}	catch(Exception ex)
		{
			response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("Internal Server Error");
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	
	@Operation( description = "Request Required: token,  customerId:807131007095,rowId:1")
	@PostMapping("/leSendToChecker")
	public ResponseEntity<?> sendToChecker (@RequestBody PendingFormRequest request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = pendingservice.sendToChecker(request);
			 String userid = jwt.extractuserId(request.getToken());
			 String action="sent to approval";
			 Timestamp timestamp = new Timestamp((new Date()).getTime());  
			   LoggingUserAction userAction =new LoggingUserAction(action,request.getCustomerId(),request.getRowId(),userid,timestamp);
			   loggingRepo.save(userAction);
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}	catch(Exception ex)
		{
			response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("Internal Server Error");
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/leDeleteCustomer")
	public ResponseEntity<?> deleteCustomer (@RequestBody DeleteCustomerRequest request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = pendingservice.deleteCustomer(request);
		 
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}	catch(Exception ex)
		{
			response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("Internal Server Error");
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	
	
	
}