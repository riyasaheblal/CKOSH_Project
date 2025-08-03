package com.kyc.Controller;
import com.kyc.beans.ResponseBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.RecentFixesRequest;
import com.kyc.service.RecentFixes;
import com.kyc.serviceimpl.jwtutil;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
@CrossOrigin
@RestController
@RequestMapping("/")
public class RecentFixesController
{
	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private RecentFixes RecentFixes_service;
	@PostMapping("/recentFixes")
	public ResponseEntity <?> get_Recent_Fixes(@RequestBody RecentFixesRequest request)
	{
		ResponseBean response = new ResponseBean();
		try
		{
			response = RecentFixes_service.get_Recent_Fixes(request);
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