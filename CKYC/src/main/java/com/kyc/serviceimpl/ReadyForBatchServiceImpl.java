package com.kyc.serviceimpl;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
//For working with RestTemplate and HTTP entities
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

//For converting objects to JSON (Gson)
import com.google.gson.Gson;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.bankMasterRepository.SFTP_Manager;
import com.kyc.beans.ResponseBean;
import com.kyc.config.APICONSUME;
import com.kyc.constant.AESUtils;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.ReadyForBatchRequest;
import com.kyc.model.ReadyForBatchResponse;
import com.kyc.model.ReadyForBtachCount;
import com.kyc.model.SFTPBean;

@Service
public class ReadyForBatchServiceImpl {
	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private Ckyc_customerRepository repo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private SFTP_Manager sftp;
	@Autowired
	private AESUtils AES;
	@Value("${expiry.days.limit}")
	private int expiryDaysLimit;
	@Value("${storage.path1}")
	private String storagePath;
	@Value("${sftp.ip}")
	private String sftpIp;
	@Autowired
	private Ckyc_customerRepository ckyc_customerRepository;
	@Autowired
	private APICONSUME apiconsume;

	// @Autowired
	// private RestTemplate restTemplate;
	public ResponseBean getRecords(ReadyForBatchRequest request) {
		ResponseBean response = new ResponseBean();
		Gson toJSON = new Gson();
		String token = request.getToken();
		String bankCode = jwt.extractBankCode(token);
		String extractuserId = jwt.extractuserId(token);
		String extractpwd = jwt.extractpwd(token);

		if (tokenvalidation.validateToken(request.getToken())) {
			if (request.getType() != null) {
				if (request.getType().equals("1")) {
					if (request.getSearchId().isEmpty() || request.getSearchId() == null) {
						response.setErrorCode(errorcode.ERRORCODE);
						response.setMessage("Please check customerId cannot be blank");
						return response;
					}
					List<ReadyForBatchResponse> res = singlecust(request.getSearchId());
					if (res == null) {
						response.setErrorCode(errorcode.ERRORCODE);
						response.setMessage("No Data");
						return response;
					}
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Single Customer Data");
					response.setResponse(res);

					return response;
				}
			}
			int Total = 0;
			try {
				List<CKYC_Customer> customerData = null;
				Pageable pageable = PageRequest.of(request.getStart(), request.getLength());
				if (request.getRole() == 40) {
					customerData = repo.getReadyForBatchBranch(4, Integer.parseInt(request.getBranchCode()), pageable);
					Total = repo.ReadyForBatchCountBranch(4, Integer.parseInt(request.getBranchCode()));
				} else {

					customerData = repo.getReadyForBatch(4, pageable);
					Total = repo.getReadyForBatchCount(4);
				}

				ReadyForBtachCount TotalRecords = new ReadyForBtachCount();
				TotalRecords.setIndBatchCreationFlag(sftp.invidualbatchquery(bankCode));
				TotalRecords.setLeBatchCreationFlag(sftp.legalbatchquery(bankCode));
				// sftp part
				String user = userRepo.checkinstitution(extractuserId, extractpwd);

				String msg = "";
				String expiryDate = sftp.getExpiryDate(user);
				int checkExpiryDateIsGoingToExpired = sftp.checkExpiryDateIsGoingToExpired(user);
				// System.out.println(user.getInstitutionId()+" "+login.getLoginId()+"
				// "+checkExpiryDateIsGoingToExpired);
				if (checkExpiryDateIsGoingToExpired == 1) {
					msg = "Your SFTP Password is going to expire.Your expirydate is " + expiryDate
							+ ", Kindly update using SFTP Credentials tab under Adminstration menu.";
				} else {
					int checkExpiryAlreadyExpired = sftp.checkExpiryAlreadyExpired(user);
					System.out.println("iiiiiiiiiiiiiii" + checkExpiryAlreadyExpired);
					if (checkExpiryAlreadyExpired == 1) {
						msg = "Your password has Already expired as per " + expiryDate
								+ " submitted by you. Kindly update password for further application access.";

					}
				}

				TotalRecords.setSftpExpiryMsg(msg);
				TotalRecords.setSftpExpiryDate(expiryDate);

				TotalRecords.setTotalCount(Total);
				if (customerData.isEmpty() || customerData == null) {
					response.setMessage("According to branchcode no data available");
					response.setErrorCode(errorcode.ERRORCODE);
					return response;
				}
				List<ReadyForBatchResponse> ReadyResponse = customerData.stream().map(customer -> {
					ReadyForBatchResponse batch = new ReadyForBatchResponse();
					batch.setId(customer.getId().toString());
					if (customer.getBranchId() != null) {
						batch.setBranch(customer.getBranchId().toString());
					} else {
						batch.setBranch("0");
					}

					batch.setCustomerId(customer.getCustomerId().toString());

					CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
							CKYC_CustomerFullName.class);
					batch.setName(name.getPrefix() + " " + name.getFirstName() + " " + name.getMiddleName() + " "
							+ name.getLastName());
					batch.setUpdateOn(customer.getLastUpdateTime());
					batch.setUpdatedBy(customer.getLastUpdateBy());

					return batch;
				}).collect(Collectors.toList());

				if (ReadyResponse == null || ReadyResponse.size() == 0) {

					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
					return response;
				} else {

					TotalRecords.setData(ReadyResponse);
					response.setErrorCode(errorcode.SUCCESSCODE);

				}

				response.setResponse(TotalRecords);
			} catch (Exception ex) {
				ex.printStackTrace();
				response.setMessage("Internal Server Error");
				response.setErrorCode(errorcode.ERRORCODE);
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}

		return response;
	}

