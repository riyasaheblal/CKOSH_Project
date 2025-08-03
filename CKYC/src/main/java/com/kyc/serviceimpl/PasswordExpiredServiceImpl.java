package com.kyc.serviceimpl;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.Queue;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankConfig.SchemaContextHolder;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;
import com.kyc.bankMasterRepository.SFTP_Manager;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.Send_SMS;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CkycNumberSmsUpdate;
import com.kyc.model.ExpiredPasswordRequest;
import com.kyc.model.UserMasterValidate;
import com.kyc.model.bankMaster;
import com.kyc.service.ExpiredPasswordService;


// class created by Santosh Salunkhe
@Service
public class PasswordExpiredServiceImpl implements ExpiredPasswordService {

	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private UserLoginRepo repo;
	@Autowired
	private errorcodeutility error;
	@Autowired
	private SFTP_Manager sftp;

	@Override
	public ResponseBean changeExpiredPassword(ExpiredPasswordRequest request) {
		ResponseBean response = new ResponseBean();
		String oldPassword = request.getOldPassword();
		String newPassword = request.getNewPassword();
		Queue<String> recentPasswords = null;
		UserMaster user = null;
		
		if(!isValidPassword(newPassword)) {
			response.setErrorCode(error.ERRORCODE);
			response.setMessage("Invalid password. It must: "
					+ "1. Be 8 to 20 characters long "
					+ "2. Include at least one uppercase letter "
					+ "3. Include at least one lowercase letter "
					+ "4. Include at least one digit "
					+ "5. Include at least one special character "
					+ "6. Should not contain any spaces");
			return response;
		}
		
		SchemaContextHolder.setSchemaType(request.getBankName());

		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String currentDate = now.format(formatter);
		LocalDate localDate = LocalDate.parse(currentDate, formatter);
		Date date = java.sql.Date.valueOf(localDate);

		try {
			user = repo.findbyUserName(request.getUsername());

			String dbOldPass = user.getPassword();
			if (!dbOldPass.equals(oldPassword)) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Old Password does not matched.");
				return response;
			}

		} catch (Exception e) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Error while getting user details");
			e.printStackTrace();
			return response;
		}

		String recentPass = user.getRecentPassword();
		if (recentPass != null && !recentPass.isBlank()) {
			recentPasswords = new LinkedList<>(Arrays.asList(recentPass.split(",")));
			for (String s : recentPasswords) {
				if (s.equals(newPassword)) {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("Cannot use password same as last three passswords you used");
					return response;
				}
			}
		} else if (recentPass == "" || recentPass == null || recentPass.isBlank()) {
			repo.updateExpiredPassword(newPassword, oldPassword, request.getUsername(), date);
			System.out.println("Password updated while recentPass is null :::::::::::::;;");
			response.setErrorCode(errorcode.SUCCESSCODE);
			response.setMessage("Password updated successfully");
			return response;
		}

		recentPasswords.add(oldPassword);
		if (recentPasswords.size() > 3)
			recentPasswords.remove();

		String newRecentPasses = String.join(",", recentPasswords);

		try {
			repo.updateExpiredPassword(newPassword, newRecentPasses, request.getUsername(), date);
			System.out.println("Password updated :::::::::::::;;");
			response.setErrorCode(errorcode.SUCCESSCODE);
			response.setMessage("Password updated successfully");
			return response;
		} catch (Exception e) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Error updating password");
			System.out.println("Exception :::");
			e.printStackTrace();
			return response;
		}
	}
	
	public static boolean isValidPassword(String password) {
        String regex = "^(?=.*[0-9])" +           // at least one digit
                       "(?=.*[a-z])" +            // at least one lowercase letter
                       "(?=.*[A-Z])" +            // at least one uppercase letter
                       "(?=.*[@#$%^&+=])" +       // at least one special character
                       "(?=\\S+$)" +              // no whitespace
                       ".{8,20}$";                // length between 8 and 20

        return password != null && Pattern.matches(regex, password);
    }

	@Override
	public ResponseBean validateOTPAndUpdateForgotPassword(ExpiredPasswordRequest request) {
		ResponseBean response = new ResponseBean();
		String userEnteredOTP = request.getOtp();
		if (userEnteredOTP == null || userEnteredOTP == "") {
			response.setErrorCode(1);
			response.setMessage("OTP cannot be empty.");
			return response;
		}
		String newPassword = request.getNewPassword();
		if(!isValidPassword(newPassword)) {
			response.setErrorCode(error.ERRORCODE);
			response.setMessage("Invalid password. It must: "
					+ "1. Be 8 to 20 characters long "
					+ "2. Include at least one uppercase letter "
					+ "3. Include at least one lowercase letter "
					+ "4. Include at least one digit "
					+ "5. Include at least one special character "
					+ "6. Should not contain any spaces");
			return response;
		}
		Queue<String> recentPasswords = null;
		UserMaster user = null;
		
		SchemaContextHolder.setSchemaType(request.getBankName());

		try {
			user = repo.findbyUserName(request.getUsername());
		} catch (Exception e) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Error while getting user details");
			e.printStackTrace();
			return response;
		}
