package com.kyc.serviceimpl;

import org.json.JSONObject;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellReference;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.kyc.BankRepository.Batch_Details_Repo;
import com.kyc.BankRepository.CkycDataRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.BankRepository.UserLoginRepo;

import com.kyc.Bankentity.AttachmentDetails;
import com.kyc.Bankentity.BatchDetails;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.CkycDataDTO;
import com.kyc.model.CustomerInfo;
import com.kyc.model.LapsedRecordRequest;
import com.kyc.model.LapsedRecordResponse;
import com.kyc.model.LapsedReportRequest;
import com.kyc.model.LapsedReportResponse;
import com.kyc.model.LapsesdRecordCount;
import com.kyc.model.PendingCkycAssignedRecordsCount;
import com.kyc.model.PendingCkycAssignedRequest;
import com.kyc.model.PendingCkycAssignedResponse;
import com.kyc.model.ReprocessLapsedRecordRequest;
import com.kyc.service.LapsedRecordService;
import com.kyc.utility.ExcelUtility;

import org.apache.poi.ss.usermodel.Sheet;

@Service
public class LapsedRecordServiceImpl implements LapsedRecordService {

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
	private Batch_Details_Repo batch_Details_Repo;
	@Autowired
	private MappingService MappingService;
	@Autowired
	private CkycDataRepository ckycDataRepository;
	@Autowired
	private ExcelUtility excelUtility;
	@Autowired
	private Ckyc_customer_legal_Repository lerepo;

