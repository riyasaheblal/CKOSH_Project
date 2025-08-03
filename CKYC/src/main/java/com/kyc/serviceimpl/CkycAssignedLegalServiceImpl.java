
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
import com.kyc.BankRepository.CkycDataRelatedCustomerRepository;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.Bankentity.CkycDataRelatedCustomer;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.config.CustomLogger;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.CkycAssignedRecordsCount;
import com.kyc.model.CkycAssignedRequest;
import com.kyc.model.CkycAssignedResponse;
import com.kyc.model.LegalEntityName;
import com.kyc.service.CkycAssignedLegalService;

@Service
public class CkycAssignedLegalServiceImpl implements CkycAssignedLegalService {
	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private CkycDataRelatedCustomerRepository repo;

	@Override
	public ResponseBean getCkycAssignedRecords(CkycAssignedRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CkycDataRelatedCustomer ckyc1=new CkycDataRelatedCustomer();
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
			} 
			else if (request.getType().equals("2")&&(request.getStartDate().equals("") || request.getEndDate().equals(""))) {
				response.setMessage("Please Select Date");
				response.setErrorCode(errorcode.ERRORCODE);
			} else if ((request.getType().equals("2") || request.getType().equals("3")) && (String.valueOf(request.getLength()).equals("0"))){
				response.setMessage("Invalid pageable size");
				response.setErrorCode(errorcode.ERRORCODE);
			}
			else {
				CkycAssignedRecordsCount ckycResponce = getCustomers(user, request, ckyc1);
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
			CustomLogger.log("Relogin", "W");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;

		//		if (tokenvalidation.validateToken(request.getToken())) {
		//			String userid = jwt.extractuserId(request.getToken());
		//			UserMaster user = userRepo.findbyUserName(userid);
		//			int recordType = 1;
		//			CkycDataRelatedCustomer ckyc1=new CkycDataRelatedCustomer();
		////			CKYC_Customer ckyc1 = new CKYC_Customer();
		//			ckyc1.setRecordType(recordType);
		//			ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
		//			if (request.getSearchId().equals("") && request.getType().equals("1")) {
		//				response.setMessage("invalid option selected");
		//				response.setErrorCode(errorcode.ERRORCODE);
		//				return response;
		//			} else if (request.getSearchId() != null && !request.getSearchId().equals("")
		//					&& request.getType().equals("2")) {
		//				response.setMessage("invalid option selected");
		//				response.setErrorCode(errorcode.ERRORCODE);
		//				return response;
		//			} else if (request.getType().equals("") || request.getType() == null) {
		//				response.setMessage("invalid option selected");
		//				response.setErrorCode(errorcode.ERRORCODE);
		//				return response;
		//			} else if ((request.getBranch() == null || request.getBranch().equals(""))
		//					&& request.getType().equals("3")) {
		//				response.setMessage("invalid option selected");
		//				response.setErrorCode(errorcode.ERRORCODE);
		//			} else {
		//				CkycAssignedRecordsCount ckycResponce = getCustomers(user, request, ckyc1);
		//				if (ckycResponce == null) {
		//					response.setMessage("No data available");
		//					response.setErrorCode(errorcode.ERRORCODE);
		//				} else {
		//					if (ckycResponce.getData().size() == 0) {
		//						response.setMessage("No Data Found");
		//						response.setErrorCode(errorcode.ERRORCODE);
		//					} else {
		//						response.setResponse(ckycResponce);
		//					}
		//				}
		//			}
		//		} else {
		//			CustomLogger.log("Relogin", "W");
		//			System.out.println("               Relogin");
		//			response.setMessage(errorcode.reLoginMsg);
		//			response.setErrorCode(errorcode.unAuthenticated);
		//		}
		//		return response;
	}

