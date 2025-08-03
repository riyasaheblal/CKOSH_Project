package com.kyc.Controller;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.BankConfig.SchemaContextHolder;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.beans.ResponseBean;
import com.kyc.config.CustomLogger;
import com.kyc.constant.Send_SMS;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.AddMobileNumber;
import com.kyc.model.DashboardRequest;
import com.kyc.model.DashboardResponse;
import com.kyc.model.Login;
import com.kyc.model.LogoutRequest;
import com.kyc.model.PasswordReset;
import com.kyc.model.TwoFactorAuth;
import com.kyc.service.BankManager;
import com.kyc.service.LoginService;
import com.kyc.serviceimpl.TokenBlacklistService;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


@CrossOrigin
@RestController
@RequestMapping("/")
public class loginController {
	@Autowired
	private  BankManager bankdetails;
	@Autowired
	private jwtutil jwt;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private LoginService loginuser;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private TokenBlacklistService tokenBlacklistService;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private Send_SMS smssend;


	
	
	 @GetMapping("/fail")
	    public ResponseEntity<?> throwError() {
			throw new RuntimeException("Simulated crash");
		}
	       
	
	
	@PostMapping("/login")
	public ResponseEntity<?> login (@Valid @RequestBody Login login)
	{
		ResponseBean loginresponse = new ResponseBean();
		try {
			SchemaContextHolder.setSchemaType(login.getBankCode());
			loginresponse = loginuser.uservalidation(login);
		}
		catch(Exception ex) {

			loginresponse.setErrorCode(errodcode.ERRORCODE);
			loginresponse.setMessage("Error while logging in");
			CustomLogger.log("Checking theb loggs:: " + ex , "S");
			return ResponseEntity.ok(loginresponse);
			//return new ResponseEntity<ResponseBean>(loginresponse, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(loginresponse);
	}

	@PostMapping("/{bankcode}")
	public ResponseEntity<?> bankdetails(@PathVariable String bankcode){
		ResponseBean responsebean = new ResponseBean();
		try 
		{
			if (bankcode == null || bankcode.trim().isEmpty()) 
			{
				responsebean.setErrorCode(errodcode.ERRORCODE);
				responsebean.setMessage("Invalid bank code");
				return new ResponseEntity<>(responsebean, HttpStatus.BAD_REQUEST);
			}

			responsebean = bankdetails.getbankdetails(bankcode);
			if(responsebean.getMessage().equals("Bank doesn't exist")) 
			{
				
				responsebean.setErrorCode(errodcode.ERRORCODE);
				responsebean.setMessage("Bank doesn't exist");
				//return new ResponseEntity<>(responsebean, HttpStatus.CONFLICT);
				return  ResponseEntity.ok(responsebean);

			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			responsebean.setErrorCode(errodcode.ERRORCODE);
			responsebean.setMessage("Internal Server Error");
			return new ResponseEntity<ResponseBean>(responsebean, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return  ResponseEntity.ok(responsebean);

	}

	@PostMapping("/resetPassword")
	public ResponseEntity<?> resetpassword(@Valid @RequestBody PasswordReset user, HttpSession session){
		ResponseBean response = new ResponseBean ();
		try{

			System.out.println(jwt.validateToken(user.getToken()));

			String bankcode = jwt.extractBankCode(user.getToken());
			System.out.println(bankcode+">>>>");
			SchemaContextHolder.setSchemaType(bankcode);
			response = loginuser.resetpassword(user);
		}
		catch (SignatureException e) {
			e.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();			
			response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("Internal Server Error");
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}


	@PostMapping("/dashboard")
	public ResponseEntity<?> getDashboard(@RequestBody DashboardRequest request){
		DashboardResponse response = new DashboardResponse ();
		try{

			response = loginuser.getDashboard(request);
		}catch (SignatureException e) {
			e.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			//	response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<DashboardResponse>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		catch(Exception ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.ERRORCODE);
			//		response.setMessage("Internal Server Error");
			return new ResponseEntity<DashboardResponse>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return  ResponseEntity.ok(response);
	}

	@PostMapping("/logout")
	public ResponseEntity<?> handleFileUpload(@RequestBody LogoutRequest Request) {
		ResponseBean response = new ResponseBean();
		String token = Request.getToken();

		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errodcode.reLoginMsg);
			response.setErrorCode(errodcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}

		try {

			// Extract userId and bankCode from the token
			String userId = jwt.extractuserId(token);
			String bankCode = jwt.extractBankCode(token);
			LocalDateTime currentDateTime = LocalDateTime.now();

			int updateSuccesslogout = userRepo.updateSuccesslogout(userId,currentDateTime);
			if(updateSuccesslogout==1) {
				tokenBlacklistService.addToBlacklist(token);

				response.setMessage("Logout successful for userId: " + userId + " and bankCode: " + bankCode);
				response.setErrorCode(errodcode.SUCCESSCODE);}

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
		}

		return ResponseEntity.ok(response);
	}


	@PostMapping("/validateLogin")
	public ResponseEntity<?> TwoFactoAuthetication(@RequestBody TwoFactorAuth Request){
		ResponseBean response=new ResponseBean();
		try{


		
			String name=Request.getLoginId();
			String pwd=Request.getPassword();
			String bankcode=Request.getBankCode();
			System.out.println(name+" name + pwd:: "+ pwd);
			response=smssend.tablecheck(name,pwd,bankcode);

		}catch (SignatureException e) {
			e.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			//	response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		catch(Exception ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.ERRORCODE);
			//		response.setMessage("Internal Server Error");
			return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return  ResponseEntity.ok(response);
	}


	@PostMapping("/addMobileNumber")
	public ResponseEntity<?> AddMobileNumber(@RequestBody AddMobileNumber Request){
		ResponseBean response=new ResponseBean();
		try{


		
			String name=Request.getLoginId();
			String pwd=Request.getPassword();
			String bankcode=Request.getBankCode();
			String mobileNumber=Request.getMobileNumber();
			System.out.println(name+" name + pwd:: "+ pwd);
			response=smssend.addNumber(name,pwd,bankcode,mobileNumber);

		}catch (SignatureException e) {
			e.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			//	response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		catch(Exception ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.ERRORCODE);
			//		response.setMessage("Internal Server Error");
			return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return  ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/refresh2FA")
	public ResponseEntity<?> Refresh2FA(@RequestBody TwoFactorAuth Request){
		ResponseBean response=new ResponseBean();
		try{


			
			String name=Request.getLoginId();
			String pwd=Request.getPassword();
			String bankcode=Request.getBankCode();
			response=smssend.refresh2fa(name,pwd,bankcode);

		}catch (SignatureException e) {
			e.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			//	response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		catch(Exception ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.ERRORCODE);
			//		response.setMessage("Internal Server Error");
			return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return  ResponseEntity.ok(response);
	}

}
