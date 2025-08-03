package com.kyc.serviceimpl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.kyc.BankRepository.AttachmentDetailRepository;
import com.kyc.BankRepository.AttachmentMinorCustRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.AttachmentDetails;
import com.kyc.Bankentity.AttachmentMinorCust;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerContactInfo;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.CkycAssignedRecordsCount;
import com.kyc.model.CkycAssignedRequest;
import com.kyc.model.CkycAssignedResponse;
import com.kyc.model.PendingCkycAssignedRecordsCount;
import com.kyc.model.PendingCkycAssignedRequest;
import com.kyc.model.PendingCkycAssignedResponse;
import com.kyc.service.PendingCkycService;
import com.kyc.utility.ExcelUtility;
import com.kyc.utility.ageCalculator;

@Service
public class PendingCkycServiceImpl implements PendingCkycService {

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
	private AttachmentMinorCustRepository attachmentMinorCustRepository;
	@Autowired
	private ExcelUtility excelUtility;
	@Autowired
	private ageCalculator agecal;

	@Autowired
	private AttachmentDetailRepository attachmentDetailRepo;

	@Override
	public ResponseBean getPendingCkycAssignedRecords(PendingCkycAssignedRequest request) {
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
		//	ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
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
				PendingCkycAssignedRecordsCount ckycResponce = getCustomers(user, request, ckyc1);
				if (ckycResponce == null) {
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

	private PendingCkycAssignedRecordsCount getCustomers(UserMaster user, PendingCkycAssignedRequest request,
			CKYC_Customer ckyc1) {
		List<CKYC_Customer> ckyc = null;
		int[] statusArray = { 10 };
		Gson toJSON = new Gson();
		LocalDate date = null;
		LocalDateTime startDate = null;
		LocalDate end = null;
		LocalDateTime endDate = null;
		Pageable pageable = null;
		if ((request.getStartDate() != null && !request.getStartDate().equals(""))
				&& (request.getEndDate() != null && !request.getEndDate().equals(""))) {
			date = LocalDate.parse(request.getStartDate());
			startDate = date.atStartOfDay();
			end = LocalDate.parse(request.getEndDate());
			endDate = end.atTime(23, 59, 59);
			pageable = PageRequest.of(request.getStart(), request.getLength());
		} else if (request.getBranchId() != null && !request.getBranchId().equals("")) {
			pageable = PageRequest.of(request.getStart(), request.getLength());

		}
		PendingCkycAssignedRecordsCount totalRecords = new PendingCkycAssignedRecordsCount();
		if (user.getRole() == 40 || user.getRole() == 50) {

			if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
				ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
				ckyc = repo.findbycif(ckyc1, statusArray);

				totalRecords.setTotalCount(1);

			} else if (request.getSearchId().equals("") && request.getType().equals("2")) {

				Page<CKYC_Customer> pageResult = repo.findPendingCkycDateWise(ckyc1, statusArray, startDate, endDate,
						pageable);
				ckyc = pageResult.getContent();
				totalRecords.setTotalCount(repo.findCountOfPendingCkycAssigned(ckyc1, statusArray, startDate, endDate));

			} else if (request.getBranchId() != null && !request.getBranchId().equals("")
					&& request.getType().equals("3")) {
				ckyc1.setBranchId(user.getBranch());
			//	ckyc1.setBranchId(Integer.parseInt(request.getBranchId()));
				Page<CKYC_Customer> pageResult = repo.getDetailsByBranchId(ckyc1,request.getBranchId(), statusArray, pageable);

			//	Page<CKYC_Customer> pageResult = repo.getDetailsByBranchId(ckyc1, statusArray, pageable);
				ckyc = pageResult.getContent();
				totalRecords.setTotalCount(repo.findCountOfPendingCkycAssignedByBranchId(ckyc1, statusArray));

			}

		} else if (request.getSearchId() != null && !request.getSearchId().equals("")
				&& request.getType().equals("1")) {
			ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
			ckyc = repo.findbycif(ckyc1, statusArray);
			totalRecords.setTotalCount(1);
		} else if (request.getSearchId().equals("") && request.getAction().equals("")
				&& request.getType().equals("2")) {

			Page<CKYC_Customer> pageResult = repo.findPendingCkycDateWise(ckyc1, statusArray, startDate, endDate,
					pageable);
			ckyc = pageResult.getContent();
			totalRecords.setTotalCount(repo.findCountOfPendingCkycAssigned(ckyc1, statusArray, startDate, endDate));

		} else if (request.getBranchId() != null && !request.getBranchId().equals("")
				&& request.getType().equals("3")) {
			ckyc1.setBranchId(user.getBranch());
		//	ckyc1.setBranchId(Integer.parseInt(request.getBranchId()));
			Page<CKYC_Customer> pageResult = repo.getDetailsByBranchId(ckyc1,request.getBranchId(), statusArray, pageable);

	//		Page<CKYC_Customer> pageResult = repo.getDetailsByBranchId(ckyc1, statusArray, pageable);
			ckyc = pageResult.getContent();
			totalRecords.setTotalCount(repo.findCountOfPendingCkycAssignedByBranchId(ckyc1, statusArray));

		}

		List<PendingCkycAssignedResponse> ckycResponse = new ArrayList<>();

		for (int i = 0; i < ckyc.size(); i++) {
			PendingCkycAssignedResponse response = new PendingCkycAssignedResponse();
			CKYC_Customer customer = ckyc.get(i);
			response.setRowid(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerID(customer.getCustomerId().toString());
			String customer_Id = customer.getCustomerId().toString();
			int age = agecal.agecalcluatefromjson(customer.getCustomerDetails());
			List<AttachmentDetails> listOfAttachmentDetailsType = attachmentDetailRepo.getAttachments(customer_Id);
			List<String> attachmentDetailsList = new ArrayList<>();
			List<String> attachmentDetailsMinorCustList = new ArrayList<>();
			if (age < 10) {
				List<AttachmentMinorCust> attachmentDetailsMinorCust = attachmentMinorCustRepository
						.getRelatedPersonDocuments(customer_Id);
				for (AttachmentMinorCust attachment : attachmentDetailsMinorCust) {
					attachmentDetailsMinorCustList.add(attachment.getAttachmentDetailsType());
				}
			}

			if (listOfAttachmentDetailsType.size() != 0) {
				for (AttachmentDetails attachment : listOfAttachmentDetailsType) {
					attachmentDetailsList.add(attachment.getAttachmentDetailsType());
				}
			} else {
				attachmentDetailsList.add("Required: Photograph, POI, POA");
			}

			attachmentDetailsList.addAll(attachmentDetailsMinorCustList);
			String images = "";
			for(String attach : attachmentDetailsList) {
				
				images = images + " , "+attach;
			}
			images= images.substring(1, images.length());
			String a  = images.substring(1, images.length());
			System.out.println(" ============================= Images of customer "+a);
			response.setImages(a);

			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
					CKYC_CustomerFullName.class);
			CKYC_CustomerContactInfo contactDetails = (CKYC_CustomerContactInfo) toJSON
					.fromJson(customer.getCustomerContactInfo(), CKYC_CustomerContactInfo.class);
			response.setMobileNo(contactDetails.getMobileNo());
			response.setName(name.getFirstName() + " " + name.getMiddleName() + " " + name.getLastName());
			response.setReferenceNumber(customer.getSysReferenceNo());
			Timestamp timestamp = customer.getResponseOneTime();
			if (timestamp != null) {
				Date date1 = new Date(timestamp.getTime());
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				String formattedDate = sdf.format(date1);
				response.setAssignedDate(formattedDate);
			} else {
				response.setAssignedDate("");
			}
			ckycResponse.add(response);
		}

		totalRecords.setData(ckycResponse);
		return totalRecords;

	}

	@Override
	public ResponseEntity<byte[]> exportToExcel(PendingCkycAssignedRequest request) {
		if (tokenvalidation.validateToken(request.getToken())) {
			Date date = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yy");
			String currentDate = formatter.format(date);
			String fileName = "pendingCkyc_" + currentDate + ".xls";
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			String[] columns = { "Branch id", "Customer id", "Name", "Mobile No", "Reference number", "Assigned On" };

			Workbook workbook = excelUtility.createWorkbookWithHeader("PendingCkycReport", columns);
			Sheet sheet = workbook.getSheet("PendingCkycReport");

			List<PendingCkycAssignedResponse> ckycResponse = getExcelData(request);

			final int[] rowIndex = { 1 };
			ckycResponse.stream().forEach(result -> {
				Row row = sheet.createRow(rowIndex[0]++);
				row.createCell(0).setCellValue(result.getBranch());
				row.createCell(1).setCellValue(result.getCustomerID());
				row.createCell(2).setCellValue(result.getName());
				row.createCell(3).setCellValue(result.getMobileNo());

				row.createCell(4).setCellValue(result.getReferenceNumber());
				row.createCell(5).setCellValue(result.getAssignedDate());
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

	@Override
	public List<PendingCkycAssignedResponse> getExcelData(PendingCkycAssignedRequest request) {
		List<PendingCkycAssignedResponse> ckycResponse = new ArrayList<>();
		LocalDate date = null;
		LocalDateTime startDate = null;
		LocalDate end = null;
		LocalDateTime endDate = null;
		Pageable pageable = null;
		List<CKYC_Customer> ckyc = null;
		int[] statusArray = { 10 };
		Gson toJSON = new Gson();
		String userid = jwt.extractuserId(request.getToken());
		System.out.println("userid : " + userid);
		UserMaster user = userRepo.findbyUserName(userid);
		int recordType = 1;
		CKYC_Customer ckyc1 = new CKYC_Customer();
		ckyc1.setRecordType(recordType);
		ckyc1.setBranchId(user.getBranch());
	//	ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
		date = LocalDate.parse(request.getStartDate());

		startDate = date.atStartOfDay();
		end = LocalDate.parse(request.getEndDate());
		endDate = end.atTime(23, 59, 59);
		if (user.getRole() == 40 || user.getRole() == 50) {

			if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
				ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
				ckyc = repo.findbycif(ckyc1, statusArray);

			} else if (request.getSearchId().equals("") && request.getType().equals("2")) {

				int length = repo.findCountOfPendingCkycAssigned(ckyc1, statusArray, startDate, endDate);
				pageable = PageRequest.of(0, length);

				Page<CKYC_Customer> pageResult = repo.findPendingCkycDateWise(ckyc1, statusArray, startDate, endDate,
						pageable);

				ckyc = pageResult.getContent();
			} else if (request.getBranchId() != null && !request.getBranchId().equals("")
					&& request.getType().equals("3")) {
				ckyc1.setBranchId(user.getBranch());
				//ckyc1.setBranchId(Integer.parseInt(request.getBranchId()));
				int length = repo.findCountOfPendingCkycAssignedByBranchId(ckyc1, statusArray);
				pageable = PageRequest.of(0, length);

				Page<CKYC_Customer> pageResult = repo.getDetailsByBranchId(ckyc1, request.getBranchId(),statusArray, pageable);
				ckyc = pageResult.getContent();

			}
		}

		else if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
			ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
			ckyc = repo.findbycif(ckyc1, statusArray);
		} else if (request.getSearchId().equals("") && request.getAction().equals("")
				&& request.getType().equals("2")) {
			int length = repo.findCountOfPendingCkycAssigned(ckyc1, statusArray, startDate, endDate);

			pageable = PageRequest.of(0, length);
			Page<CKYC_Customer> pageResult = repo.findPendingCkycDateWise(ckyc1, statusArray, startDate, endDate,
					pageable);
			ckyc = pageResult.getContent();
		} else if (request.getBranchId() != null && !request.getBranchId().equals("")
				&& request.getType().equals("3")) {
   
			ckyc1.setBranchId(user.getBranch());
		//	ckyc1.setBranchId(Integer.parseInt(request.getBranchId()));

			int length = repo.findCountOfPendingCkycAssignedByBranchId(ckyc1, statusArray);
			pageable = PageRequest.of(0, length);

			Page<CKYC_Customer> pageResult = repo.getDetailsByBranchId(ckyc1, request.getBranchId(),statusArray, pageable);
			ckyc = pageResult.getContent();
		}

		for (int i = 0; i < ckyc.size(); i++) {
			PendingCkycAssignedResponse response = new PendingCkycAssignedResponse();
			CKYC_Customer customer = ckyc.get(i);
			response.setRowid(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerID(customer.getCustomerId().toString());
			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
					CKYC_CustomerFullName.class);
			CKYC_CustomerContactInfo contactDetails = (CKYC_CustomerContactInfo) toJSON
					.fromJson(customer.getCustomerContactInfo(), CKYC_CustomerContactInfo.class);
			response.setMobileNo(contactDetails.getMobileNo());
			response.setName(name.getPrefix() + " " + name.getFirstName() + " " + name.getMiddleName() + " "
					+ name.getLastName());
			response.setReferenceNumber(customer.getSysReferenceNo());
			Timestamp timestamp = customer.getResponseOneTime();
			Date date1 = new Date(timestamp.getTime());
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			String formattedDate = sdf.format(date1);
			response.setAssignedDate(formattedDate);

			ckycResponse.add(response);
		}

		return ckycResponse;
	}

}
