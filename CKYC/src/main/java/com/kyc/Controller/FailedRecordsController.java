package com.kyc.Controller;
import com.kyc.beans.ResponseBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kyc.constant.errorcodeutility;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.model.FailedRecordsRequest;
import com.kyc.service.FailedRecords;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
@CrossOrigin
@RestController
@RequestMapping("/")
public class FailedRecordsController
{
	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;
    @Autowired
    private FailedRecords failed_Records_Service;
    @PostMapping("/failedRecords")
    public ResponseEntity <?> getFailed_Records (@RequestBody FailedRecordsRequest request)
    {
    	ResponseBean response = new ResponseBean();
        try
        {
        	response = failed_Records_Service.getFailed_Records(request);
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
    
    @PostMapping("/updateFailedRecords")
    public ResponseEntity <?> updateFailedRecords(@RequestBody FailedRecordsRequest request)
    {
    	ResponseBean response = new ResponseBean();
        try
        {
        	response = failed_Records_Service.updateFailedRecords(request);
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
    
    
}