	public ResponseBean batchbutton(String institution_id, String type, String bankCode, ReadyForBatchRequest request,
			String batchType) {
		String flag = "";
		ResponseBean response = new ResponseBean();
		System.out.println(" Batch Button API=============================================================");
		// String Batch_Type = request.getBatchType();
		String msg = "";
		String Batch_Type = batchType;
		String limit1 = sftp.getrecordinbatches(bankCode);
		Integer limit = Integer.parseInt(limit1);// 100 / 1000
		// Integer limit = request.getRecordInBatches();
		System.out.println(" Record In Batches ==========================> for "+bankCode+" is "+limit);
		// batchId is institution_id
		if (type.equalsIgnoreCase("ind")) {
			//fetching batch creation flag
			flag = sftp.invidualquery(institution_id);
			System.out.println("Batch Creation flag for the "+bankCode+" Is "+flag);
		} else if (type.equalsIgnoreCase("legal")) {
			flag = sftp.legalquery(institution_id);
		}

		System.out.println("Batch Creation flag for the "+bankCode+" Is "+flag);
		if (flag != null && flag.equalsIgnoreCase("N")) {
			try {
				//checking entry in SFTP details table for institution id 
				
//				int count_SFTP = 0;
//				if(limit >= 1000) {
					int count_SFTP = sftp.checkSFTPEntry(institution_id);
//				} // 1
				if (ckyc_customerRepository.getAllCustomerForReadyBatch(bankCode) <= 1) // customer count of status 4
				{
					msg = "Insufficient customers count for batch creation (minimum 2 required)";
					response.setErrorCode(errorcode.ERRORCODE );
					response.setMessage(msg);
					System.out.println();
					System.out.println("=========================================================================");
					System.out.println("                        "+msg);
					System.out.println("=========================================================================");
					System.out.println();
					return response;
				} else if (count_SFTP == 0) {
					// inserting entry in batch creation log
					// why we  are passing success or failed you should know
					sftp.batchCreationLog(institution_id, bankCode, new Timestamp((new Date()).getTime()), "success",
							Batch_Type);
					int value = 25;
					int size = 100;
					String data = "";
					if (request.getButton().equals("1")) {
						// bankCode,int value,String flag ,int batchSize
						sftp.updaterecordinbatchesInd(bankCode, value, "Y", size);
						data = "Individual";
					}
					if (request.getButton().equals("2")) {
						sftp.updaterecordinbatchesLegal(bankCode, value, "Y", size);
						data = "Legal";
					}
					msg = "Flag has been set for " + data + " batch creation";
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage(msg);
					System.out.println("=========================================================================");
					System.out.println("                        "+msg);
					System.out.println("=========================================================================");
					System.out.println();
					return response;
				} else {
					
					System.out.println("bank has entry in SFTP Details ====================================> count sftp    ::for instituon id >>> " +institution_id+" ------"+ count_SFTP);
					int withinexpiry = sftp.withinExpiry(institution_id);
					if (withinexpiry == 1) {
						msg = apiconsume.apiconsume(sftp, AES, sftpIp, institution_id, bankCode, limit, msg, batchType,
								request);
						if(msg.contains("success") || msg.contains("Success")) {
							response.setErrorCode(errorcode.SUCCESSCODE);
						}else {
							response.setErrorCode(errorcode.Misc);
						}
						
						response.setMessage(msg);
						System.out.println("=========================================================================");
						System.out.println("                        "+msg);
						System.out.println("=========================================================================");
						System.out.println();
						return response;
					}
					if (withinexpiry == 0) {
						msg = "Your Sftp Password has been expired please update it or do you want to upload batch manually";
						response.setErrorCode(errorcode.Misc);
						response.setMessage(msg);
						System.out.println("=========================================================================");
						System.out.println("                        "+msg);
						System.out.println("=========================================================================");
						System.out.println();
						return response;
					}

				}

			

			} catch (Exception e) {
				System.out.println(e);
				boolean batchCreationLog = sftp.batchCreationLog(institution_id, bankCode,
						new Timestamp((new Date()).getTime()), "failure", Batch_Type);
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("message is failed");
				response.setResponse(batchCreationLog);
			}
		} else {

			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Flag is null or else Y");
		}
		return response;
	}

