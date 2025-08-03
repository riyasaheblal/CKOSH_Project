package com.kyc.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.CkycAssignedRecordsCount;
import com.kyc.model.CkycAssignedRequest;
import com.kyc.model.CkycAssignedResponse;
import com.kyc.service.CkycAssignedService;

@Service
public class CkycAssignedServiceImpl implements CkycAssignedService {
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

	@Override
	public ResponseBean getCkycAssignedRecords(CkycAssignedRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CKYC_Customer ckyc1 = new CKYC_Customer();
			ckyc1.setRecordType(recordType);
			ckyc1.setBranchId(user.getBranch());
		//	ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			if (request.getSearchId().equals("") && request.getType().equals("1")) {
				response.setMessage("Please Enter customer Id");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if (request.getSearchId() != null && !request.getSearchId().equals("")
					&& request.getType().equals("2")) {
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if (request.getType().equals("") || request.getType() == null) {
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if ((request.getBranch() == null || request.getBranch().equals(""))
					&& request.getType().equals("3")) {
				response.setMessage("Please Select Branch");
				response.setErrorCode(errorcode.ERRORCODE);
			} else if (request.getType().equals("2")&&(request.getStartDate().equals("") || request.getEndDate().equals(""))) {
				response.setMessage("Please Select Date");
				response.setErrorCode(errorcode.ERRORCODE);
			} else if ((request.getType().equals("2") || request.getType().equals("3")) && (String.valueOf(request.getLength()).equals("0"))){
				response.setMessage("Invalid pageable size");
				response.setErrorCode(errorcode.ERRORCODE);
			}else {
				CkycAssignedRecordsCount ckycResponce = getCustomers(user, request, ckyc1);
				if (ckycResponce == null) {
					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					if (ckycResponce.getData().size() == 0) {
						response.setMessage("No data available");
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

	private CkycAssignedRecordsCount getCustomers(UserMaster user, CkycAssignedRequest request, CKYC_Customer ckyc1) {
		List<CKYC_Customer> ckyc = null;
		int[] statusArray = { 8 };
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
		}

		CkycAssignedRecordsCount totalRecords = new CkycAssignedRecordsCount();
		if (user.getRole() == 40 || user.getRole() == 50) {
			
			// fetching ckyc number by customer id ----------------role maker/checker
			if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
				ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
				ckyc = repo.findbycifBranch(ckyc1, statusArray);
				totalRecords.setTotalCount(1);
			}
			
			// fetching ckyc number by date ----------------role maker/checker
			else if (request.getSearchId().equals("") && request.getType().equals("2")) {
				ckyc = repo.findbydateall1(ckyc1, statusArray, startDate, endDate, pageable);
				totalRecords.setTotalCount(repo.findBranchCountall(ckyc1, statusArray, startDate, endDate));
			}
			
			// fetching ckyc number by branch ----------------role maker/checker
			else if (request.getType().equals("3")
					&& !(request.getBranch().equals("") || request.getBranch() == null)) {
				pageable = PageRequest.of(request.getStart(), request.getLength());
				String branch = request.getBranch();
				ckyc = repo.findCkycAssignedByBranch(statusArray, branch, pageable);
				totalRecords.setTotalCount(repo.findCkycAssignedCountByBranch(statusArray, branch));
			}

		}

		// fetching ckyc number by customer ----------------role Admin
		else if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
			ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
			ckyc = repo.findbycif(ckyc1, statusArray);
			totalRecords.setTotalCount(1);
		}
		
		// fetching ckyc number by date ----------------role Admin
		else if (request.getSearchId().equals("") && request.getAction().equals("") && request.getType().equals("2")) {
			pageable = PageRequest.of(request.getStart(), request.getLength());
			for (int status : statusArray) {
	            System.out.println(status);
	        }
			System.out.println(ckyc1.getRecordType());
			ckyc = repo.findCkycAssignedByDateAdmin(ckyc1, statusArray, startDate, endDate, pageable);
			int ckycAssignedCountByDateAdmin = repo.findCkycAssignedCountByDateAdmin(ckyc1, statusArray, startDate, endDate);
			System.out.println(ckycAssignedCountByDateAdmin);
			totalRecords.setTotalCount(ckycAssignedCountByDateAdmin);
		}
		
		// fetching ckyc number by branch ----------------role Admin
		else {
			pageable = PageRequest.of(request.getStart(), request.getLength());
			String branch = request.getBranch();
			ckyc = repo.findCkycAssignedByBranch(statusArray, branch, pageable);
			totalRecords.setTotalCount(repo.findCkycAssignedCountByBranch(statusArray, branch));
		}

		List<CkycAssignedResponse> ckycResponse = ckyc.stream().map(customer -> {
			CkycAssignedResponse response = new CkycAssignedResponse();
			response.setRowId(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerId(customer.getCustomerId().toString());
			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
					CKYC_CustomerFullName.class);
			String contact = customer.getCustomerContactInfo();
			ObjectMapper mapper = new ObjectMapper();
			try {
				JsonNode jsonNode = mapper.readTree(contact);
				contact = jsonNode.get("mobileNo").asText();
				response.setMobileNumber(contact);
			} catch (JsonMappingException e) {
				e.printStackTrace();
			} catch (JsonProcessingException e) {
				e.printStackTrace();
			}
			response.setName(name.getPrefix() + " " + name.getFirstName() + " " + name.getMiddleName() + " "
					+ name.getLastName());
			response.setCkycNumber(customer.getCkycNumber());
			if (customer.getPeriodicResponseUploadDate() == null) {
				response.setAssignedDate(customer.getResponseOneTime());
			} else {

				response.setAssignedDate(customer.getPeriodicResponseUploadDate());
			}

			return response;
		}).collect(Collectors.toList());
		totalRecords.setData(ckycResponse);
		return totalRecords;

	}
}
