package com.kyc.Controller;
import com.kyc.beans.ResponseBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.ProbableMatchRequest;
import com.kyc.service.ProbableMatch;
import com.kyc.serviceimpl.jwtutil;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
@CrossOrigin
@RestController
@RequestMapping("/")
public class ProbableMatchController
{
	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private ProbableMatch ProbableMatch_Service;
	@PostMapping("/probableMatch")
	public ResponseEntity <?> get_ProbableMatch_Records(@RequestBody ProbableMatchRequest request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = ProbableMatch_Service.get_ProbableMatch_Records(request);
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
	
	@PostMapping("/leProbableMatch")
	public ResponseEntity <?> get_leProbableMatch_Records(@RequestBody ProbableMatchRequest request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = ProbableMatch_Service.get_leProbableMatch_Records(request);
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