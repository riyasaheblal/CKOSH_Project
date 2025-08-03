package com.kyc.constant;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

import org.apache.http.HttpHost;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;
import com.kyc.bankMasterRepository.SFTP_Manager;
import com.kyc.beans.ResponseBean;
import com.kyc.model.CkycNumberSmsUpdate;
import com.kyc.model.UserMasterValidate;
import com.kyc.model.bankMaster;
import com.kyc.model.captchamodel;
import com.kyc.serviceimpl.CaptchaGenerator;

@Service
public class Send_SMS
{


	@Autowired
	private UserLoginRepo userrepo;
	@Autowired
	private errorcodeutility error;
	@Autowired
	private SFTP_Manager sftp;
	@Autowired
	private CaptchaGenerator captchagenerator;

	private static final String DIGITS = "0123456789";
	private static final SecureRandom random = new SecureRandom();

	public boolean sendSms (String customer_name, String customer_mobileNo,String otp,String Bank_Name, String Bank_Brand_Name, String API_SenderID, String API_Username, String API_Password) throws Exception

	//	public static  boolean sendSms () throws Exception
	{
		boolean SMS_Status = false;
		//Dear User, your one-time password (OTP) is 123. Please use this to reset your XYZ account password. RGB
		//	String smsTemplate = "Dear " + customer_name + ", Your CKYC record number " + customer_ckyc_Number + " is registered with Central KYC registry by " + Bank_Name + ", in case of any clarification kindly contact your branch, Thank you for banking with us. " + Bank_Brand_Name;

		//user
		//	String smsTemplate="Dear User Shubham, your one-time password (OTP) for login is "+otp+". RGB";
		//admin	
		String smsTemplate = "Dear User, your one-time password (OTP) is "+otp+". Please use this to reset your "+Bank_Name+" account password. "+Bank_Brand_Name;
		String reqU = "https://hahttp2.myvfirst.com/smpp/sendsms?";
		//     String stRemitterMobileNo = customer_mobileNo.replace("-", "").replace("+", "");
		String stOTPParameters = "username=" + API_Username + "&password=" + API_Password + "&to=" + customer_mobileNo + "&from=" + API_SenderID + "&text=" + URLEncoder.encode(smsTemplate, "UTF-8");
		String requestURL1 = reqU.concat(stOTPParameters);
		System.out.println("URL: " + requestURL1);
		String proxyHost = "10.1.24.97";
		int proxyPort = 8080;
		//        String proxyHost = "10.45.19.6";
		//        int proxyPort = 3128;
		HttpHost proxy = new HttpHost(proxyHost, proxyPort);
		RequestConfig requestConfig = RequestConfig.custom().setProxy(proxy).build();
		try (CloseableHttpClient httpClientSms = HttpClients.custom().setDefaultRequestConfig(requestConfig).build())
		{
			HttpGet httpGet = new HttpGet(new URI(requestURL1));
			try (BufferedReader in = new BufferedReader(new InputStreamReader(httpClientSms.execute(httpGet).getEntity().getContent())))
			{
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null)
				{
					response.append(line);
				}
				System.out.println("Response from server: " + response.toString());
				if (response.toString().equals("Sent."))
				{
					SMS_Status = true;
				}
				else
				{
					SMS_Status = false;
				}
			}
		}
		catch (Exception e)
		{
			System.out.println("Exception in sending message --" + e.getMessage());
			SMS_Status = false;
		}
		return SMS_Status;
	}



	//	public static  String generateOTP() {
	//		// Randomly decide between a 4-digit or 6-digit OTP
	//		int length = (random.nextBoolean()) ? 4 : 6; 
	//		StringBuilder otp = new StringBuilder();
	//
	//		for (int i = 0; i < length; i++) {
	//			otp.append(DIGITS.charAt(random.nextInt(DIGITS.length())));
	//		}
	//
	//		return otp.toString();
	//	}


	public static String generateOTP() {
		int length = 6; // Fixed to 6 digits
		StringBuilder otp = new StringBuilder();

		for (int i = 0; i < length; i++) {
			otp.append(DIGITS.charAt(random.nextInt(DIGITS.length())));
		}

		return otp.toString();
	}


	public ResponseBean tablecheck(String name,String pwd,String bankCode) throws Exception {
		ResponseBean response=new ResponseBean();	
		captchamodel cap=new captchamodel();
		UserMasterValidate data = sftp.checkMobileNo(name,bankCode);
		if(data==null || data.equals(null)) {
			response.setErrorCode(error.ERRORCODE);
			response.setMessage("Please Check this username is not present");
			return response;	 
		}
		Integer idUser_Master = data.getIdUser_Master();
		int signinAttempt2 = data.getSigninAttempt();

		String userName2 = data.getUser_Master_User_Name();
		String password2 = data.getUser_Master_Password();
		System.out.println(password2+" "+userName2);
		System.out.println(signinAttempt2);

		if (signinAttempt2==3) {
			response.setErrorCode(error.ERRORCODE);
			response.setMessage("Your account has been locked. Please contact the administration team to reset your password.");
			return response;
		}

		if(!password2.equals(pwd)) {
			ResponseBean signinattempt = signinattempt(signinAttempt2,idUser_Master,bankCode);
			//			response.setErrorCode(error.ERRORCODE);
			//			response.setMessage("Please Check your password is incorrect");
			return signinattempt;	
		}

		sftp.updateSuccessSignIn(data.getIdUser_Master(),bankCode);

		String checkMobileNo = data.getMobile_no();
		//	String valcode = data.getValidationCode();

		String validationcode = null;

		byte[] captchimage=null;
		System.out.println(checkMobileNo+"   checkMobileNo");
		if(checkMobileNo == null || checkMobileNo.isEmpty()) {
			
			response.setErrorCode(error.passwordExpired);   //Using pwd expired for mobile number
			response.setMessage("Your Mobile Number Doesn't Exist Please Enter Your Mobile Number");
			return response;
			
//			if(data.getUser_Master_Role()==1) {
//				response.setErrorCode(error.ERRORCODE);
//				response.setMessage("Your mobile number is not registered in the system. Please contact your administrator for assistance.");
//				return response;}
//			else {
//				response.setErrorCode(error.ERRORCODE);
//				response.setMessage("Your mobile number is not registered in the system. Please contact your admin for assistance.");
//				return response;
//			}
		}

		String masked = maskMobileNumber(checkMobileNo);

		System.out.println(masked);

	//	String apiEndpoint = ckycSmsUser.getApiEndpoint();
		bankMaster checkBankmaster = sftp.checkBankmaster(bankCode);
		String otpValidation = checkBankmaster.getLoginValidation();
		LocalDateTime now = LocalDateTime.now();
		LocalDateTime otpTimeFromDb = data.getValidateotptime();
		if ("Y".equals(otpValidation)) {
			
			CkycNumberSmsUpdate ckycSmsUser = sftp.ckycSmsUser(bankCode);
			if(ckycSmsUser==null) {
				response.setErrorCode(error.ERRORCODE);
				response.setMessage("Bank Details not found in SMS service. Kindly contact Administrator.");
				return response;
			}
			String bankName = ckycSmsUser.getBankName();
			String bankBrandName = ckycSmsUser.getBankBrandName();
			String username = ckycSmsUser.getUsername();
			String password = ckycSmsUser.getPassword();
			String senderId = ckycSmsUser.getSenderId();
			
			if (otpTimeFromDb != null) {
				Duration duration = Duration.between(otpTimeFromDb, now);
				if (duration.toMinutes() < 2) {
					String fetchCaptchaOtp = sftp.fetchCaptchaOtp(name, pwd, bankCode);
					response.setResponse(fetchCaptchaOtp);
					response.setErrorCode(error.SUCCESSCODE);
					response.setMessage("OTP already sent to your registered mobile number '"+masked+"'. It's valid for 2 minutes.");
					return response;
				}
			}
			validationcode=generateOTP();
			sftp.updateCaptchaUser(name,pwd,bankCode,validationcode,now);
			sendSms (name, checkMobileNo,validationcode, bankName,bankBrandName, senderId, username, password) ;
			response.setErrorCode(error.SUCCESSCODE);
			response.setMessage("OTP Sent to Your Registered MobileNo " +masked +" please check" );
			response.setResponse(validationcode);
		}else {
			captchamodel captchaImg = captchagenerator.generateCaptchaImg();

			validationcode=captchaImg.getText();
			captchimage=captchaImg.getImage();
			cap.setImage(captchimage);
			cap.setText(validationcode);
			now=null;
			sftp.updateCaptchaUser(name,pwd,bankCode,validationcode,now);
			response.setErrorCode(error.SUCCESSCODE);
			response.setResponse(cap);
			response.setMessage("CAPTCHA");

		}
		
		return response;

	}
	
	
	
	public ResponseBean addNumber(String name, String pwd, String bankcode, String mobileNumber) {
		ResponseBean response=new ResponseBean();	

		if(mobileNumber==null || mobileNumber.isEmpty()) {
			response.setErrorCode(error.ERRORCODE);   //Using pwd expired for mobile number
			response.setMessage("Please Enter Your Mobile Number");
			return response;
		}else {
			 boolean validMobile = mobileNumber.matches("^[6-9]\\d{9}$");
			 if(!validMobile) {
					response.setErrorCode(error.ERRORCODE);
					response.setMessage("Invalid mobile number");
					return response;
				}
			 int mobile = sftp.addMobile(name,pwd,bankcode,mobileNumber);
			 if (mobile == 1) {
			        response.setErrorCode(error.SUCCESSCODE);
			        response.setMessage("Your Mobile number " + mobileNumber + " has been updated successfully for user: " + name);
			    } else if (mobile == 0) {
			        response.setErrorCode(error.ERRORCODE);
			        response.setMessage("Update failed: No matching user found for credentials.");
			    } else {
			        response.setErrorCode(error.ERRORCODE);
			        response.setMessage("An error occurred while updating your mobile number. Please try again.");
			    }

			    return response;
		}
		
		
	}

	public static void main(String[] args) throws Exception {
		//sendSms();
		String otp = generateOTP();
		System.out.println("Generated OTP: " + otp);
	}


	// public ResponseBean signinattempt(int signInAttempt, Integer idUser_Master, String bankCode){
	//	ResponseBean response=new ResponseBean();
	//		//int signInAttempt = user.getSignInAttempt();
	//		if(signInAttempt==3) {
	//			response.setErrorCode(error.ERRORCODE);
	//			response.setMessage("You Have Exceed Your Limit Please Reset Your Password");
	//			return response;
	//		}
	//		
	//		
	//		int sum=signInAttempt+1;
	//		int sub=3-sum;
	//		sftp.updatefailedsignin(idUser_Master,bankCode);
	//		System.out.println(signInAttempt+"sssssssssssssssss");
	//		if(signInAttempt==1) {
	//			response.setErrorCode(error.ERRORCODE);
	//			response.setMessage("If you don't know the password, please click on 'Forgot Password'. Otherwise, your account will be locked after repeated incorrect attempts.");
	//			return response;
	//		}
	//		if(signInAttempt==2) {
	//			response.setErrorCode(error.ERRORCODE);
	//			response.setMessage("Your account has been locked. Please contact the administration team to reset your password.");
	//			return response;
	//		}
	////		response.setErrorCode(error.ERRORCODE);
	////		response.setMessage("Invalid Password! you have used "+ sum +" attemp, so "+ sub + " attempts remain");
	////		
	////		return response;
	//	}



	public ResponseBean signinattempt(int signInAttempt, Integer idUser_Master, String bankCode) {
		ResponseBean response = new ResponseBean();

		// Max attempts allowed: 3
		int nextAttempt = signInAttempt + 1;
		int remainingAttempts = 3 - nextAttempt;

		// Update failed sign-in record
		sftp.updatefailedsignin(idUser_Master, bankCode);

		System.out.println("Sign-in attempt #" + signInAttempt);



		if (signInAttempt == 1) {
			response.setErrorCode(error.ERRORCODE);
			response.setMessage("Incorrect password. Use 'Forgot Password' if needed. Multiple failed attempts may lock your account.");
			return response;
		}

		if (signInAttempt == 2) {
			response.setErrorCode(error.Misc);
			response.setMessage("Your account has been locked due to multiple failed login attempts. Please contact the administration team to reset your password.");
			return response;
		}

		// Optional fallback message (if needed)
		response.setErrorCode(error.ERRORCODE);
		response.setMessage("Invalid password. You've used " + nextAttempt + " attempt(s); " + remainingAttempts + " attempt(s) remaining.");
		return response;
	}



	public static String maskMobileNumber(String mobileNumber) {
		if (mobileNumber.equals(null) || mobileNumber.length() < 4) {
			return "Please check — your mobile number is not present. Please contact your administrator.";
		}

		int visibleDigits = 4;
		int totalLength = mobileNumber.length();
		String maskedSection = "*".repeat(totalLength - visibleDigits);
		String visibleSection = mobileNumber.substring(totalLength - visibleDigits);

		return maskedSection + visibleSection;
	}



	public ResponseBean refresh2fa(String name, String pwd, String bankcode) {
		ResponseBean response=new ResponseBean();
		int refresh2fa = sftp.refresh2fa(name,pwd,bankcode);
		if(refresh2fa==0) {
			response.setErrorCode(error.ERRORCODE);
			response.setMessage("Please Enter Your Credentials Properly");
		}else {
			response.setErrorCode(error.ERRORCODE);
			response.setMessage("Refreshed succesfully");
		}
		return response;
	}



	
}