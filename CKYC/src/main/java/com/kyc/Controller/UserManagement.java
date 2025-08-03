package com.kyc.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.Resetpassword;
import com.kyc.model.UserLockUnlockDTO;
import com.kyc.model.UserManagementReq;
import com.kyc.service.UserManagmentService;
import com.kyc.serviceimpl.AdminAccess;
import com.kyc.serviceimpl.PasswordGenerator;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

import io.swagger.v3.oas.annotations.Operation;

@CrossOrigin
@RestController
@RequestMapping("/")
public class UserManagement {

	@Autowired
	private jwtutil jwt;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private UserManagmentService userManagmentService;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private PasswordGenerator random;
	@Autowired
	private AdminAccess admin;
	@Autowired
	private UserLoginRepo repo;

	@Operation(summary = "Get userid details ", description = "Get userid details : request required::: token,userId,type :1"
			+ "Through branch getting userID: request required::: token,branch,type: 2")
	@PostMapping("/bulkUserUpload")
	public ResponseEntity<?> uploadCSV(@RequestParam("file") MultipartFile file, @RequestParam("token") String token) {

		ResponseBean response = new ResponseBean();
		// Token validation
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

		// String extractUserId=jwt.extractuserId(token);
		try {
			List<Map<String, String>> failedRows = userManagmentService.uploadUsersFromCSV(file);
			return ResponseEntity.ok(
					Map.of("status", "completed", "notInsertedCount", failedRows.size(), "notInserted", failedRows));
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
		}
	}

