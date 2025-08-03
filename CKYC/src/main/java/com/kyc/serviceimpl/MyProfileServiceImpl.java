package com.kyc.serviceimpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.MyProfileRequest;
import com.kyc.model.MyProfileResponse;
import com.kyc.model.PendingCkycAssignedRecordsCount;
import com.kyc.model.ProfileRequest;
import com.kyc.model.ProfileResponse;
import com.kyc.service.MyProfileService;

@Service
public class MyProfileServiceImpl implements MyProfileService {

	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private Ckyc_customerRepository repo;

	@Autowired
	private UserLoginRepo userLoginRepo;

	@Override
	public ResponseBean updateProfileDetails(MyProfileRequest request) {
		System.out.println(request.toString());
		String rowId = request.getRowId();
		String userMasterUserName = request.getUsername();
		String userMasterRole = request.getRole();
		String firstName = request.getFirstName();
		String lastName = request.getLastName();
		String email = request.getEmail();
		String idUser_Master = request.getRowId();
		String oldPassword = request.getOldPassword();
		String newPassword = request.getNewPassword();
		String flag = request.getPasswordFlag();

		ResponseBean response = new ResponseBean();

		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			System.out.println("userid : " + userid);
			UserMaster user = userRepo.findbyUserName(userid);

			List<String> recentPasswords = new ArrayList<>();

			if (user != null) {

				String recentPassword = user.getRecentPassword();
				System.out.println("recentPassword ==> " + recentPassword);

				if (recentPassword != null && !recentPassword.isEmpty()) {
					String[] parts = recentPassword.split(",");
					System.out.println("parts ==> " + parts);
					// List<String> recentPasswords = new ArrayList<>(Arrays.asList(parts));
					recentPasswords = new ArrayList<>(Arrays.asList(parts));
					System.out.println(recentPasswords.size());

				} else {
					System.out.println("No recent password history available.");
				}
				int updateStatus = 0;

				if ("Y".equals(flag)) {

					if (oldPassword.equals(newPassword)) {
						System.out.println("old password and new password should not be same");
						response.setMessage("old password and new password should not be same");
						response.setErrorCode(1);
						return response;
					}

					for (String recentPass : recentPasswords) {
						if (recentPass.equals(newPassword)) {
							System.out.println("You are not allowed to use any of the last three passwords");
							response.setMessage("You are not allowed to use any of the last three passwords");
							response.setErrorCode(1);
							return response;
						}
					}

					// Add the new password and ensure the list size is at most 3
					recentPasswords.add(oldPassword);
					if (recentPasswords.size() > 3) {
						recentPasswords.remove(0); // Remove the oldest password
					}

					String updatedRecentPassword = String.join(",", recentPasswords);

					System.out.println("updatedRecentPassword ==> " + updatedRecentPassword);

					LocalDate passwordChangeDate = LocalDate.now();
					System.out.println("passwordChangeDate ==> " + passwordChangeDate);

					updateStatus = userLoginRepo.updateUserPassword(rowId, userMasterUserName, userMasterRole,
							oldPassword, newPassword, passwordChangeDate, updatedRecentPassword, firstName, lastName,
							email);

					if (updateStatus == 1) {
						System.out.println("Password updated successfully");
						response.setMessage("Password updated successfully");
						response.setErrorCode(0);
						return response;
					} else {
						System.out.println("old password is invalid");
						response.setMessage("old password is invalid");
						response.setErrorCode(1);
						return response;
					}
				} else {
					// Update user details
					int updateUser = userLoginRepo.updateUserDetails(firstName, lastName, email, idUser_Master,
							userMasterUserName, userMasterRole);

					System.out.println("updateUser ==> " + updateUser);

					if (updateUser == 1) {
						UserMaster userDetails = userLoginRepo.findUserDetails(idUser_Master);

						MyProfileResponse res = new MyProfileResponse();
						res.setRowId(String.valueOf(userDetails.getIdUserMaster()));
						res.setFirstName(userDetails.getFirstName());
						res.setLastName(userDetails.getLastName());
						res.setEmail(userDetails.getEmailId());
						res.setRole(String.valueOf(userDetails.getRole()));
						res.setUserMasterUserName(userDetails.getUserName());
						res.setUser_Master_Password(userDetails.getPassword());
						res.setUserMasterRecentPassword(userDetails.getRecentPassword());

						// Set the successful response
						System.out.println("Profile updated successfully");
						response.setMessage("Profile updated successfully");
						// response.setResponse(res);
						response.setErrorCode(0);
					} else {
						System.out.println("Failed to update profile");
						response.setMessage("Failed to update profile");
						response.setErrorCode(1);
					}
				}
			} else {
				System.out.println("User not found");
				response.setMessage("User not found");
				response.setErrorCode(1);
			}
		} else {
			System.out.println("Kindly ReLogin");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}

		return response;
	}

	@Override
	public ResponseBean getProfileDetails(ProfileRequest request) {
		System.out.println(request.toString());
		String rowId = request.getRowId();
		String userMasterUserName = request.getUserName();
		String userMasterRole = request.getRole();

		ResponseBean response = new ResponseBean();

		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			System.out.println("userid : " + userid);
			UserMaster user = userRepo.findbyUserName(userid);

			if (user != null) {

				UserMaster userInfo = userLoginRepo.getUserInfo(rowId, userMasterUserName, userMasterRole);
				if (userInfo != null) {
					ProfileResponse res = new ProfileResponse();
					res.setFirstName(userInfo.getFirstName());
					res.setLastName(userInfo.getLastName());
					res.setEmail(userInfo.getEmailId());
					res.setRecentPassword(userInfo.getRecentPassword());
					res.setPassword(userInfo.getPassword());

					response.setMessage("User profile Details");
					response.setResponse(res);
					response.setErrorCode(0);

					return response;
				} else {
					response.setMessage("Failed to get user details");
					response.setErrorCode(1);
				}

			} else {
				response.setMessage("Use not found");
				response.setErrorCode(0);
			}

		} else {
			System.out.println("Kindly ReLogin");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}

		return response;
	}