	@Override
	public ResponseBean getLapsedRecords(LapsedRecordRequest request) {
		System.out.println(request.toString());

		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			System.out.println("userid : " + userid);
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CKYC_Customer ckyc1 = new CKYC_Customer();
			ckyc1.setRecordType(recordType);
			ckyc1.setBranchId(user.getBranch());
			// ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			if (request.getSearchId().equals("") && request.getType().equals("1")) {
				System.out.println("if block");
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if (request.getSearchId() != null && !request.getSearchId().equals("")
					&& request.getType().equals("2")) {
				System.out.println("else if block");
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if (request.getType().equals("") || request.getType() == null) {
				System.out.println("2nd else if block");
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else {
				System.out.println("else block");
				LapsesdRecordCount ckycResponce = getCustomers(user, request, ckyc1);
				if (ckycResponce.getData() == null && ckycResponce.getError() == null
				/* && ckycResponce.getTotalCount() == 0 */) {
					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					if (ckycResponce.getData().size() == 0) {
						response.setMessage("No Data Found");
						response.setErrorCode(errorcode.ERRORCODE);
					} else {
						response.setResponse(ckycResponce);
					}
				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	private LapsesdRecordCount getCustomers(UserMaster user, LapsedRecordRequest request, CKYC_Customer ckyc1) {
		Pageable pageable = null;
		if ((request.getType() != null && request.getType().equals("3"))) {
			pageable = PageRequest.of(request.getStart(), request.getLength());
			int start = request.getStart();
			int length = request.getLength();
		}
		LapsesdRecordCount totalRecords = new LapsesdRecordCount();
		if (request.getSearchId() != null && !request.getSearchId().isEmpty() && "1".equals(request.getType())) {
			String customerId = request.getSearchId();
			boolean checkCustomer = repo.checkCustormExistIndbOrnot(customerId);
			if (checkCustomer) {
				List<Object[]> results = ckycDataRepository.fetchCkycDataByCustomerId(customerId);
				List<LapsedRecordResponse> ckycResponse = null; // Default to null
				if (results != null && !results.isEmpty()) {
					ckycResponse = new ArrayList<>();
					for (Object[] result : results) {
						LapsedRecordResponse response = new LapsedRecordResponse();
						Integer rowId = (Integer) result[0];
						Integer branchId = (Integer) result[1];
						String customer_Id = result[2] != null ? result[2].toString() : null;
						String prefix = (String) result[3];
						String firstName = (String) result[4];
						String middleName = (String) result[5];
						String lastName = (String) result[6];
						String batchNo = (String) result[7];
						String errorDetails = (String) result[8];
						String batchProcessingDate = null;
						if (batchNo != null && !batchNo.isEmpty()) {
							BatchDetails batchDetails = batch_Details_Repo.getBatchProcessingDate(batchNo);
							if (batchDetails != null) {
								batchProcessingDate = batchDetails.getCreatedAt();
							}
						}
						response.setRowId(rowId);
						response.setBranchId(branchId);
						response.setCustomerID(customer_Id);
						response.setName(prefix + " " + firstName + " " + middleName + " " + lastName);
						response.setBatchNo(batchNo);
						response.setErrorMessage(errorDetails);
						response.setBatchProcessingDate(batchProcessingDate);
						ckycResponse.add(response);
					}

					totalRecords.setTotalCount(1);
					totalRecords.setData(ckycResponse);
				}

			} else {

				totalRecords.setData(null);
			}

		} else if (request.getSearchId().equals("") && request.getType().equals("3")) {

			pageable = PageRequest.of(request.getStart(), request.getLength());
			int start = request.getStart();
			int length = request.getLength();
			List<CkycDataDTO> ckycDataList = new ArrayList<>();
			List<Object[]> results = ckycDataRepository.fetchCkycData(start, length);
			List<LapsedRecordResponse> ckycResponse = new ArrayList<>();
			Map<String, String> batch_details = MappingService.getBatchDetails();
			if (results != null && !results.isEmpty()) {
				for (Object[] result : results) {
					LapsedRecordResponse response = new LapsedRecordResponse();
					Integer rowId = (Integer) result[0];
					Integer branchId = (Integer) result[1];
					String customerId = result[2] != null ? result[2].toString() : null;
					String prefix = (String) result[3];
					String firstName = (String) result[4];
					String middleName = (String) result[5];
					String lastName = (String) result[6];
					String batchNo = (String) result[7];
					String errorDetails = (String) result[8];
					String batchProcessingDate = batch_details.get(batchNo);
					response.setRowId(rowId);
					response.setBranchId(branchId);
					response.setCustomerID(customerId);
					response.setName(prefix + " " + firstName + " " + middleName + " " + lastName);
					response.setBatchNo(batchNo);
					response.setErrorMessage(errorDetails);
					response.setBatchProcessingDate(batchProcessingDate);
					ckycResponse.add(response);
				}
			}

			totalRecords.setTotalCount(ckycDataRepository.fetchLapsedCount());
			totalRecords.setData(ckycResponse);
		}
		return totalRecords;

	}

	@Override
	public ResponseBean getleLapsedRecords(LapsedRecordRequest request) {
		System.out.println(request.toString());

		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			System.out.println("userid : " + userid);
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CKYC_Customer_legal ckyc1 = new CKYC_Customer_legal();
			ckyc1.setRecordType(recordType);
			ckyc1.setBranchId(user.getBranch());
			// ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			if (request.getType() == null || request.getType().equals("")) {
				System.out.println("2nd else if block");
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if (!request.getType().equals("1") && !request.getType().equals("3")) {
				System.out.println("else if block");
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if (request.getType().equals("1")
					&& (request.getSearchId() == null || request.getSearchId().equals(""))) {
				System.out.println("if block");
				response.setMessage("Please enter the Customer ID");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else {
				System.out.println("else block");
				LapsesdRecordCount ckycResponce = getleCustomers(user, request);
				if (ckycResponce.getData() == null && ckycResponce.getError() == null
				/* && ckycResponce.getTotalCount() == 0 */) {
					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					if (ckycResponce.getData().size() == 0) {
						response.setMessage("No Data Found");
						response.setErrorCode(errorcode.ERRORCODE);
					} else {
						response.setResponse(ckycResponce);
					}
				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	private LapsesdRecordCount getleCustomers(UserMaster user, LapsedRecordRequest request) {
		LapsesdRecordCount totalRecords = new LapsesdRecordCount();
		if ("1".equals(request.getType())) {
			String customerId = request.getSearchId();
			boolean checkCustomer = lerepo.checkCustormExistIndbOrnot(customerId);
			if (checkCustomer) {
				List<CKYC_Customer_legal> results = lerepo.findByCustomerId(Long.parseLong(customerId));
				List<LapsedRecordResponse> ckycResponse = null; // Default to null
				if (results != null && !results.isEmpty()) {
					ckycResponse = new ArrayList<>();
					for (CKYC_Customer_legal result : results) {
						LapsedRecordResponse response = new LapsedRecordResponse();
						Integer rowId = result.getId();
						Integer branchId = result.getBranchId();
						String customer_Id = result.getCustomerId() != null ? result.getCustomerId().toString() : null;
						String fulnm = result.getFullName();
						JSONObject fullname = new JSONObject(fulnm);
						if (fulnm.contains("legalentitytype") || fulnm.contains("legalentityname")) {
							String legalentitytype = fullname.getString("legalentitytype");
							String legalentityname = fullname.getString("legalentityname");
							response.setName(legalentityname + " " + legalentitytype);
						} else {
							String prefix = fullname.getString("prefix");
							String firstName = fullname.getString("firstName");
							String middleName = fullname.getString("middleName");
							String lastName = fullname.getString("lastName");
							response.setName(prefix + " " + firstName + " " + middleName + " " + lastName);
						}
						String batchNo = result.getCkycDataCol1();
						String errorDetails = result.getErrorDetails();
						String batchProcessingDate = null;
						if (batchNo != null && !batchNo.isEmpty()) {
							BatchDetails batchDetails = batch_Details_Repo.getBatchProcessingDate(batchNo);
							if (batchDetails != null) {
								batchProcessingDate = batchDetails.getCreatedAt();
							}
						}
						response.setRowId(rowId);
						response.setBranchId(branchId);
						response.setCustomerID(customer_Id);
						response.setBatchNo(batchNo);
						response.setErrorMessage(errorDetails);
						response.setBatchProcessingDate(batchProcessingDate);
						ckycResponse.add(response);
					}

					totalRecords.setTotalCount(1);
					totalRecords.setData(ckycResponse);
				}

			} else {

				totalRecords.setData(null);
			}

		} else if (request.getType().equals("3")) {

			int start = request.getStart();
			int length = request.getLength();
			Pageable pageable1 = PageRequest.of(start, length);
			List<CKYC_Customer_legal> results = lerepo.findallList(pageable1);
			List<LapsedRecordResponse> ckycResponse = new ArrayList<>();
			Map<String, String> batch_details = MappingService.getBatchDetails();
			if (results != null && !results.isEmpty()) {
				for (CKYC_Customer_legal result : results) {
					LapsedRecordResponse response = new LapsedRecordResponse();
					Integer rowId = result.getId();
					Integer branchId = result.getBranchId();
					String customerId = result.getCustomerId() != null ? result.getCustomerId().toString() : null;
					String fulnm = result.getFullName();
					JSONObject fullname = new JSONObject(fulnm);
					if (fulnm.contains("legalentitytype") || fulnm.contains("legalentityname")) {
						String legalentitytype = fullname.getString("legalentitytype");
						String legalentityname = fullname.getString("legalentityname");
						response.setName(legalentityname + " " + legalentitytype);
					} else {
						String prefix = fullname.getString("prefix");
						String firstName = fullname.getString("firstName");
						String middleName = fullname.getString("middleName");
						String lastName = fullname.getString("lastName");
						response.setName(prefix + " " + firstName + " " + middleName + " " + lastName);
					}
					String batchNo = result.getCkycDataCol1();
					String errorDetails = result.getErrorDetails();
					String batchProcessingDate = batch_details.get(batchNo);
					response.setRowId(rowId);
					response.setBranchId(branchId);
					response.setCustomerID(customerId);
					response.setBatchNo(batchNo);
					response.setErrorMessage(errorDetails);
					response.setBatchProcessingDate(batchProcessingDate);
					ckycResponse.add(response);
				}
			}

			totalRecords.setTotalCount(lerepo.getcount());
			totalRecords.setData(ckycResponse);
		}
		return totalRecords;

	}

	@Override
	public ResponseBean reprocessLapsedRecord(ReprocessLapsedRecordRequest request) {

		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			try {
				String userid = jwt.extractuserId(request.getToken());
				System.out.println("userid : " + userid);
				UserMaster user = userRepo.findbyUserName(userid);
				String lastupdateby = user.getUserName();
				System.out.println("lastupdateby ==> " + lastupdateby);

				LocalDateTime currentTime = LocalDateTime.now();
				System.out.println("Original LocalDateTime: " + currentTime);

				// Convert LocalDateTime to Timestamp
				Timestamp timestamp = Timestamp.valueOf(currentTime);
				System.out.println("Timestamp for DB storage: " + timestamp);

				int recordType = 1;
				CKYC_Customer ckyc1 = new CKYC_Customer();
				ckyc1.setRecordType(recordType);
				ckyc1.setBranchId(user.getBranch());
				// ckyc1.setBranchId(Integer.parseInt(user.getBranch()));

				// update the status of lapsed customer 4
				List<CustomerInfo> customerIds = request.getListOfCustomerId();
				List<Map<String, String>> processedCustomers = new ArrayList<>();
				List<Map<String, String>> notProcessedCustomers = new ArrayList<>();

				for (CustomerInfo customerInfo : customerIds) {
					String customerId = customerInfo.getCustomerID();
					String rowId = customerInfo.getRowId();

					boolean exists = ckycDataRepository.existsByCustomerIdAndRecordTypeAndStatusIn(customerId, rowId);
					System.out.println("Checking for CustomerId: " + customerId + " and RowId: " + rowId);

					Map<String, String> customerDetails = new HashMap<>();
					customerDetails.put("customerId", customerId);
					customerDetails.put("rowId", rowId);

					if (exists) {
						processedCustomers.add(customerDetails);
					} else {
						notProcessedCustomers.add(customerDetails);
					}
				}

				if (!processedCustomers.isEmpty()) {

					List<String> customerIds1 = new ArrayList<>();
					List<String> rowIds = new ArrayList<>();

					for (Map<String, String> customer : processedCustomers) {
						customerIds1.add(customer.get("customerId"));
						rowIds.add(customer.get("rowId"));
					}

					int updatedCount = repo.updateStatusForCustomers(customerIds1, rowIds, timestamp, lastupdateby);

					System.out.println("updatedCount ==> " + updatedCount);

					response.setMessage("Status updated successfully");
					response.setErrorCode(0);
				} else {
					response.setMessage("No valid records found to process.");
					response.setErrorCode(1);
				}

				Map<String, Object> details = new HashMap<>();
				details.put("processedCustomers", processedCustomers);
				details.put("notProcessedCustomers", notProcessedCustomers);
				response.setResponse(details);

			} catch (Exception ex) {
				ex.printStackTrace();
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	public ResponseEntity<byte[]> exportToExcel(LapsedReportRequest request) {

		if (tokenvalidation.validateToken(request.getToken())) {
			List<Object[]> results = ckycDataRepository.fetchReportData();
			// NAMING THE FILE WITH CURRENT DATE
			Date date = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yy");
			String currentDate = formatter.format(date);
			String fileName = "Lapsed_" + currentDate + ".xls";
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			String[] columns = { "Branch Code", "Customer ID", "Name", "Batch No.", "Batch processing date", "Error" };

			Workbook workbook = excelUtility.createWorkbookWithHeader("LapsedReport", columns);
			Sheet sheet = workbook.getSheet("LapsedReport");

			Map<String, String> batch_details = MappingService.getBatchDetails();
			final int[] rowIndex = { 1 };
			results.stream().forEach(result -> {
				Row row = sheet.createRow(rowIndex[0]++);
				Integer branchId = (Integer) result[1];
				String customerId = result[2] != null ? result[2].toString() : null;
				String name = (String) result[3] + (String) result[4] + (String) result[5] + (String) result[6];

				String batchNo = (String) result[7];
				String errorDetails = (String) result[8];

				String batchProcessingDate = batch_details.get(batchNo);

				row.createCell(0).setCellValue(branchId);
				row.createCell(1).setCellValue(customerId);
				row.createCell(2).setCellValue(name);
				row.createCell(3).setCellValue(batchNo);

				row.createCell(4).setCellValue(batchProcessingDate);
				row.createCell(5).setCellValue(errorDetails);

			});

			IntStream.range(0, columns.length).forEach(sheet::autoSizeColumn);
			try {
				workbook.write(baos);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			byte[] byteArray = baos.toByteArray();

			HttpHeaders headers = new HttpHeaders();
			headers.add("Content-Disposition", "attachment; filename=" + fileName);

			headers.add("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

			headers.add("Content-Length", String.valueOf(byteArray.length));

			return ResponseEntity.ok().headers(headers).body(byteArray);

		} else {
			HttpHeaders headers = new HttpHeaders();

			headers.add("Content-Type", "application/json");

			JSONObject jsonObject = new JSONObject();
			jsonObject.put("message", "Kindly Re-login");
			jsonObject.put("errorCode", errorcode.unAuthenticated);

			String errorMessage = jsonObject.toString();

			return ResponseEntity.status(500).headers(headers).body(errorMessage.getBytes());

		}

	}

}