	private CkycAssignedRecordsCount getCustomers(UserMaster user, CkycAssignedRequest request, CkycDataRelatedCustomer ckyc1) {
		List<CkycDataRelatedCustomer> ckyc = null;
		int[] statusArray = { 8 };
		Gson toJSON = new Gson();
		LocalDate date = null;
		LocalDateTime startDate = null;
		LocalDate end = null;
		LocalDateTime endDate = null;
		Pageable pageable = null;
		CustomLogger.log("    ------------->"+request.getStart(), "I");
		CustomLogger.log("    ------------->"+request.getLength(), "I");
		//		System.out.println("    ------------->"+request.getStart());
		//		System.out.println("    ------------->"+request.getLength());

		if ((request.getStartDate() != null && !request.getStartDate().equals(""))
				&& (request.getEndDate() != null && !request.getEndDate().equals(""))) {
			date = LocalDate.parse(request.getStartDate());
			startDate = date.atStartOfDay();
			end = LocalDate.parse(request.getEndDate());
			endDate = end.atTime(23, 59, 59);
			pageable = PageRequest.of(request.getStart(), request.getLength());
		}

		CkycAssignedRecordsCount totalRecords = new CkycAssignedRecordsCount();
		if (user.getRole() == 40 || user.getRole() == 50)
		{
			if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
				ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
				System.out.println(ckyc1.getCustomerId()+" : "+ckyc1.getBranchId()+" : "+ckyc1.getRecordType());
				// fetching ckyc number by customer id ----------------role maker/checker
				ckyc = repo.findbycifBranch(ckyc1, statusArray);
				totalRecords.setTotalCount(1);
			} else if (request.getSearchId().equals("") && request.getType().equals("2")) {
				ckyc = repo.findbydateall(ckyc1, statusArray, startDate, endDate, pageable);
				totalRecords.setTotalCount(repo.findBranchCountall(ckyc1, statusArray, startDate, endDate));
			}

			// fetching ckyc number by branch ----------------role maker/checker
			else if (request.getType().equals("3")
					&& !(request.getBranch().equals("") || request.getBranch() == null)) {
				pageable = PageRequest.of(request.getStart(), request.getLength());
				String branch = request.getBranch();
				ckyc1.setBranchId(branch);
				ckyc = repo.findCkycAssignedByBranch(statusArray, ckyc1, pageable);
				totalRecords.setTotalCount(repo.findCkycAssignedCountByBranch(statusArray, ckyc1));
			}

		} 


		else if (request.getSearchId() != null && !request.getSearchId().equals("")
				&& request.getType().equals("1")) 
		{
			ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
			ckyc = repo.findbycif(ckyc1, statusArray);
			//	CustomLogger.log(" Test:: "+ckyc.get(0).getCustomerId(), "I");
			//	System.out.println(ckyc.get(0).getCustomerId());
			totalRecords.setTotalCount(1);
		} 


		//		else if (request.getSearchId().equals("") && request.getAction().equals("")
		//				&& request.getType().equals("2")) 


		else if (request.getSearchId() == null || request.getSearchId().equals("") && request.getType().equals("2")) 
		{

			pageable = PageRequest.of(request.getStart(), request.getLength());
			ckyc = repo.findCkycAssignedByDateAdmin(ckyc1, statusArray, startDate, endDate, pageable);
			totalRecords.setTotalCount(repo.findCkycAssignedCountByDateAdmin(ckyc1, statusArray, startDate, endDate));
		}

		else
		{
			pageable = PageRequest.of(request.getStart(), request.getLength());
			String branch = request.getBranch();
			CustomLogger.log("  ckyc assigned by branch", "I");
			CustomLogger.log(" start end "+pageable.getPageSize(), "I");
			//	System.out.println("  ckyc assigned by branch");
			System.out.println(" start end "+pageable.getPageSize());
				ckyc1.setBranchId(branch);
				ckyc = repo.findCkycAssignedByBranch(statusArray, ckyc1, pageable);
				totalRecords.setTotalCount(repo.findCkycAssignedCountByBranch(statusArray, ckyc1));
		}

		List<CkycAssignedResponse> ckycResponse = ckyc.stream().map(customer -> {
			CkycAssignedResponse response = new CkycAssignedResponse();
			System.out.println(customer.getId());
			response.setRowId(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerId(customer.getCustomerId().toString());
			LegalEntityName name=(LegalEntityName) toJSON.fromJson(customer.getFullName(),
					LegalEntityName.class);

			//			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
			//					CKYC_CustomerFullName.class);
			String contact = customer.getCustomerContactInfo();
			ObjectMapper  mapper = new ObjectMapper(); 
			try {
				JsonNode jsonNode = mapper.readTree(contact);
				contact = (jsonNode.has("mobileNo"))?jsonNode.get("mobileNo").asText() : " ";
				response.setMobileNumber(contact);
			} catch (JsonMappingException e) {
				e.printStackTrace();
			} catch (JsonProcessingException e) {
				e.printStackTrace();
			}
			//	response.setName(name.get)
			response.setName(name.getLegalentityname());
			response.setCkycNumber(customer.getCkycNumber());
			if(customer.getPeriodicResponseUploadDate()==null) {
				response.setAssignedDate(customer.getResponseOneTime());
			}
			else {

				response.setAssignedDate(customer.getPeriodicResponseUploadDate());
			}

			return response;
		}).collect(Collectors.toList());
		totalRecords.setData(ckycResponse);
		return totalRecords;

	}
}