//	@Override
//	public ResponseBean updateProfileDetails(MyProfileRequest request) {
//	    System.out.println(request.toString());
//	    String rowId = request.getRowId();
//	    String userMasterUserName = request.getUsername();
//	    String userMasterRole = request.getRole();
//	    String firstName = request.getFirstName();
//	    String lastName = request.getLastName();
//	    String email = request.getEmail();
//	    String idUser_Master = request.getRowId();
//	    String oldPassword = request.getOldPassword();
//	    String newPassword = request.getNewPassword();
//	    String flag = request.getPasswordFlag();
//
//	    ResponseBean response = new ResponseBean();
//
//	    if (tokenvalidation.validateToken(request.getToken())) {
//	        String userid = jwt.extractuserId(request.getToken());
//	        System.out.println("userid : " + userid);
//	        UserMaster user = userRepo.findbyUserName(userid);
//
//	        if (user != null) {
//	            // Retrieve the recent passwords
//	            String recentPassword = user.getRecentPassword();
//	            List<String> recentPasswords = new ArrayList<>();
//
//	            if (recentPassword != null && !recentPassword.isEmpty()) {
//	                // Clean up the recent password string and split by comma
//	                String cleanPasswordList = recentPassword.replace("[", "").replace("]", "");
//	                System.out.println("Cleaned recent passwords: " + cleanPasswordList);
//	                recentPasswords = new ArrayList<>(Arrays.asList(cleanPasswordList.split(",\\s*")));
//	                System.out.println("Recent passwords: " + recentPasswords);
//	            }
//
//	            // Check if the new password is already in the list of recent passwords
//	            if (recentPasswords.contains(newPassword)) {
//	                System.out.println("Can't use one of the last 3 passwords");
//	                response.setMessage("Can't use one of the last 3 passwords");
//	                response.setErrorCode(1);
//	                return response;
//	            }
//
//	            // Add the new password to the history and trim the list to the last 3 passwords
//	            recentPasswords.add(newPassword);
//	            if (recentPasswords.size() > 3) {
//	                recentPasswords.remove(0); // Remove the oldest password
//	            }
//
//	            // Join the list back into a comma-separated string for storage
//	            String updatedRecentPassword = String.join(", ", recentPasswords);
//	            System.out.println("Updated recent passwords: " + updatedRecentPassword);
//
//	            LocalDate passwordChangeDate = LocalDate.now();
//	            System.out.println("Password change date: " + passwordChangeDate);
//
//	            int updateStatus = 0;
//
//	            if ("Y".equals(flag)) {
//	                // Check if the new password is part of the updated recent password list
//	                if (updatedRecentPassword.contains(newPassword)) {
//	                    System.out.println("Can't use the new password because it's already in the last 3 passwords.");
//	                    response.setMessage("Can't use the new password because it's already in the last 3 passwords.");
//	                    response.setErrorCode(1);
//	                    return response;
//	                }
//
//	                // Proceed to update the password
//	                updateStatus = userLoginRepo.updateUserPassword(rowId, userMasterUserName, userMasterRole,
//	                        oldPassword, newPassword, passwordChangeDate, updatedRecentPassword, firstName, lastName, email);
//
//	                if (updateStatus == 1) {
//	                    System.out.println("Password updated successfully");
//	                    response.setMessage("Password updated successfully");
//	                    response.setErrorCode(0);
//	                    return response;
//	                } else {
//	                    System.out.println("Failed to update password");
//	                    response.setMessage("Failed to update password");
//	                    response.setErrorCode(1);
//	                    return response;
//	                }
//	            } else {
//	                // Update user details (no password change)
//	                int updateUser = userLoginRepo.updateUserDetails(firstName, lastName, email, idUser_Master,
//	                        userMasterUserName, userMasterRole);
//
//	                System.out.println("User details update status: " + updateUser);
//
//	                if (updateUser == 1) {
//	                    UserMaster userDetails = userLoginRepo.findUserDetails(idUser_Master);
//
//	                    MyProfileResponse res = new MyProfileResponse();
//	                    res.setRowId(String.valueOf(userDetails.getIdUserMaster()));
//	                    res.setFirstName(userDetails.getFirstName());
//	                    res.setLastName(userDetails.getLastName());
//	                    res.setEmail(userDetails.getEmailId());
//	                    res.setRole(String.valueOf(userDetails.getRole()));
//	                    res.setUserMasterUserName(userDetails.getUserName());
//	                    res.setUser_Master_Password(userDetails.getPassword());
//	                    res.setUserMasterRecentPassword(userDetails.getRecentPassword());
//
//	                    // Set the successful response
//	                    System.out.println("Profile updated successfully");
//	                    response.setMessage("Profile updated successfully");
//	                    response.setResponse(res);
//	                    response.setErrorCode(0);
//	                } else {
//	                    System.out.println("Failed to update profile");
//	                    response.setMessage("Failed to update profile");
//	                    response.setErrorCode(1);
//	                }
//	            }
//	        } else {
//	            System.out.println("User not found");
//	            response.setMessage("User not found");
//	            response.setErrorCode(1);
//	        }
//	    } else {
//	        System.out.println("Kindly ReLogin");
//	        response.setMessage(errorcode.reLoginMsg);
//	        response.setErrorCode(errorcode.unAuthenticated);
//	    }
//
//	    return response;
//	}

}