	private void Skip(SFTP_Manager sftp2, AESUtils aES2, String sftpIp2, String institution_id, String bankCode,
			Integer limit, String msg, String batchType) {

		try {

		} catch (NullPointerException e) {
			// TODO: handle exception
		}

	}

	public ResponseBean batchbutton1(String institution_id, String type, String bankCode, ReadyForBatchRequest request,
			String batchType) {
		String flag = "";
		ResponseBean response = new ResponseBean();
		// String Batch_Type = request.getBatchType();
		String button01 = "1"; // individual
		String button02 = "2"; // legal
		String msg = "";
		String Batch_Type = batchType;
		String limit1 = sftp.getrecordinbatches(bankCode);
		Integer limit = Integer.parseInt(limit1);
		// Integer limit = request.getRecordInBatches();
		System.out.println(limit);
		// batchId is institution_id
		if (type.equalsIgnoreCase("ind")) {
			flag = sftp.invidualquery(institution_id);
			System.out.println(flag);
		} else if (type.equalsIgnoreCase("legal")) {
			flag = sftp.legalquery(institution_id);
		}
		if (flag != null && flag.equalsIgnoreCase("N")) {
			try {
				int count_SFTP = sftp.checkSFTPEntry(institution_id); // 1
				Gson json = new Gson();
				Map<String, String> ajaxRes = new HashMap<>();
				// PrintWriter printWriter = response.getWriter();
				if (ckyc_customerRepository.getAllCustomerForReadyBatch(bankCode) <= 1) // 7
				{
					msg = "insufficient";
				} else if (count_SFTP == 0) {
					msg = "Please fill up SFTP credentails before scheduling batch creation!";
				} else {
					System.out.println("count sftp" + count_SFTP);

					Map<String, String> ipUserPwdMap = sftp.ipUserPwd("IN4672");
					String username = ipUserPwdMap.get("username");
					String physicalWebIP = ipUserPwdMap.get("PhysicalWebIP");
					String pwd = ipUserPwdMap.get("password");
					String decrypt = sftp.decrypt(pwd);
					if (decrypt == null || decrypt.isEmpty()) {
						decrypt = AES.decrypt(pwd);
					}
					System.out.println("checking pwd and decrypt pwd::::    " + pwd + "   " + decrypt + " "
							+ ipUserPwdMap.get("username") + " " + ipUserPwdMap.get("PhysicalWebIP"));
					Map<String, String> sftpCredentialMap = new HashMap<>();
					sftpCredentialMap.put("username", username);
					sftpCredentialMap.put("password", decrypt); // Using decrypted password
					sftpCredentialMap.put("sourceIp", physicalWebIP);
					String jsonBody = new Gson().toJson(sftpCredentialMap);
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					HttpEntity<String> entity = new HttpEntity<>(jsonBody, headers);
					RestTemplate restTemplate = new RestTemplate();
					String url = "http://" + sftpIp + ":8090/External/ckycIndiaSftpConnecting";
					System.out.println("Sending request to URL: " + url);

					try {
						ResponseEntity<String> response1 = restTemplate.exchange(url, HttpMethod.POST, entity,
								String.class);
						System.out.println("Request Payload: " + jsonBody);
						System.out.println("HTTP Status Code: " + response1.getStatusCode());
						System.out.println("Response from API: " + response1.getBody());
						System.out.println("Response Headers: " + response1.getHeaders());
						if (response1.getStatusCode() == HttpStatus.OK) {
							if ("true".equals(response1.getBody())) {
								System.out.println("Request was successful.");
								msg = "success";
								sftp.batchCreationLog(institution_id, bankCode, new Timestamp((new Date()).getTime()),
										"success", Batch_Type);
							} else {
								System.out.println("Request failed with response: " + response1.getBody());
								if (limit <= 100 || limit == null) {
									msg = "success";
									sftp.batchCreationLog(institution_id, bankCode,
											new Timestamp((new Date()).getTime()), "success", Batch_Type);
								} else {
									msg = "Unable to connect SFTP using Username:" + institution_id
											+ " with CKYC India. Click 'OK' to go to update SFTP details.";
									// ajaxRes.put("msg", "Unable to connect SFTP using Username:" +
									// (String)sftpCredentialMap.get("username") + " with CKYC India. Click 'OK' to
									// go to update SFTP details.");
								}

							}
						} else {
							System.out.println("API call failed with status: " + response1.getStatusCode());
						}
					} catch (Exception e) {
						// Handle exceptions
						System.out.println("Error during API call: " + e.getMessage());
						e.printStackTrace();
					}

					// if ("true".equals(response1.getBody()))
					// {
					// msg="success";
					// sftp.batchCreationLog(institution_id, bankCode, new Timestamp((new
					// Date()).getTime()), "success", Batch_Type);
					// }
					// else
					// {
					// if (limit <= 100 || limit == null)
					// {
					// msg="success";
					// sftp.batchCreationLog(institution_id, bankCode, new Timestamp((new
					// Date()).getTime()), "success", Batch_Type);
					// }
					// else
					// {
					// msg="Unable to connect SFTP using Username:" + institution_id+" with CKYC
					// India. Click 'OK' to go to update SFTP details.";
					// // ajaxRes.put("msg", "Unable to connect SFTP using Username:" +
					// (String)sftpCredentialMap.get("username") + " with CKYC India. Click 'OK' to
					// go to update SFTP details.");
					// }
					// }
				}

				String batch01 = "";
				if (msg == "success") {
					String button = request.button;
					if (button01.equals(button)) {
						batch01 = createBatch01(institution_id, button);
						System.out.println(batch01);
						response.setErrorCode(errorcode.SUCCESSCODE);
						response.setMessage(batch01);

					} else {
						batch01 = createBatch01(institution_id, button);
						System.out.println(batch01);
						response.setErrorCode(errorcode.SUCCESSCODE);
						response.setMessage(batch01);

					}
				} else if (msg == "insufficient") {

					System.out.println("Atleast 2 customers required for batch to be created");
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Atleast 2 customers required for batch to be created");
				} else {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage(msg);
				}

			} catch (Exception e) {
				boolean batchCreationLog = sftp.batchCreationLog(institution_id, bankCode,
						new Timestamp((new Date()).getTime()), "failure", Batch_Type);
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("message is failed");
				response.setResponse(batchCreationLog);
			}
		} else {

			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Flag is null or else Y");
		}
		return response;
	}

