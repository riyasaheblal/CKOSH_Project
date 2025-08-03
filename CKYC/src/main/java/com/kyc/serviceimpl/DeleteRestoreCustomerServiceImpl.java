package com.kyc.serviceimpl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.stream.Stream;

import com.kyc.BankRepository.CkycDataRelatedCustomerRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CkycDataProjectionClass;
import com.kyc.Bankentity.CkycDataRelatedCustomer;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DeleteRestoreRecordsBulkRequest;
import com.kyc.model.DeleteRestoreRecordsRequest;
import com.kyc.model.DeleteRestoreRecordsResponse;
import com.kyc.model.customerStatusLegal;
import com.kyc.service.DeleteRestoreRecords;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author shubham.k
 */
@Service
public class DeleteRestoreCustomerServiceImpl implements DeleteRestoreRecords {
	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private Ckyc_customerRepository individualRepo;
	@Autowired
	private CkycDataRelatedCustomerRepository legalRepo;

	@Override
	public ResponseBean getRecords(DeleteRestoreRecordsRequest request, DeleteRestoreRecordsBulkRequest bulkRequest) {
		
		ResponseBean response = new ResponseBean();
		
		if (request.getToken() == null) {
			request.setToken(bulkRequest.getToken());
		}
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);

			if (request.getType() == null) {
				request.setType(bulkRequest.getType());
			}
			if ((request.getType().equals("1") || request.getType().equals("2"))
					&& (request.getCustomerId() == null || request.getCustomerId().equals(""))) {

				// type 1 and 2 file is present or not
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if ((request.getType().equals("3") || request.getType().equals("4"))
					&& (bulkRequest.getFile() == null)) {

				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else {

				DeleteRestoreRecordsResponse DeleteRestoreCustomerResponse = new DeleteRestoreRecordsResponse();

				if (request.getType().equals("1") || request.getType().equals("2")) {

					DeleteRestoreCustomerResponse = getRecords(user, request);

				} else {

					DeleteRestoreCustomerResponse = getBulkRecords(user, bulkRequest);
				}
				if(DeleteRestoreCustomerResponse == null) {
					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
					return response;
				}
				if (DeleteRestoreCustomerResponse.getMessage() == null) {
					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
					return response;
				} else if (!DeleteRestoreCustomerResponse.getMessage().equals(null)) {

					response.setErrorCode(errorcode.SUCCESSCODE);
					if (DeleteRestoreCustomerResponse.getMessage().contains("Failed")
							|| DeleteRestoreCustomerResponse.getMessage().contains("invalid") || DeleteRestoreCustomerResponse.getMessage().contains("Empty")) {
						response.setErrorCode(errorcode.ERRORCODE);
					}
					response.setMessage(DeleteRestoreCustomerResponse.getMessage());
					response.setResponse(DeleteRestoreCustomerResponse);

				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	private DeleteRestoreRecordsResponse getRecords(UserMaster user, DeleteRestoreRecordsRequest request) {
		
		DeleteRestoreRecordsResponse response = new DeleteRestoreRecordsResponse();
		if (user.getRole() == 1 || user.getRole() == 3 || user.getRole() == 4) {

			if (request.getType().equals("1") || request.getType().equals("2")) {
				System.out.println("========================    SINGLE DELETE / RESTORE ==================");
				System.out.println();
				String customerId = request.getCustomerId();
				String value = request.getValue();

				if (value.equals("Individual")) {
					DeleteRestoreRecordsResponse res = new DeleteRestoreRecordsResponse();

					// delete request
					if (request.getType().equals("1")) {
						int i = individualRepo.deleteIndividualRecord(customerId);
						System.out.println("                  DELETED  SINGLE INDIVIDUAL RECORD :: "+customerId);
						System.out.println();
						if (i == 1) {
							res.setMessage("Individual Customer Deleted Succesfully");
						} else if (i == 0) {
							res.setMessage("Failed To Delete Individual Customer");
						}
						return res;
					}
					// restoring request
					else if (request.getType().equals("2")) {
						int i = individualRepo.restoreIndividualRecord(customerId);
						System.out.println("                    RESTORED SINGLE INDIVIDUAL RECORD ::" + customerId);
						System.out.println();
						if (i == 1) {
							res.setMessage("Individual Customer Restored  Succesfully");
						} else if (i == 0) {
							res.setMessage("Failed To Restored Individual  Customer");
						}
						return res;
					}

				} else if (request.getValue().equals("Legal")) {
					DeleteRestoreRecordsResponse res = new DeleteRestoreRecordsResponse();

					// delete legal request
					if (request.getType().equals("1")) {
						int i = legalRepo.deleteLegalRecord_type_Main(customerId);
						System.out.println("                     DELETED SINGLE LEGAL RECORD ::" + customerId);
						System.out.println();
						if (i == 1) {
							res.setMessage("Legal Customer Deleted Succesfully");
						} else if (i == 0) {
							res.setMessage("Failed To Delete Legal Customer");
						}
						return res;
					}
					// restoring legal request
					else if (request.getType().equals("2")) {
						int i = legalRepo.restoreLegalRecord_type_Main(customerId);
						System.out.println("                    RESTORED SINGLE LEGAL RECORD ::" + customerId);
						System.out.println();
						if (i == 1) {
							res.setMessage("Legal customer Restored  succesfully");
						} else if (i == 0) {
							res.setMessage("Failed to Restored Legal customer");
						}
						return res;
					}

				}
			}

		}

		return null;
	}

	private DeleteRestoreRecordsResponse getBulkRecords(UserMaster user, DeleteRestoreRecordsBulkRequest request) {
		DeleteRestoreRecordsResponse response = new DeleteRestoreRecordsResponse();
		if (user.getRole() == 1 || user.getRole() == 3 || user.getRole() == 4) {
			if (request.getType().equals("3") || request.getType().equals("4")) {
				System.out.println(
						" ==============================  BULK DELETE / RESTORE  ============================");

				// for bulk delete and bulk restore

				if (request.getValue().equals("Individual")) {

					if (request.getType().equals("3")) {
						System.out.println("                       INDIVIDUAL BULK DELETE RECORD ");
						System.out.println();

						DeleteRestoreRecordsResponse res = new DeleteRestoreRecordsResponse();

						// for bulk delete
						List<String> failedtoDelete = new ArrayList<>();
						List<String> succesfullyDelete = new ArrayList<>();
						// checking that file contains data or not
						List<String> customers = new ArrayList<>();
						MultipartFile filePart = request.getFile();
						try {
							customers = readLinesFromMultipartFile(filePart);
							if (customers == null) {
								res.setMessage("File contains invalid data");
								return res;
							}
						} catch (IOException e) {
							e.printStackTrace();
						}
						System.out.println(" COUNT OF CUSTOMERS IN FILE :::::::::::::::: " + customers.size());
						System.out.println();
						System.out.println(" CUSTOMERS > "+ customers.toString());
						System.out.println();

						if (customers.size() <= 0) {
							System.out.println("  FILE IS EMPTY ");
							System.out.println();
							res.setMessage("You Can Not Process Empty File");
							return res;
						}

						for (String c : customers) {
							int i = individualRepo.deleteIndividualRecord(c);
							if (i == 1) {
								succesfullyDelete.add(c);
							} else if (i == 0) {
								
								failedtoDelete.add(c);
							}
						}

						if (failedtoDelete.size() == customers.size()) {
							res.setMessage("All Customers Failed to Delete ");
							res.setFailedCustomers(failedtoDelete);
						} else if (failedtoDelete.size() > 0) {
							String s = " Customers Deleted Succesfullly , some customers are failed";
							System.out.println("                            " + s);
							res.setMessage(s);
							res.setFailedCustomers(failedtoDelete);
						} else {
							res.setMessage("All Customers Deleted Succesfullly");
						}

						return res;

					} else if (request.getType().equals("4")) {

						System.out.println("                 INDIVIDUAL BULK RESTORED RECORD ");

						DeleteRestoreRecordsResponse res = new DeleteRestoreRecordsResponse();
						// for bulk delete
						List<String> failedtoDelete = new ArrayList<>();
						List<String> succesfullyDelete = new ArrayList<>();
						// checking that file contains data or not
						List<String> customers = new ArrayList<>();
						MultipartFile filePart = request.getFile();
						System.out.println("=======================================> FILE NAME :: "
								+ filePart.getOriginalFilename());
						try {
							customers = readLinesFromMultipartFile(filePart);
							if (customers == null) {
								res.setMessage("File contains invalid data");
								return res;
							}
						} catch (IOException e) {
							e.printStackTrace();
						}
						System.out.println(" COUNT OF CUSTOMERS IN FILE :::::::::::::::: " + customers.size());
						System.out.println();
						System.out.println(" CUSTOMERS > "+ customers.toString());
						System.out.println();
						if (customers.size() <= 0) {
							res.setMessage("You Can Not Process Empty File");
							return res;
						}
						for (String c : customers) {
							int i = individualRepo.restoreIndividualRecord(c);
							if (i == 1) {
								succesfullyDelete.add(c);
							} else if (i == 0) {
								failedtoDelete.add(c);
							}
						}
						if (failedtoDelete.size() == customers.size()) {
							res.setMessage("All Customers Failed to Restored ");
							res.setFailedCustomers(failedtoDelete);
						} else if (failedtoDelete.size() > 0) {
							String s = " Customers Restored Succesfullly , some customers are failed";
							System.out.println("                            " + s);
							res.setMessage(s);
							res.setFailedCustomers(failedtoDelete);
						} else {
							res.setMessage("All Customers Restored Succesfullly");
						}
						return res;

					}

				} else if (request.getValue().equals("Legal")) {

					DeleteRestoreRecordsResponse res = new DeleteRestoreRecordsResponse();

					// for bulk restored

					if (request.getType().equals("3")) {
						System.out.println("                 LEGAL BULK DELETE RECORD ");
						// for bulk delete
						List<String> failedtoDelete = new ArrayList<>();
						List<String> succesfullyDelete = new ArrayList<>();
						// checking that file contains data or not
						List<String> customers = new ArrayList<>();
						MultipartFile filePart = request.getFile();
						try {
							customers = readLinesFromMultipartFile(filePart);
							if (customers == null) {
								res.setMessage("File contains invalid data");
								return res;
							}
						} catch (IOException e) {
							e.printStackTrace();
						}
						System.out.println(" COUNT OF CUSTOMERS IN FILE :::::::::::::::: " + customers.size());
						System.out.println();
						System.out.println(" CUSTOMERS > "+ customers.toString());
						System.out.println();

						if (customers.size() <= 0) {
							res.setMessage("You Can Not Process Empty File");
							return res;
						}
						for (String c : customers) {
							int i = legalRepo.deleteLegalRecord_type_Main(c);
							if (i == 1) {
								succesfullyDelete.add(c);
							} else if (i == 0) {
								failedtoDelete.add(c);
							}
						}

						if (failedtoDelete.size() == customers.size()) {
							res.setMessage("All Customers Failed to Delete ");
							res.setFailedCustomers(failedtoDelete);
						} else if (failedtoDelete.size() > 0) {
							String s = " Customers Deleted Succesfullly , some customers are failed";
							System.out.println("                            " + s);
							res.setMessage(s);
							res.setFailedCustomers(failedtoDelete);
						} else {
							res.setMessage("All Customers Deleted Succesfullly");
						}

						return res;

					} else if (request.getType().equals("4")) {

						System.out.println("                 LEGAL BULK RESTORE RECORD ");
						// for bulk delete
						List<String> failedtoDelete = new ArrayList<>();
						List<String> succesfullyDelete = new ArrayList<>();
						// checking that file contains data or not
						List<String> customers = new ArrayList<>();
						MultipartFile filePart = request.getFile();
						try {
							customers = readLinesFromMultipartFile(filePart);
							if (customers == null) {
								res.setMessage("File contains invalid data");
								return res;
							}
						} catch (IOException e) {
							e.printStackTrace();
						}
						if (customers.size() <= 0) {
							res.setMessage("You Can Not Process Empty File");
							return res;
						}
						System.out.println(" COUNT OF CUSTOMERS IN FILE :::::::::::::::: " + customers.size());
						System.out.println();
						System.out.println(" CUSTOMERS > "+ customers.toString());
						System.out.println();
						for (String c : customers) {
							int i = legalRepo.restoreLegalRecord_type_Main(c);
							if (i == 1) {
								succesfullyDelete.add(c);
							} else if (i == 0) {
								failedtoDelete.add(c);
							}
						}
						if (failedtoDelete.size() == customers.size()) {
							res.setMessage("All Customers Failed to Restored ");
							res.setFailedCustomers(failedtoDelete);
						} else if (failedtoDelete.size() > 0) {
							String s = " Customers Restored Succesfullly , some customers are failed";
							System.out.println("                            " + s);
							res.setMessage(s);
							res.setFailedCustomers(failedtoDelete);
						} else {
							res.setMessage("All Customers Restored Succesfullly");
						}

						return res;

					}

				}
			}
		}
		return null;

	}

	public List<String> readLinesFromMultipartFile(MultipartFile filePart) throws IOException {
	    try (BufferedReader reader = new BufferedReader(new InputStreamReader(filePart.getInputStream()))) {
	        List<String> lines = reader.lines().collect(Collectors.toList());

	        // Check for invalid lines: Lines should not exceed 11 characters and should contain only numbers
	        List<String> invalidLines = lines.stream()
	            .filter(line -> line.length() > 11 || !line.matches("[0-9]+")) // Check for more than 11 chars or non-numeric characters
	            .collect(Collectors.toList());

	        // If there are any invalid lines, return null (or handle it as per your requirement)
	        if (!invalidLines.isEmpty()) {
	            return null;
	        }

	        // Return valid lines
	        return lines;
	    }
	}


}
