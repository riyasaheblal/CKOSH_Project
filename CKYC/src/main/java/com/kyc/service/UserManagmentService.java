package com.kyc.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kyc.BankRepository.RoleMasterRepo;
import com.kyc.BankRepository.UserLoginRepo;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;


import java.io.*;

import com.kyc.BankConfig.JdbcTemplateAcess;

import com.kyc.Bankentity.RoleMaster;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.Resetpassword;
import com.kyc.model.UserManagementdownload;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
@Service
public class UserManagmentService {


	
	@Autowired
	private UserLoginRepo userLoginRepo;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private JdbcTemplateAcess jdbctemplate;
	@Autowired
	private RoleMasterRepo repo;
	public ResponseBean SearchUser(String userId) {
		ResponseBean response=new ResponseBean();
		UserMaster searchById = userLoginRepo.searchById(userId);
		System.out.println("UserManagmentService.SearchUser() :: "+ (searchById==null) + " "+ searchById );
		if(searchById==null) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("User Not Found");
		}else {
			
			   int userForAdminExist = userLoginRepo.userForAdminExist(userId);
				if(userForAdminExist==1) {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("Admin user are not allow to edit its own or admin data");
					return response;
				}
			response.setErrorCode(errorcode.SUCCESSCODE);
			response.setMessage("Check User");
			Map<String, Object> user = new HashMap<>();
			user.put("userId", searchById.getUserName());
			user.put("firstName", searchById.getFirstName());
	//		user.put("password", searchById.getPassword());
			user.put("branch", searchById.getBranch());
			user.put("cersaiId", searchById.getCkycId());
			user.put("email", searchById.getEmailId());
			user.put("lastName", searchById.getLastName());
			//user.put("confirmPassword", searchById.getPassword());
			RoleMaster ro = repo.findByRoleId(searchById.getRole());
			String role1 = ro.getRole_Master_Role_Name();
			System.out.println(role1);
			user.put("role", role1);
			user.put("regionCode", searchById.getCkycRegionCode());
			user.put("userStatus", searchById.getIsDeleted());
			response.setResponse(user);
		}
		return response;
	}

	public ResponseBean getRole() {
		ResponseBean response=new ResponseBean();

		// TODO Auto-generated method stub
		List<RoleMaster> allRoles = userLoginRepo.getAllRoles();
		response.setErrorCode(errorcode.ERRORCODE);
		response.setMessage("User Not Found");
		response.setResponse(allRoles);
		return response;
	}

	public ResponseBean UpdateUser(String userId, String branch, String cersaiId,  String email,
			String firstName, String lastName, String regionCode, Integer role,String userstatus) {
		ResponseBean response=new ResponseBean();
		int branchcode = Integer.parseInt(branch);
        System.out.println(userId + "userIdddddddd");
        System.out.println(role);
//        RoleMaster ro = repo.findByRoleId(role);
//		String role1 = ro.getRole_Master_Role_Name();
//		System.out.println(role1);
		int updateUserDetails = userLoginRepo.updateUserDetails(firstName,lastName, role, branch, cersaiId, regionCode,email,userstatus,userId,branchcode);

		if(updateUserDetails>0) {
			response.setErrorCode(errorcode.SUCCESSCODE);
			response.setMessage("User Details updated succesfully");
			ResponseBean searchUser = SearchUser(userId);
			response.setResponse(searchUser);
		}else {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Please check the user is present");
		}
		return response;
	}

	public ResponseBean addUserId(String userId, String branch, String cersaiId, String confirmPassword, String email,
			String firstName, String lastName, String password, String regionCode, String role, String extractuserId,String bankcode, String mobileNumber) {
		ResponseBean response=new ResponseBean();

		String action = "Create";
		System.out.println(bankcode);
		// Calculate user limits
		int branchCount = userLoginRepo.getBranchCount();    //439
		int limit = getUserCreationLimit(bankcode,extractuserId);     //4
		System.out.println(limit);
		int allowedUsers = branchCount * limit;          //439*4=1756     3969
		int userCount = userLoginRepo.getUserCount();    //   2254
	// int allowedUsers = 1000;
	//	int userCount = 10;
		System.out.println(userCount+" "+allowedUsers);   //  2805<=1756
		if (userCount <= allowedUsers) {
			System.out.println(userId);
			System.out.println(userLoginRepo.userAlreadyExist(userId));
			if (userLoginRepo.userAlreadyExist(userId)>=1) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("User Already Exist ");

			}else {
				boolean valid = isValidMobileNumber(mobileNumber);
				if(!valid) {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("phone number should be 10 digit");
					return response;
				}
				String branch3=branch;
				System.out.println(role+ "roleeeeeeeeeee");
				if(role.equals("3") || role.equals("4")) {
					int userRole = userLoginRepo.userRole(role);
					branch3=null;
					System.out.println(branch);
					if(userRole!=0) {
						response.setErrorCode(errorcode.ERRORCODE);
						response.setMessage("User Already Exist For this UserRole "+ role);
						return response;
					}
					if(!branch.toUpperCase().contains("HO") && !branch.toUpperCase().contains("RO")) {
					//if (!branch.equals("HO") && !branch.equals("RO")) {
					    response.setErrorCode(errorcode.ERRORCODE);
					    response.setMessage("For userRole 3 and 4, branch should be HO or RO.");
					    return response;
					}

					
				}
//				RoleMaster ro = repo.findByRoleName(role);
//				System.out.println(ro + "roooooo");
//				Integer role1 = ro.getIdRole_Master();
//				System.out.println(role1+ "roleeeeeeeeeee111111");
				Integer role1 = Integer.valueOf(role);
				
				userLoginRepo.addUserToUserMaster(firstName, lastName, userId, password, role1, cersaiId, regionCode, branch3, email, extractuserId, branch, extractuserId,mobileNumber);
			//	userLoginRepo.addUserToHistoryMaster(firstName, lastName, userId, password, role, cersaiId, regionCode, branch, email, extractuserId, action, branch, extractuserId,mobileNumber);
				response.setErrorCode(errorcode.SUCCESSCODE);
				response.setMessage("User Added Successfully");
			}

			//	return response;
		}else {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Reached user creation limit please deactivate users..");
		}
		return response;
	}


	public boolean isValidMobileNumber(String mobileNumber) {
	    return mobileNumber != null && mobileNumber.matches("\\d{10}");
	}


	public int getUserCreationLimit(String bankShortName, String institutionId) {
		System.out.println(institutionId+" ::institutionId");
		String query = "SELECT user_creation_multiplying_factor FROM Bank_Master WHERE Bank_Master_Short_Name = ?";

		try {

//			Integer result = jdbctemplate.Connect2BankDB(bankShortName, "1")
//					.queryForObject(query, new Object[] { institutionId }, Integer.class);
//
//			if (result == null) {
//				return 0;  // Return default value if result is null
//			}
//
//			return result;  // Return the result if not null
			
			
			List<Integer> results = jdbctemplate.Connect2BankDB(bankShortName, "1")
				    .query(query, new Object[] { bankShortName }, (rs, rowNum) -> rs.getInt("user_creation_multiplying_factor"));

				if (results.isEmpty()) {
					System.out.println("No results found, returning default value");
				    return 0;  // No results found, returning default value
				}

				return results.get(0);
		} catch (DataAccessException e) {
			System.out.println(e);
			return -1;  // Return -1 in case of an exception
		}
	}

	public ResponseBean resetpwd(String userId, String defaultpassword, Resetpassword req) {
		ResponseBean response=new ResponseBean();

		if(userId==null || userId.isEmpty()) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Please insert username");
			return response;
		}
		
		String mobileByUsername = userLoginRepo.findMobileByUsername(userId);
		if(mobileByUsername.isEmpty() || mobileByUsername==null ) {
			System.out.println("mobile number empty");
			String mobileNumber = req.getMobileNumber();

			if(mobileNumber.isEmpty() || mobileNumber==null) {
				response.setErrorCode(errorcode.Misc);
				response.setMessage("Mobile Number is not present for this user");
				return response;
			}
				else {
				boolean validMobile = isValidMobile(mobileNumber);
				if(!validMobile) {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("Invalid mobile number");
					return response;
				}
				userLoginRepo.resetMobilepwd(userId,defaultpassword,mobileNumber);	
				response.setErrorCode(errorcode.SUCCESSCODE);
				response.setMessage("Password for user " + userId + " reset to " + defaultpassword);
				return response;
			}
		
		}
		
		
		
		userLoginRepo.resetpwd(userId,defaultpassword);	
		response.setErrorCode(errorcode.SUCCESSCODE);
		response.setMessage("Password for user " + userId + " reset to " + defaultpassword);
		return response;
	}




	public ResponseBean downloadlist(int start, int length) {
	    ResponseBean response = new ResponseBean();
	    int recordsTotal = 0;
	    int recordsFiltered = 0;
	    try {
	        List<Object[]> dataTableCustomers = userLoginRepo.downloadList();
	        recordsTotal = userLoginRepo.getAllUsersDownloadListCount();
	        recordsFiltered = recordsTotal;
	        List<Map<String, Object>> finalList = new ArrayList<>();
	        int index = start;  

	        for (Object[] row : dataTableCustomers) {
	            Map<String, Object> userMap = new HashMap<>();
	            userMap.put("id", String.valueOf(++index)); 
	            userMap.put("userId", row[1]); 
	            userMap.put("role", row[2]); 
	            userMap.put("branchCode", row[3] != null ? row[3].toString() : "N/A");
	            userMap.put("name", row[4] + " " + row[5]); 
	            userMap.put("status", "N".equals(row[6]) ? "Active" : "Inactive"); 

	            finalList.add(userMap);
	        }

	        response.setErrorCode(errorcode.SUCCESSCODE);
	        response.setMessage("Data fetched successfully.");
	        
	        UserManagementdownload download=new UserManagementdownload(recordsFiltered, finalList);
	        response.setResponse(download);
	    } catch (Exception e) {
	        response.setErrorCode(errorcode.ERRORCODE);
	        response.setMessage("Error fetching data: " + e.getMessage());
	    }

	    return response;
	}

	public ResponseBean getUSerList() {
		ResponseBean response=new ResponseBean();
		List<UserMaster> resetList = userLoginRepo.resetList();
		List<Map<String, String>> userList = new ArrayList<>();
		for (UserMaster list : resetList) {
			
			Map<String, String> Userlist = new HashMap<>();
			
			Userlist.put("userId", list.getUserName());
			Userlist.put("firstName", list.getFirstName());
			Userlist.put("lastName", list.getLastName());
			
			userList.add(Userlist);
		}
		response.setErrorCode(errorcode.SUCCESSCODE);
		response.setMessage("List of branch");
		response.setResponse(userList);
		return response;
		
	
	}

	public ResponseBean SearchbranchanduserId(String branch) {
		ResponseBean response=new ResponseBean();
		List<UserMaster> resetList = userLoginRepo.searchbranchuserid(branch);
		if(resetList==null || resetList.isEmpty()) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("UserId is not present");
			return response;	
		}
		
		
		
		List<Map<String, String>> userList = new ArrayList<>();
		for (UserMaster list : resetList) {
			Map<String, String> Userlist = new HashMap<>();	
			Userlist.put("userId", list.getUserName());
			Userlist.put("firstName", list.getFirstName());			
			userList.add(Userlist);
		}
		response.setErrorCode(errorcode.SUCCESSCODE);
		response.setMessage("UserId is present");
		response.setResponse(userList);
		return response;
	}

	public ResponseBean getbranchanduserId(String branch, String userId) {
		// TODO Auto-generated method stub
		return null;
	}

	public ResponseBean getUSerCount() {
		ResponseBean response=new ResponseBean();
		int allUsersDownloadListCount = userLoginRepo.getAllUsersDownloadListCount();
		response.setErrorCode(errorcode.SUCCESSCODE);
		response.setMessage("User Count");
		response.setResponse(allUsersDownloadListCount);
		return response;
	}