	private String createBatch01(String institution_id, String button) {
		Gson json = new Gson();
		Map<String, String> ajaxRes = new HashMap<>();
		int i = sftp.updateBatchCreationFlag(institution_id, button); // 1
		String msg = "";
		System.out.println(button + "   button");
		System.out.println(i + "count for how many data is updated");
		if (i > 0 && "1".equals(button)) {
			msg = "Flag Set For Individual Batch creation.";
		} else if (i > 0 && "2".equals(button)) {
			msg = "Flag Set For Leagl Entity Batch Creation.";
		} else {
			msg = "Something Went Wrong.";
		}
		return msg;

	}

	public ResponseBean SFTPcred(String batchId, String bankCode, ReadyForBatchRequest request) throws IOException {

		ResponseBean response = new ResponseBean();

		// Check SFTP entry
		int count_SFTP = sftp.checkSFTPEntry(batchId);
		int date_compare = sftp.checkExpiryDate(batchId, 0);
		// if (count_SFTP == 1 && date_compare == 0) {
		// System.out.println("This id is present");
		// response.setErrorCode(errorcode.SUCCESSCODE);
		// response.setMessage("");
		// return response;
		// } else if (date_compare == 1) {
		// System.out.println("Your password has expired as per 'Password Expiry Date'
		// submitted by you. Kindly update password for further application access.");
		// }

		// Fetch data from the request
		String institution_id = batchId;
		System.out.println(institution_id);
		String username = sftp.getUsername(batchId);
		System.out.println(username);
		if (username.equals("N")) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("This user is not present in SFTPdetails table :: " + batchId);
			return response;
		}
		String confirmPwd = request.confirmPwd;
		String password = request.getPassword();
		LocalDate currentDate = LocalDate.now();

