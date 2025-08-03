package com.kyc.serviceimpl;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.kyc.BankConfig.SchemaContextHolder;
import com.kyc.BankRepository.DashboardRepository;
import com.kyc.BankRepository.SideMenuRepo;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.BankRepository.BranchMasterRepository;
import com.kyc.BankRepository.CkycCityMasterRepository;
import com.kyc.BankRepository.getToken;
import com.kyc.Bankentity.Branch_Master;
import com.kyc.Bankentity.SideMenu;
import com.kyc.Bankentity.UserMaster;
import com.kyc.Bankentity.outh_master;
import com.kyc.Controller.ColorPlatterController;
import com.kyc.bankMasterRepository.SFTP_Manager;
import com.kyc.beans.ResponseBean;
import com.kyc.config.CustomLogger;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DashboardCountsDTO;
import com.kyc.model.DashboardCountsDTOLapsed;
import com.kyc.model.DashboardRequest;
import com.kyc.model.DashboardResponse;
import com.kyc.model.FlagLogin;
import com.kyc.model.IndiDashBoardModel;
import com.kyc.model.LegalDashboardCount;
import com.kyc.model.Login;
import com.kyc.model.LoginResponse;
import com.kyc.model.PasswordReset;
import com.kyc.model.StateDto;
import com.kyc.model.ThemeConfig;
import com.kyc.service.LoginService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class loginserviceimpl implements LoginService {

	@Autowired
	private jwtutil jwtUtil;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private passwordManagement passwordmanagement;
	@Autowired
	private getToken tokens;
	@Autowired
	private DashboardRepository dashboard;

	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private jwtutil jwt;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private BranchMasterRepository branchMasterRepository;
	@Autowired
	private SideMenuRepo sidemenu;
	// riya 07-02-2025
	@Autowired
	private SFTP_Manager sftp_Manager;

	// riya 12/12/2024
	@Autowired
	private CkycCityMasterRepository cityMasterRepository;

	public String passwordExpiryDate(Date passworddate) {
		String datecheck = "";

		Date currentDate = new Date(System.currentTimeMillis());

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(currentDate);

		calendar.add(Calendar.DAY_OF_YEAR, -45); // Change to subtract 45 days
		Date fortyFiveDaysEarlier = new Date(calendar.getTimeInMillis());
		System.out.println(fortyFiveDaysEarlier);
		if (passworddate.equals(fortyFiveDaysEarlier)) {
			System.out.println("The given date is exactly 45 days earlier than today.");
		} else if (passworddate.before(fortyFiveDaysEarlier)) {
			datecheck = "The given date is more than 45 days earlier than today.";
			System.out.println(datecheck);
		} else {
			System.out.println("The given date is less than 45 days earlier than today.");
		}
		return datecheck;

	}

	@SuppressWarnings("unused")
	public ResponseBean loginuser(Login login) {

		String branchByUsername = userRepo.findBranchByUsername(login.getLoginId());
		System.out.println(branchByUsername+"    branchByUsername");
		UserMaster user = userRepo.findbyUserName(login.getLoginId());
		System.out.println(user==null);
		CustomLogger.log("Checking login logs for user::" + user.getUserName() + "   isdeleted:: "+user.getIsDeleted(), "I");
		int signInAttempt = user.getSignInAttempt();

		String isDeleted = user.getIsDeleted();
		String passwordExpiryDate = "";
		ResponseBean responsebean = new ResponseBean();
		try {

			if (user == null || isDeleted.equals("Y")) {
				responsebean.setErrorCode(errodcode.ERRORCODE);
				responsebean.setMessage("User doesn't exists or entered wrong username");
				return responsebean;
			}

			System.out.println("Sign in attempt :: " + signInAttempt);

			if (signInAttempt == 3) {
				responsebean.setErrorCode(errodcode.ERRORCODE);
				responsebean.setMessage("You Have Exceed Your Limit Please Connect With Administrator");
				return responsebean;
			}
			if (!user.getPassword().equals(login.getPassword()) && user.getRole() == 1) {
				responsebean.setErrorCode(errodcode.ERRORCODE);
				responsebean.setMessage("Invalid Password! ");
				return responsebean;
			}
			if (!user.getPassword().equals(login.getPassword())) {
				int sum = signInAttempt + 1;
				int sub = 3 - sum;
				userRepo.updatefailedsignin(user.getIdUserMaster());
				responsebean.setErrorCode(errodcode.ERRORCODE);
				responsebean.setMessage(
						"Invalid Password! you have used " + sum + " attemp, so " + sub + " attempts remain");
				return responsebean;
			}

			if (user.getRecentPassword() == null) {
				responsebean.setErrorCode(errodcode.passwordExpired);
				responsebean.setMessage(" Kindly Reset Password");
				return responsebean;
			}
			if (user.getPasswordChangeDate() == null) {
				responsebean.setErrorCode(errodcode.passwordExpired);
				responsebean.setMessage("Password Expired, Kindly Reset");
				return responsebean;
			}
			if (user != null) {
				// LocalDateTime currentDateTime = LocalDateTime.now();
				userRepo.updateSuccessignin(user.getIdUserMaster());
				passwordExpiryDate = passwordExpiryDate(user.getPasswordChangeDate());

				if (user != null && user.getPassword().equals(login.getPassword()) && passwordExpiryDate == "") {
					// Generate JWT token
					String token = jwtUtil.generateToken(login, user.getRole());
					outh_master outh = tokens.findbyusername(login.getLoginId());
					// new outh_master(login.getLoginId(),token);

					Timestamp lastHit = Timestamp.from(Instant.now());

					if (outh == null) {
						System.out.println(login.getLoginId() + " " + token + " " + lastHit);
						outh_master ouths = new outh_master(login.getLoginId(), token, lastHit);
						tokens.save(ouths);
					} else {
						System.out.println(login.getLoginId() + " " + token + " " + lastHit);

						outh.setToken(token);
						outh.setLastHit(lastHit);
						tokens.save(outh);
					}
					// String dashboarddata ="";
					// if(user.getRole()==40||user.getRole()==50) {
					// dashboarddata=dashboard.callMyFunction(Integer.parseInt(user.getBranch()),
					// user.getRole(), user.getUserName());
					//
					// System.out.println(dashboarddata);
					// }
					// else{
					// dashboarddata = dashboard.callMyFunction(0, user.getRole(),
					// user.getUserName());
					// System.out.println(dashboarddata);
					//
					// }
					List<Branch_Master> branches_in_db = branchMasterRepository.findbranches();
					List<Map<String, String>> adminBranches = new ArrayList<>();
					for (Branch_Master branch : branches_in_db) {

						Map<String, String> branches = new HashMap<>();
						branches.put("code", branch.getBranch_id());
						branches.put("name", branch.getBranch_name());
						adminBranches.add(branches);
					}

					int role = user.getRole();

					LoginResponse loginresponse = new LoginResponse();

					loginresponse.setBranches(adminBranches);
					loginresponse.setToken(token);
//					String getbulklimit = sftp_Manager.getbulklimit(login.getBankCode());
//					loginresponse.setBulkDeleteLimit(getbulklimit);

					List<SideMenu> sidemenulist = sidemenu.findAll();
					System.out.println("SideMenu Data:: " + sidemenulist);
					Map<Integer, String> sidedata = new HashMap<>();
					for (SideMenu side : sidemenulist) {

						if (side != null && side.getRole() != null && side.getRole().contains(String.valueOf(role))) {

							if (side.getMenuName().startsWith("le") ||  side.getMenuName().startsWith("LE")) {
						
										
								if (sftp_Manager.isLegalModuleEnabled(user.getInstitutionId()).equals("N")) {
									System.out.println(" Legal module ===================================="
											+ sftp_Manager.isLegalModuleEnabled(user.getInstitutionId()));
//									sidedata.put(side.getId(), side.getMenuName());
									continue;
								}else {
									sidedata.put(side.getId(), side.getMenuName());
								}

							}else {
								sidedata.put(side.getId(), side.getMenuName());
							} 

						}

					}

					// riya
					String msg = "";
					String expiryDate = sftp_Manager.getExpiryDate(user.getInstitutionId());
					int checkExpiryDateIsGoingToExpired = sftp_Manager
							.checkExpiryDateIsGoingToExpired(user.getInstitutionId());
					System.out.println(
							user.getInstitutionId() + " " + login.getLoginId() + " " + checkExpiryDateIsGoingToExpired);
					if (checkExpiryDateIsGoingToExpired == 1) {
						msg = "Your SFTP Password is going to expire.Your expirydate is " + expiryDate
								+ ", Kindly update using SFTP Credentials tab under Adminstration menu.";
					} else {
						int checkExpiryAlreadyExpired = sftp_Manager.checkExpiryAlreadyExpired(user.getInstitutionId());
						System.out.println("iiiiiiiiiiiiiii" + checkExpiryAlreadyExpired);
						if (checkExpiryAlreadyExpired == 1) {
							msg = "Your password has Already expired as per " + expiryDate
									+ " submitted by you. Kindly update password for further application access.";

						}
					}

					// riya 5 days remaining
					Date passwordChangeDate = user.getPasswordChangeDate();
					SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
					String dateStr = simpleDateFormat.format(passwordChangeDate);
					DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
					LocalDate date = LocalDate.parse(dateStr, formatter);
					LocalDate resultDate = date.plusDays(45);
					LocalDate thresholdDate = resultDate.minusDays(5);
					LocalDate currentDate = LocalDate.now();
					String flag = currentDate.isAfter(thresholdDate) || currentDate.isEqual(thresholdDate) ? "Y" : "N";
					String legalModuleEnabled = sftp_Manager.isLegalModuleEnabled(user.getInstitutionId());
					System.out.println("Password change date: " + dateStr);
					System.out.println("45 days after password change: " + resultDate);
					System.out.println("5 days before 45 days: " + thresholdDate);
					System.out.println("Flag: " + flag);
					// now take from this 45 days sub 5,4,3,2,1 days before day from this date make
					// flag as 5,4.3,2,1 days as Y and if not make flag as N

					// swapnil
					String colorConfigJson = userRepo.getSetting(user.getUserName());
					ColorPlatterController controller = new ColorPlatterController();
					ThemeConfig existingConfig = controller.parseConfigOrDefault(colorConfigJson);

					loginresponse.setSideMenu(sidedata);
					loginresponse.setThemeSetting(existingConfig.toString());
					// loginresponse.setSideMenu("Customer Documents,Help Section");
					loginresponse.setBranch(user.getBranch());
					loginresponse.setRole(role);
					// loginresponse.setSftpExpiryDate(expiryDate);
					// loginresponse.setSftpExpiryMsg(msg);
					FlagLogin f = new FlagLogin(flag);
					f.setLegalModuleFlag(legalModuleEnabled);
					loginresponse.setFlag(f);
					loginresponse.setRowId(user.getIdUserMaster().toString());
					responsebean.setResponse(loginresponse);
					responsebean.setErrorCode(errodcode.SUCCESSCODE);
					responsebean.setMessage("Login successful");

				}

				// else if (!user.getPassword().equals(login.getPassword())) {
				// responsebean.setErrorCode(errodcode.ERRORCODE);
				// responsebean.setMessage("Invalid Password.");
				// }

				if (user != null && passwordExpiryDate != "") {
					if (!user.getPassword().equals(login.getPassword())) {
						responsebean.setErrorCode(errodcode.ERRORCODE);
						responsebean.setMessage("Invalid Password.");
					} else {
						responsebean.setErrorCode(errodcode.passwordExpired);
						responsebean.setMessage("Password Expired, Kindly Reset");
					}
				}

			}

		} catch (Exception ex) {
			ex.printStackTrace();
			responsebean.setErrorCode(errodcode.ERRORCODE);
			responsebean.setMessage("Error connecting api");
		}
		return responsebean;

	}

	public ResponseBean uservalidation(Login user) {
		ResponseBean response = new ResponseBean();

		if (user.getLoginId() == null || user.getLoginId() == ""
				|| user.getPassword() == null | user.getPassword() == "") {

			if (user.getLoginId() == null || user.getLoginId() == "") {
				response.setMessage("Username cant be null");
				response.setErrorCode(errodcode.ERRORCODE);
				return response;
			}

			if (user.getPassword() == null | user.getPassword() == "") {
				response.setMessage("Password cant be null");
				response.setErrorCode(errodcode.ERRORCODE);
				return response;
			}
			if ((user.getLoginId() == null || user.getLoginId() == "")
					&& (user.getPassword() == null | user.getPassword() == "")) {
				response.setMessage("Username and Password cant be null");
				response.setErrorCode(errodcode.ERRORCODE);
				return response;
			}

		} else {
			response = loginuser(user);
		}

		return response;

	}

	@Override
	public ResponseBean resetpassword(PasswordReset login) {
		ResponseBean response = new ResponseBean();
		// outh_master outh = tokens.findbyusername(login.getUserId());
		// String token =outh.getToken();

		// if(token.equals(login.getToken())) {

		String passwordMessage = passwordmanagement.validatePassword(login.getPassword());
		if (passwordMessage != "Password is valid.") {

			response.setMessage(passwordMessage);
			response.setErrorCode(errodcode.ERRORCODE);
			return response;
		}

		UserMaster user = userRepo.findbyUserName(login.getUserId());
		if (user.getPassword().equals(login.getPassword())) {
			response.setMessage("The new password cannot be the same as the current password.");
			response.setErrorCode(errodcode.ERRORCODE);
			return response;
		} else {
			int update = userRepo.updatePassword(login.getUserId(), login.getPassword());
			System.out.println(update);
			response.setMessage("Your password has been successfully reset.");
			response.setErrorCode(errodcode.SUCCESSCODE);
			return response;
		}

	}

	@Override
	public DashboardResponse getDashboard(DashboardRequest request) {
		DashboardResponse response = new DashboardResponse();
		// ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String bankcode = jwt.extractBankCode(request.getToken());

			SchemaContextHolder.setSchemaType(bankcode);

			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			LocalDateTime lastLogin = user.getLastLogin();
			System.out.println(lastLogin);

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
			String formattedLastLogin = "";
			if (lastLogin != null) {
				formattedLastLogin = lastLogin.format(formatter); // Format LocalDateTime to String
			}
			String dashboarddata = "";
			if (user.getRole() == 40 || user.getRole() == 50) {
				dashboarddata = dashboard.callMyFunction(Integer.parseInt(user.getBranch()), user.getRole(),
						user.getUserName());

				System.out.println("dashboarddata ==> " + dashboarddata);

				List<Object[]> result = dashboard.getDashboardCounts(Integer.parseInt(user.getBranch()), user.getRole(),
						user.getUserName());

				List<Object[]> result2 = dashboard.getDashboardCountsLegal(Integer.parseInt(user.getBranch()),
						user.getRole(), user.getUserName());

				Object[] row = result.get(0);
				Object[] row2 = result2.get(0);

				DashboardCountsDTO dto = new DashboardCountsDTO(((Number) row[0]).longValue(),
						((Number) row[1]).longValue(), ((Number) row[2]).longValue(), ((Number) row[3]).longValue(),
						((Number) row[4]).longValue());
//
//				DashboardCountsDTOLapsed dto2 = new DashboardCountsDTOLapsed(((Number) row2[0]).longValue(),
//						((Number) row2[1]).longValue(), ((Number) row2[2]).longValue(), ((Number) row2[2]).longValue());

				IndiDashBoardModel m = new IndiDashBoardModel();

				Long batches = dto.getBatches();
				if (batches == 0) {
					m.setBatches(null);
				} else {
					m.setBatches(batches);
				}
				Long deletedRecord = dto.getDeletedRecord();
				if (deletedRecord == 0) {
					m.setDeletedRecord(null);
				} else {
					m.setDeletedRecord(deletedRecord);
				}
				Long failedRecord = dto.getFailedRecord();
				if (failedRecord == 0) {
					m.setFailedRecord(null);
				} else {
					m.setFailedRecord(failedRecord);
				}
				Long lapsedRecord = dto.getLapsedRecord();
				if (lapsedRecord == 0) {
					m.setLapsedRecord(null);
				} else {
					m.setLapsedRecord(lapsedRecord);
				}
				Long probableMatch = dto.getProbableMatch();
				if (probableMatch == 0) {
					m.setProbableMatch(null);
				} else {
					m.setProbableMatch(probableMatch);
				}

				DashboardCountsDTOLapsed dto2 = new DashboardCountsDTOLapsed(((Number) row2[0]).longValue(),
						((Number) row2[1]).longValue(), ((Number) row2[2]).longValue(), ((Number) row2[3]).longValue());

				LegalDashboardCount l = new LegalDashboardCount();

				Long legaldeletedRecord = dto2.getLegaldeletedRecord();
				if (legaldeletedRecord == 0) {
					l.setLegaldeletedRecord(null);
				} else {
					l.setLegaldeletedRecord(legaldeletedRecord);
				}
				Long legalfailedRecord = dto2.getLegalfailedRecord();
				if (legalfailedRecord == 0) {
					l.setLegalfailedRecord(null);
				} else {
					l.setLegalfailedRecord(legalfailedRecord);
				}
				Long legallapsedRecord = dto2.getLegallapsedRecord();
				if (legallapsedRecord == 0) {
					l.setLegallapsedRecord(null);
				} else {
					l.setLegallapsedRecord(legallapsedRecord);
				}
				Long legalprobableMatch = dto2.getLegalprobableMatch();
				if (legalprobableMatch == 0) {
					l.setLegalprobableMatch(null);
				} else {
					l.setLegalprobableMatch(legalprobableMatch);
				}

				response.setIndiCount(m);
				response.setLegalCount(l);
				response.setData(dashboarddata);
				response.setLastLogin(formattedLastLogin);
				response.setErrorCode(errodcode.SUCCESSCODE);

				System.out.println(dashboarddata + lastLogin);
			} else {
				dashboarddata = dashboard.callMyFunction(0, user.getRole(), user.getUserName());
				System.out.println("dashboarddata ==> " + dashboarddata);

				List<Object[]> result = null;
				List<Object[]> result2 = null;
				if (user.getBranch().equals("HO") || user.getBranch().equals("RO")) {
					result = dashboard.getDashboardCountsWinthoutBranch();
					result2 = dashboard.getDashboardCountsWinthoutBranchLegal();

				}

				else {

					result = dashboard.getDashboardCountsWinthoutBranch();
					result2 = dashboard.getDashboardCountsWinthoutBranchLegal();
				}

				Object[] row = result.get(0);
				Object[] row2 = result2.get(0);

				DashboardCountsDTO dto = new DashboardCountsDTO(((Number) row[0]).longValue(), // lapsedRecord
						((Number) row[1]).longValue(), // probableMatch
						((Number) row[2]).longValue(), // failedRecord
						((Number) row[3]).longValue(), // batches
						((Number) row[4]).longValue());

				IndiDashBoardModel m = new IndiDashBoardModel();

				Long batches = dto.getBatches();
				if (batches == 0) {
					m.setBatches(null);
				} else {
					m.setBatches(batches);
				}
				Long deletedRecord = dto.getDeletedRecord();
				if (deletedRecord == 0) {
					m.setDeletedRecord(null);
				} else {
					m.setDeletedRecord(deletedRecord);
				}
				Long failedRecord = dto.getFailedRecord();
				if (failedRecord == 0) {
					m.setFailedRecord(null);
				} else {
					m.setFailedRecord(failedRecord);
				}
				Long lapsedRecord = dto.getLapsedRecord();
				if (lapsedRecord == 0) {
					m.setLapsedRecord(null);
				} else {
					m.setLapsedRecord(lapsedRecord);
				}
				Long probableMatch = dto.getProbableMatch();
				if (probableMatch == 0) {
					m.setProbableMatch(null);
				} else {
					m.setProbableMatch(probableMatch);
				}

				DashboardCountsDTOLapsed dto2 = new DashboardCountsDTOLapsed(((Number) row2[0]).longValue(),
						((Number) row2[1]).longValue(), ((Number) row2[2]).longValue(), ((Number) row2[3]).longValue());

				LegalDashboardCount l = new LegalDashboardCount();

				Long legaldeletedRecord = dto2.getLegaldeletedRecord();
				if (legaldeletedRecord == 0) {
					l.setLegaldeletedRecord(null);
				} else {
					l.setLegaldeletedRecord(legaldeletedRecord);
				}
				Long legalfailedRecord = dto2.getLegalfailedRecord();
				if (legalfailedRecord == 0) {
					l.setLegalfailedRecord(null);
				} else {
					l.setLegalfailedRecord(legalfailedRecord);
				}
				Long legallapsedRecord = dto2.getLegallapsedRecord();
				if (legallapsedRecord == 0) {
					l.setLegallapsedRecord(null);
				} else {
					l.setLegallapsedRecord(legallapsedRecord);
				}
				Long legalprobableMatch = dto2.getLegalprobableMatch();
				if (legalprobableMatch == 0) {
					l.setLegalprobableMatch(null);
				} else {
					l.setLegalprobableMatch(legalprobableMatch);
				}

				response.setIndiCount(m);
				response.setLegalCount(l);
				response.setData(dashboarddata);
				response.setLastLogin(formattedLastLogin);
				response.setErrorCode(errodcode.SUCCESSCODE);
				System.out.println(dashboarddata + lastLogin);

			}
		} else {
			response.setMessage("Kindly re-login");
			response.setErrorCode(errodcode.unAuthenticated);
		}
		return response;
	}
}