//	public List<Map<String, String>> uploadUsersFromCSV(MultipartFile file) throws IOException {
//        List<Map<String, String>> failedRows = new ArrayList<>();
//
//        try (Reader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
//            CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
//
//            for (CSVRecord record : parser) {
//                Map<String, String> rowMap = record.toMap();
//
//                String userName = rowMap.get("User_Master_User_Name");
//
//                if (hasEmptyField(rowMap) || userLoginRepo.userAlreadyExist(userName) > 0) {
//                    failedRows.add(rowMap);
//                    continue;
//                }
//
//                try {
//                	userLoginRepo.addUserToUserMaster1(
//                		    rowMap.get("User_Master_First_Name"),
//                		    rowMap.get("User_Master_Last_Name"),
//                		    rowMap.get("User_Master_User_Name"),
//                		    rowMap.get("User_Master_Password"),
//                		    rowMap.get("User_Master_Role"),
//                		    rowMap.get("User_Master_Branch"),
//                		    rowMap.get("User_Master_CKYC_ID"),
//                		    rowMap.get("User_Master_Email_id"),
//                		    rowMap.get("mobile_no")
//                		);
//
//                } catch (Exception e) {
//                    failedRows.add(rowMap); // if insert fails due to DB issues
//                }
//            }
//        }
//
//        return failedRows;
//    }

	
	
	public List<Map<String, String>> uploadUsersFromCSV(MultipartFile file) throws IOException {
	    List<Map<String, String>> failedRows = new ArrayList<>();

	    try (Reader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
	        CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);

	        for (CSVRecord record : parser) {
	            Map<String, String> rowMap = record.toMap();
	            String userName = rowMap.get("User_Master_User_Name");

	            // Check for empty fields 
	            if (hasEmptyField(rowMap)) {
	                rowMap.put("Error", "All required fields are mandatory please check anthing wont be empty.");
	                failedRows.add(rowMap);
	                continue;
	            }

	            // ✅ Check for existing user
	            if (userLoginRepo.userAlreadyExist(userName) > 0) {
	                rowMap.put("Error", "User already exists.");
	                failedRows.add(rowMap);
	                continue;
	            }
//	            if (hasEmptyField(rowMap) || userLoginRepo.userAlreadyExist(userName) > 0) {
//	                rowMap.put("Error", "Missing fields or user already exists");
//	                failedRows.add(rowMap);
//	                continue;
//	            }

	            // VALIDATIONS
	            String firstname= rowMap.get("User_Master_First_Name");
	            String lastname= rowMap.get("User_Master_Last_Name");
	            String username=rowMap.get("User_Master_User_Name");
	            String email = rowMap.get("User_Master_Email_id");
	            String mobile = rowMap.get("mobile_no");
	            String password = rowMap.get("User_Master_Password");
	            String role = rowMap.get("User_Master_Role");

	       //     StringBuilder errorMsg = new StringBuilder();
	          

	            StringBuilder errorMsg = new StringBuilder();

	            if (!isValidName(firstname) || !isValidName(lastname)) {
	                errorMsg.append("First or last name is invalid — only letters are allowed, ");
	            }

	            if (!isValidUsername(username)) {
	                errorMsg.append("Username must be alphanumeric, ");
	            }

	            if (!isValidEmail(email)) {
	                errorMsg.append("Invalid email format, ");
	            }

	            if (!isValidMobile(mobile)) {
	                errorMsg.append("Invalid mobile number, ");
	            }

	            if (!isValidPassword(password)) {
	                errorMsg.append("Weak password (min 8 chars, 1 special char, upper & lower case), ");
	            }

	            if (!isValidRole(role)) {
	                errorMsg.append("Invalid role (must be  40 or 50 or 2 or 3 or 4), ");
	            }

	            // Remove trailing comma if needed
	            if (errorMsg.length() > 0) {
	                String trimmedError = errorMsg.toString().replaceAll(",\\s*$", "");
	                rowMap.put("Error", trimmedError);
	                failedRows.add(rowMap);
	                continue;
	            }


	            try {
	                userLoginRepo.addUserToUserMaster1(
	                		firstname,
	                		lastname,
	                		username,
	                        password,
	                        role,
	                        rowMap.get("User_Master_Branch"),
	                        rowMap.get("User_Master_CKYC_ID"),
	                        email,
	                        mobile
	                );
	            } catch (Exception e) {
	                rowMap.put("Error", "Database error: " + e.getMessage());
	                failedRows.add(rowMap);
	            }
	        }
	    }

	    return failedRows;
	}

	
	private boolean isValidEmail(String email) {
	    return email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
	}

	private boolean isValidMobile(String mobile) {
	    return mobile != null && mobile.matches("^[6-9]\\d{9}$"); // Indian mobile format
	}

	private boolean isValidPassword(String password) {
	    if (password == null) return false;
	    return password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,}$");
	}

	private boolean isValidRole(String role) {
	    return role != null && (role.equals("2") || role.equals("40") || role.equals("50") || role.equals("3") || role.equals("4") );
	}
	
	
	  boolean isValidName(String name) {
          return name != null && name.matches("^[A-Za-z]+$");
      }

      boolean isValidUsername(String username) {
          return username != null && username.matches("^[A-Za-z0-9]+$");
      }

	
    private boolean hasEmptyField(Map<String, String> record) {
        for (String value : record.values()) {
            if (value == null || value.trim().isEmpty()) {
                return true;
            }
        }
        return false;
    }

     public int  AdminFunc(String username,int type)
     {
    	 int user=userLoginRepo.updatebyadminunlock(username, type);
    	
    	 return user;
    	 
     }

	}