//		String checkMobileNo = user.getMobileNo();
//		String masked = Send_SMS.maskMobileNumber(checkMobileNo);
		String optFromDB = user.getValidationCode();
		LocalDateTime now = LocalDateTime.now();
		LocalDateTime otpTimeFromDb = user.getValidateOtpTime();
		if (otpTimeFromDb != null) {
			Duration duration = Duration.between(otpTimeFromDb, now);
			if (duration.toMinutes() < 2) {

				if (userEnteredOTP.equals(optFromDB) || userEnteredOTP == optFromDB) {

					// *****************************************
					DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
					String currentDate = now.format(formatter);
					LocalDate localDate = LocalDate.parse(currentDate, formatter);
					Date date = java.sql.Date.valueOf(localDate);
					String recentPass = user.getRecentPassword();
					if (recentPass != null && !recentPass.isBlank()) {
						recentPasswords = new LinkedList<>(Arrays.asList(recentPass.split(",")));
						for (String s : recentPasswords) {
							if (s.equals(newPassword) || newPassword.equals(user.getPassword())) {
								response.setErrorCode(errorcode.ERRORCODE);
								response.setMessage("Cannot use password same as last three passswords you used");
								return response;
							}
						}
					} else if (recentPass == "" || recentPass == null || recentPass.isBlank()) {
						repo.updateExpiredPassword(newPassword, user.getPassword(), request.getUsername(), date);
						System.out.println("Password updated while recentPass is null :::::::::::::;;");
						response.setErrorCode(errorcode.SUCCESSCODE);
						response.setMessage("Password updated successfully");
						return response;
					}

					recentPasswords.add(user.getPassword());
					if (recentPasswords.size() > 3)
						recentPasswords.remove();

					String newRecentPasses = String.join(",", recentPasswords);

					try {
						repo.updateExpiredPassword(newPassword, newRecentPasses, request.getUsername(), date);
						response.setErrorCode(errorcode.SUCCESSCODE);
						response.setMessage("Password updated successfully...!");
						return response;
					} catch (Exception e) {
						response.setErrorCode(errorcode.ERRORCODE);
						response.setMessage("Error updating your password!");
						e.printStackTrace();
						return response;
					}

				} else {
					response.setErrorCode(error.ERRORCODE);
					response.setMessage("Invalid OTP entered...");
					return response;
				}
			} else {
				response.setErrorCode(error.ERRORCODE);
				response.setMessage("OTP expired... Please try resend OTP.");
				return response;
			}
		} else {
			response.setErrorCode(error.ERRORCODE);
			response.setMessage("OTP validation details missing... Please try again or contact the administrator");
			return response;
		}

	}
	
	
	public ResponseBean sendOTPForChangePasswordValidation(ExpiredPasswordRequest request) {

		ResponseBean response = new ResponseBean();
		UserMasterValidate data = null;
		String userName = request.getUsername();
		String bankCode = request.getBankName();
		String passFromRequest = request.getNewPassword();
		try {
			data = sftp.checkMobileNo(userName, bankCode);
		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(1);
			response.setMessage("Something went wrong while getting user details. Please try again...");
			return response;
		}
		if (data != null) {
			
			LocalDate pwdChangeDate = (data.getPassword_Change_Date() != null) ? data.getPassword_Change_Date().toLocalDate() : LocalDate.EPOCH;
			if(LocalDate.now().equals(pwdChangeDate)) {
				response.setErrorCode(1);
				response.setMessage("Password can be changed once a day. For urgent reset, contact Admin.");
				return response;
			}
			
			if(data.getSigninAttempt() == 3 && data.getUser_Master_Role() != 1) {
				response.setErrorCode(1);
				response.setMessage("This user is Locked due to multiple incorrect Log in attempts. Kindly contact Admin to UnLock.");
				return response;
			}
			String recentPass = data.getUser_Master_Recent_Password();
			if (recentPass != null && !recentPass.isBlank() && passFromRequest != null) {
				Queue<String> recentPasswords = new LinkedList<>(Arrays.asList(recentPass.split(",")));
				for (String s : recentPasswords) {
					if (s.equals(passFromRequest) || passFromRequest.equals(data.getUser_Master_Password())) {
						response.setErrorCode(error.ERRORCODE);
						response.setMessage("Cannot use password same as last three passswords you used. You can explore a new combination..!");
						return response;
					}
				}
			}
			String mobileNo = data.getMobile_no();
			if (mobileNo == null || mobileNo.isEmpty()) {
				if (data.getUser_Master_Role() == 1) {
					response.setErrorCode(error.ERRORCODE);
					response.setMessage("Mobile number is not present please contact Administrator");
					return response;
				} else {
					response.setErrorCode(error.ERRORCODE);
					response.setMessage("Mobile number is not present please contact your Admin");
					return response;
				}
			}
			String maskedMobileNo = Send_SMS.maskMobileNumber(mobileNo);
			CkycNumberSmsUpdate ckycSmsUser = sftp.ckycSmsUser(bankCode);
			if (ckycSmsUser != null) {
				String validationcode = null;
				String pwd = data.getUser_Master_Password();
				String bankName = ckycSmsUser.getBankName();
				String bankBrandName = ckycSmsUser.getBankBrandName();
				String username = ckycSmsUser.getUsername();
				String password = ckycSmsUser.getPassword();
				String senderId = ckycSmsUser.getSenderId();
			//	String apiEndpoint = ckycSmsUser.getApiEndpoint();
				bankMaster checkBankmaster = sftp.checkBankmaster(bankCode);
				String otpValidation = checkBankmaster.getLoginValidation();
				LocalDateTime now = LocalDateTime.now();
				LocalDateTime otpTimeFromDb = data.getValidateotptime();
				if ("Y".equals(otpValidation)) {
					if (otpTimeFromDb != null) {
						Duration duration = Duration.between(otpTimeFromDb, now);
						if (duration.toMinutes() < 2) {
							String fetchCaptchaOtp = sftp.fetchCaptchaOtp(userName, pwd, bankCode);
							response.setResponse(fetchCaptchaOtp);
							response.setErrorCode(error.SUCCESSCODE);
							response.setMessage("OTP already sent to your registered mobile number '" + maskedMobileNo
									+ "' It's valid for 2 minutes.");
							return response;
						}
					}
					validationcode = Send_SMS.generateOTP();
					sftp.updateCaptchaUser(userName, pwd, bankCode, validationcode, now);
					try {
						boolean sendSms = new Send_SMS().sendSms(userName, mobileNo, validationcode, bankName, bankBrandName, senderId, username,
								password);
						
						if(!sendSms) {
							response.setErrorCode(error.ERRORCODE);
							response.setMessage("Not connected"+ sendSms);
							return response;
						}
					} catch (Exception e) {
						e.printStackTrace();
						response.setErrorCode(1);
						response.setMessage(
								"OTP Service is temporarily down for some reason. Please try again later. For urgent reset, kindly contact Admin");
						return response;
					}
					try {
						sftp.updateSuccessSignIn(data.getIdUser_Master(), bankCode);
					} catch (Exception e) {
						e.printStackTrace();
						response.setErrorCode(1);
						response.setMessage("Something went wrong while reseting your signIn attempts.");
						return response;
					}
					response.setErrorCode(error.SUCCESSCODE);
					response.setMessage("OTP has been sent to Your registered Mobile No. " + maskedMobileNo);
					response.setResponse(validationcode);
					return response;
				} else {
					response.setErrorCode(1);
					response.setMessage("OTP validation is not enabled for your bank. Kindly contact Admin to Reset your Password.");
					return response;
				}

			} else {
				response.setErrorCode(error.ERRORCODE);
				response.setMessage("The Bank Code you entered does not exists.");
				return response;
			}
		} else {
			response.setErrorCode(error.ERRORCODE);
			response.setMessage("Please Check again... This username does not exists.");
			return response;
		}
	}

}