		String exp_date = request.getPwdExpiryDate();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate expiryDate = LocalDate.parse(exp_date, formatter);
		if (expiryDate.isBefore(currentDate)) {

			System.out.println("Sorry, your expiry date is in the past.");
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Sorry, your expiry date is in the past.");
			return response;
		} else {
			// Calculate the difference in days
			long daysBetween = ChronoUnit.DAYS.between(currentDate, expiryDate);

			// Check if the difference is more than 15 days
			if (daysBetween >= expiryDaysLimit) {
				System.out.println("Sorry, your date cannot be more than " + expiryDaysLimit + " days.");
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Sorry, your date cannot be more than " + expiryDaysLimit + " days.");
				return response;
			} else {
				System.out.println("OK, go on.");
			}
		}
		String email_id = request.getEmailId();
		int counter = count_SFTP;
		String myPassword = "René Über";

		// PROCESS
		try {

			String encryptedold = AESUtils.encrypt(password);
			// String encryptedString = encryptedold.toString();

			int count = 0;
			if (username.isEmpty() || username == null) {
				username = request.getUserName();
				if (username == null || username.isEmpty()) {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("Username cannot be empty");
					return response;
				}
			}

			else if (confirmPwd.isEmpty() || password.isEmpty()) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Password cannot be empty");
				return response;

			} else if (email_id.isEmpty()) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Email Id cannot be empty");
				return response;

			} else if (exp_date.isEmpty()) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Password Expiry Date cannot be empty");
				return response;
			}

			else if (!confirmPwd.equals(password)) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Confirm password must be same as password");
				return response;
			}

			else {
				// If the entry exists and password expiry check passes, proceed

				System.out.println(counter);
				// Insert/Update SFTP Details
				count = sftp.insertupdateSFTPDetails(institution_id, username, encryptedold, counter, email_id,
						exp_date);

				// Fetch all SFTP credentials
				List<SFTPBean> list = sftp.getAllSFTPCredentials();

				// Set the storage path (ensure it's properly configured)
				File directoryPath = new File(storagePath + "/SFTP_Credentials");

				// String path = this.applicationProperties.getProperty("storage-path"); // Make
				// sure this is set correctly
				// File directoryPath = new File(path + "/SFTP_Credentials");

				// Create directory if not exists
				if (!directoryPath.exists()) {
					if (directoryPath.mkdirs()) {
						System.out.println("Directory is created!");
					} else {
						System.out.println("Failed to create directory!");
					}
				}

				// File path for storing credentials
				String filePathText = directoryPath + "/SFTP_Credentials.txt";
				File file1 = new File(filePathText);

				// Use try-with-resources to handle file writing
				try (BufferedWriter buffer = new BufferedWriter(new FileWriter(file1, false))) {
					for (SFTPBean bean : list) {
						buffer.write(bean.getConsole_data());
						buffer.newLine();
					}
				} catch (IOException e) {
					e.printStackTrace();
					response.setErrorCode(errorcode.ERRORCODE); // Error code indicating failure
					response.setMessage("Failed to write file: " + e.getMessage());
					return response;
				}

				// Prepare response data
				Map<String, Object> data = new HashMap<>();
				data.put("count", count);

				if (count > 0) {
					response.setErrorCode(errorcode.SUCCESSCODE); // Success code
					response.setMessage("SFTP Details updated successfully");
					// response.setResponse(data);

				} else {
					response.setErrorCode(errorcode.ERRORCODE); // Success code
					response.setMessage("Error while updating SFTP Details");
					response.setResponse(data);
				}
				// Set the response attributes

				return response;
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Error during encryption: " + e.getMessage());
			return response;
		}
		return response;
	}

	// public List<ReadyForBatchResponse> singlecust(String cutomerId) {
	// List<Integer> statusList = Collections.singletonList(4); // Convert single
	// value to a List if(type.equals("01"))
	// Gson toJSON = new Gson(); // {
	// CKYC_Customer getsinglecust = repo.getsinglecust(cutomerId, statusList);
	// CKYC_CustomerFullName name = (CKYC_CustomerFullName)
	// toJSON.fromJson(getsinglecust.getFullName(),
	// CKYC_CustomerFullName.class);
	// ReadyForBatchResponse r=new ReadyForBatchResponse();
	// r.setBranch(String.valueOf(getsinglecust.getBranchId()));
	// r.setCustomerId(String.valueOf(getsinglecust.getCustomerId()));
	// r.setName(name.getPrefix()+" "+name.getFirstName()+" "+name.getMiddleName()+"
	// "+name.getLastName()+" ");
	// r.setUpdatedBy(getsinglecust.getLastUpdateBy());
	// r.setId(String.valueOf(getsinglecust.getId()));
	// r.setUpdateOn(getsinglecust.getLastUpdateTime());
	// System.out.println(getsinglecust);
	// return r;
	// }

	public List<ReadyForBatchResponse> singlecust(String customerId) {
		List<Integer> statusList = Collections.singletonList(4);
		Gson gson = new Gson();
		CKYC_Customer getSingleCust = repo.getsinglecust(customerId, statusList);
		if (getSingleCust == null) {
			System.out.println("Customer not found for ID: " + customerId);
			return Collections.emptyList();
		}

		CKYC_CustomerFullName name = gson.fromJson(getSingleCust.getFullName(), CKYC_CustomerFullName.class);

		ReadyForBatchResponse response = new ReadyForBatchResponse();
		response.setBranch(String.valueOf(getSingleCust.getBranchId()));
		response.setCustomerId(String.valueOf(getSingleCust.getCustomerId()));

		response.setName(String
				.format("%s %s %s %s", name.getPrefix(), name.getFirstName(), name.getMiddleName(), name.getLastName())
				.trim());
		response.setUpdatedBy(getSingleCust.getLastUpdateBy());
		response.setId(String.valueOf(getSingleCust.getId()));
		response.setUpdateOn(getSingleCust.getLastUpdateTime());
		System.out.println("Customer Data: " + getSingleCust);
		return Collections.singletonList(response);
	}

	public ResponseBean uploadbatchMnaulally(String ins, ReadyForBatchRequest request, String bankCode) {
		ResponseBean response = new ResponseBean();

		int value = 25;
		int size = 100;
		String batch = "";

		if (request.getButton().equals("1")) {
			// bankCode,int value,String flag ,int batchSize
			int updaterecordinbatchesInd = sftp.updaterecordinbatchesInd(bankCode, value, "Y", size);
			if (updaterecordinbatchesInd == 1) {
				batch = "Manually batch creation flag set for individual batch creation";
			} else {
				batch = "null";
			}
		}
		if (request.getButton().equals("2")) {
			sftp.updaterecordinbatchesLegal(bankCode, value, "Y", size);
			batch = "Manually batch creation flag set for legal batch creation";
		}
		response.setErrorCode(errorcode.SUCCESSCODE); // Success code
		response.setMessage(batch);
//		int updateBankMaster = sftp.updateBankMaster(bankCode);
//		if(updateBankMaster!=0) {
//			response.setErrorCode(errorcode.SUCCESSCODE); // Success code
//			response.setMessage("Manually Update Process Start");
//			// response.setResponse(data);		
//			}else {
//				response.setErrorCode(errorcode.ERRORCODE); // Success code
//				response.setMessage("Failed to Manually Update");
//			}
		return response;
	}

	// public static String encrypt(String password, String myPassword) throws
	// Exception {
	// // Convert the password to a byte array
	// SecretKeySpec secretKey = new SecretKeySpec(myPassword.getBytes(), "AES");
	//
	// // Create a cipher instance for AES
	// Cipher cipher = Cipher.getInstance("AES");
	//
	// // Initialize the cipher with the key and encrypt the data
	// cipher.init(Cipher.ENCRYPT_MODE, secretKey);
	// byte[] encryptedBytes = cipher.doFinal(password.getBytes());
	//
	// // Return the encrypted data as a Base64 encoded string
	// return Base64.getEncoder().encodeToString(encryptedBytes);
	// }

}
