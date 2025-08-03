package com.kyc.Controller;
import java.sql.Timestamp;import com.kyc.model.SyncRequestBody;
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
import com.kyc.model.PendingFormRequest;
import com.kyc.model.PendingRecordsRequest;
import com.kyc.service.PendingRecords;
import com.kyc.service.SyncService;
import com.kyc.serviceimpl.jwtutil;
import io.jsonwebtoken.security.SignatureException;
@CrossOrigin
@RestController
@RequestMapping("/")
public class PendingRecordController
{
	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private PendingRecords pendingservice;
	@Autowired
	private LoggingUserActionRepository loggingRepo;
	@PostMapping("/pendingRecords")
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
	@PostMapping("/formRequest")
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
	
	
	//This Request Will call For Related Customer
	@PostMapping("/indFormRequest")
	public ResponseEntity<?> pendingRequestForm1 (@RequestBody PendingFormRequest request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = pendingservice.getpendingform1(request);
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
	@PostMapping("/formSubmit")
	public ResponseEntity<?> formUpload (@RequestBody FormUpload request)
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
	
	@PostMapping("/sendToChecker")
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
	
	@PostMapping("/deleteCustomer")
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
	
	
	@Autowired
    private SyncService syncService;

    @PostMapping("/sync")
    public ResponseBean syncData(@RequestBody SyncRequestBody requestBody) {
        
    	ResponseBean response = new ResponseBean();
    	try {
            return syncService.syncData(requestBody);
        } 
        catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return response;
		}	catch(Exception ex)
		{
			response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("Internal Server Error");
			return response;
		}
        
    }
    
}