	@Operation(summary = "Get userid details ", description = "Get userid details : request required::: token,userId,type :1"
			+ "Through branch getting userID: request required::: token,branch,type: 2")
	@PostMapping("/searchUser")
	public ResponseEntity<?> SearchUser(@RequestBody UserManagementReq req) {
		String token = req.getToken();
		String userId = req.getUserId();
		String branch = req.getBranch();
		int type = req.getType();
		ResponseBean response = new ResponseBean();
		// Token validation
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
		try {

			// search by user
			if (type == 1) {
				if (userId == null || userId.isEmpty()) {
					response.setMessage("Please Check userId is null");
					response.setErrorCode(errorcode.ERRORCODE);
					return ResponseEntity.ok(response);
				}
				response = userManagmentService.SearchUser(userId);
			}

			else if (type == 2) {
				if (branch == null || branch.isEmpty()) {
					response.setMessage("Please Check branch is null");
					response.setErrorCode(errorcode.ERRORCODE);
					return ResponseEntity.ok(response);
				}
				response = userManagmentService.SearchbranchanduserId(branch);
			} else {
				response.setMessage("Please Enter Type");
				response.setErrorCode(errorcode.ERRORCODE);
				return ResponseEntity.ok(response);
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Get count", description = "Request Required::token")
	@PostMapping("/getcount")
	public ResponseEntity<?> getCount(@RequestBody UserManagementReq req) {
		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		// Token validation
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
		try {

			response = userManagmentService.getUSerCount();

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);

	}

	@Operation(summary = "Update user", description = "Request Required::token,firstName,lastName,cersaiId,password,regionCode,role,userStatus,confirmPassword,userId,branch,email")
	@PostMapping("/updateUser")
	public ResponseEntity<?> UpdateUser(@RequestBody UserManagementReq req) {
		String token = req.getToken();
		String userId = req.getUserId();
		String branch = req.getBranch();
		String cersaiId = req.getCersaiId();
		//String confirmPassword = req.getConfirmPassword();
		String email = req.getEmail();
		String firstName = req.getFirstName();
		String lastName = req.getLastName();
		//String password = req.getPassword();
		String regionCode = req.getRegionCode();
		String role1 = req.getRole();
		 int role = Integer.parseInt(role1);
		String userstatus = req.getUserStatus();

		ResponseBean response = new ResponseBean();
		// Token validation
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

		if (firstName == null ||  branch == null || lastName == null || role == 0 ||
			firstName.isEmpty()  || branch.isEmpty() || lastName.isEmpty()  || email.isEmpty()) {
			response.setMessage("Required Fields Cannot be empty");
			response.setErrorCode(errorcode.ERRORCODE);
			return ResponseEntity.ok(response);
		}
		try {
			response = userManagmentService.UpdateUser(userId, branch, cersaiId, email, firstName,
					lastName, regionCode, role, userstatus);

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Add user", description = "Request Required::token,firstName,lastName,cersaiId,password,regionCode,role,userStatus,confirmPassword,userId,branch,email")
	@PostMapping("/addUser")
	public ResponseEntity<?> AddUser(@RequestBody UserManagementReq req) {
		String token = req.getToken();
		String userId = req.getUserId();
		String branch = req.getBranch();
		String cersaiId = req.getCersaiId();
		String confirmPassword = req.getConfirmPassword();
		String email = req.getEmail();
		String firstName = req.getFirstName();
		String lastName = req.getLastName();
		String password = req.getPassword();
		String regionCode = req.getRegionCode();
		String role = req.getRole();
		String mobileNumber = req.getMobileNumber();

		ResponseBean response = new ResponseBean();
		// Token validation
		if (!tokenvalidation.validateToken(token)) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}

		if(userId==null|| firstName==null || password==null || branch==null || lastName==null || confirmPassword==null || role==null ||
				userId.isEmpty() ||	firstName.isEmpty() || password.isEmpty() || branch.isEmpty() || lastName.isEmpty() || confirmPassword.isEmpty() || role.isEmpty()
				|| email.isEmpty() || mobileNumber==null || mobileNumber.isEmpty()) {
			response.setMessage("Required Fields Cannot be Empty");
			response.setErrorCode(errorcode.ERRORCODE);
			return ResponseEntity.ok(response);
		}
		try {

			String extractuserId = jwt.extractuserId(token);
			String bankCode = jwt.extractBankCode(token);
			System.out.println(extractuserId);

			response = userManagmentService.addUserId(userId,branch,cersaiId,confirmPassword,email,firstName,lastName,password,regionCode,role,extractuserId,bankCode,mobileNumber);

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "get role", description = "Request Required::token")
	@PostMapping("/getRole")
	public ResponseEntity<?> getrole(@RequestBody UserManagementReq req) {
		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		// Token validation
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

		try {

			response = userManagmentService.getRole();

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "UserList", description = "Request Required::token")
	@PostMapping("/getListUser")
	public ResponseEntity<?> userList(@RequestBody UserManagementReq req) {
		String token = req.getToken();
		ResponseBean response = new ResponseBean();
		// Token validation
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

		try {

			response = userManagmentService.getUSerList();

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);

	}

	@Operation(summary = "Resetpwd", description = "Request Required::token,userId")
	@PostMapping("/userResetPassword")
	public ResponseEntity<?> resetpwd(@RequestBody Resetpassword req) {
		ResponseBean response = new ResponseBean();
		String token = req.getToken();
		// Token validation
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

		String userId = req.getUserId();
		String defaultpassword = random.generatePassword();
        
		try {
			if (userId.isEmpty() || userId == null) {
				response.setMessage("Please check userId cannot be null");
				response.setErrorCode(errorcode.ERRORCODE);
				return ResponseEntity.ok(response);
			}
			response = userManagmentService.resetpwd(userId, defaultpassword,req);

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "downloadlist", description = "Request Required::token,start,length")
	@PostMapping("/userDownloadList")
	public ResponseEntity<?> downlaodlist(@RequestBody UserManagementReq req) {
		String token = req.getToken();
		int length = req.getLength();
		int start = req.getStart();

		ResponseBean response = new ResponseBean();
		// Token validation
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

		try {

			response = userManagmentService.downloadlist(start, length);

		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Lock_Or_Unlock_User", description = "Request Required::token,type,userName")
	@PostMapping("/lockUnlockUser")
	public ResponseEntity<ResponseBean> Admin_Func_Lock_Unlock(@RequestBody UserLockUnlockDTO req) {

		int user = 0;
		String Username = req.getUserName();

		ResponseBean response = new ResponseBean();
		// Token validation
		if (!tokenvalidation.validateToken(req.getToken())) {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.ok(response);
		}

		boolean adminRole = admin.Adminrole(req.getToken());
	
		// Admin Put Checker Maker Username for Unlock
		if (adminRole) {
			
		
			String findroleByUsername = repo.findroleByUsername(Username);
			if(!findroleByUsername.isEmpty() && findroleByUsername.equals("1")) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Admin User Cannot Lock or Unlock Admin Users ");
				return ResponseEntity.ok(response);
			}
			int signinAttempt = 0;
			if (req.getType().equals("U")) {
				signinAttempt = 0;
			} else if (req.getType().equals("L")) {
				signinAttempt = 3;
			} else {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Invalid Type ");
				return ResponseEntity.ok(response);
			}

			
			try {
				
				String isDeleted = repo.getIsDeleted(Username);
				System.out.println("Is Dellllletted"+ isDeleted);
				if(isDeleted.equals("Y")){
					response.setMessage("We couldn’t find the user. Please reach out to your administrator for assistance.");
					response.setErrorCode(errorcode.SUCCESSCODE);
					return ResponseEntity.ok(response);
				}
				
				user = userManagmentService.AdminFunc(Username, signinAttempt);
			} catch (Exception e) {
				
				
				e.printStackTrace();
				response.setMessage("Something went wrong!");
				response.setErrorCode(errorcode.ERRORCODE);
				return ResponseEntity.ok(response);
			}

			if (user > 0) {
				String message = (signinAttempt == 0) ? "The user has been unlocked successfully."
						: "The user has been Locked successfully.";
				response.setMessage(message );
				response.setErrorCode(errorcode.SUCCESSCODE);
				return ResponseEntity.ok(response);
			} else
			{
				response.setMessage("User does not exist.");
				response.setErrorCode(errorcode.ERRORCODE);
				return ResponseEntity.ok(response);
			}

		} else {
			response.setMessage("Access to unlock a user is restricted to admin only.");
			response.setErrorCode(errorcode.ERRORCODE);
			return ResponseEntity.ok(response);
		}

		

//		return ResponseEntity.ok(response);

	}
}
