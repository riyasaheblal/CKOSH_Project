package com.kyc.Controller;
import com.kyc.beans.ResponseBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.ViewCustomerDetailsRequest;
import com.kyc.model.ViewCustomerStatusRequest;
import com.kyc.service.ViewCustomerStatusService;
import com.kyc.serviceimpl.jwtutil;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
@CrossOrigin
@RestController
@RequestMapping("/")
public class ViewCustomerStatusController
{
	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private ViewCustomerStatusService ViewCustomerStatus_Service;
	
	@PostMapping("/viewCustomerStatus")
	public ResponseEntity<?> get_Customer_Status(@RequestBody ViewCustomerStatusRequest request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = ViewCustomerStatus_Service.get_CustomerStatusResponse(request);
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/viewCustomerDetails")
	public ResponseEntity<?> viewCustomerDetails(@RequestBody ViewCustomerDetailsRequest request){
		
		ResponseBean response = new ResponseBean();
		try
		{
			response = ViewCustomerStatus_Service.getCustomerDetails(request);
		}
		catch (SignatureException ex)
		{
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.UNAUTHORIZED);
		}
		return ResponseEntity.ok(response);
	}
}