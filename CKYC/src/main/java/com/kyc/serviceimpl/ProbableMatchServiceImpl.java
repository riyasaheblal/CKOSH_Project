package com.kyc.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.google.gson.Gson;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.ProbableMatchCount;
import com.kyc.model.ProbableMatchRequest;
import com.kyc.model.ProbableMatchResponse;
import com.kyc.service.ProbableMatch;

@Service
public class ProbableMatchServiceImpl implements ProbableMatch {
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
	private Ckyc_customer_legal_Repository lerepo;

	@Override
	public ResponseBean get_ProbableMatch_Records(ProbableMatchRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CKYC_Customer ckyc1 = new CKYC_Customer();
			ckyc1.setRecordType(recordType);
			ckyc1.setBranchId(user.getBranch());
			// ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			if (request.getStart().equals("") || request.getLength().equals("")) {
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else {
				ProbableMatchCount probable_match_Response = getCustomers(user, request, ckyc1);
				if (probable_match_Response == null) {
					response.setMessage("No data available.");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					if (probable_match_Response.getData().size() > 0) {
						response.setErrorCode(errorcode.SUCCESSCODE);
						response.setMessage("data is available.");
						response.setResponse(probable_match_Response);
					} else {
						response.setErrorCode(errorcode.ERRORCODE);
						response.setMessage("No data available.");
//						response.setResponse(probable_match_Response);
					}
				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	private ProbableMatchCount getCustomers(UserMaster user, ProbableMatchRequest request, CKYC_Customer ckyc1) {
		List<CKYC_Customer> ckyc = null;
		int[] statusArray = { 4 };
		Gson toJSON = new Gson();
		Pageable pageable = null;
		ProbableMatchCount totalRecords = new ProbableMatchCount();
		if (user.getRole() == 1 || user.getRole() == 4 || user.getRole() == 3) {
			pageable = PageRequest.of(Integer.parseInt(request.getStart()), Integer.parseInt(request.getLength()));
			String branch = request.getBranch_id();
			ckyc = repo.findProbableMatchCustomers(statusArray, pageable);
			totalRecords.setTotalCount(repo.findProbableMatchCustomersCount(statusArray));
			System.out.println(":::::::::::::::::::::::::::> heyyyyyyy" + user.getRole());

		}
		List<ProbableMatchResponse> probableMatchResponse = ckyc.stream().map(customer -> {
			ProbableMatchResponse response = new ProbableMatchResponse();
			response.setRowId(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerID(customer.getCustomerId().toString());
			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
					CKYC_CustomerFullName.class);

			response.setCustomerName(name.getPrefix() + " " + name.getFirstName() + " " + name.getMiddleName() + " "
					+ name.getLastName());
			response.setReferenceNumber(customer.getSysReferenceNo());
			response.setDate(customer.getPeriodicResponseUploadDate());
			return response;
		}).collect(Collectors.toList());
		totalRecords.setData(probableMatchResponse);
		return totalRecords;
	}

	@Override
	public ResponseBean get_leProbableMatch_Records(ProbableMatchRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			if (user.getRole() != 1 && user.getRole() != 4) {
				response.setMessage("Only admin can use this operation");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			}
			int recordType = 1;
			CKYC_Customer_legal ckyc1 = new CKYC_Customer_legal();
			ckyc1.setRecordType(recordType);
			ckyc1.setBranchId(user.getBranch());
			// ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			if (request.getStart().equals("") || request.getLength().equals("")) {
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else {
				ProbableMatchCount probable_match_Response = getleCustomers(user, request);
				if (probable_match_Response == null) {
					response.setMessage("No data available.");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					if (probable_match_Response.getData().size() > 0) {
						response.setErrorCode(errorcode.SUCCESSCODE);
						response.setMessage("data is available.");
						response.setResponse(probable_match_Response);
					} else {
						response.setErrorCode(errorcode.ERRORCODE);
						response.setMessage("No data available.");
//						response.setResponse(probable_match_Response);
					}
				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	private ProbableMatchCount getleCustomers(UserMaster user, ProbableMatchRequest request) {
		List<CKYC_Customer_legal> ckyc = null;
		int[] statusArray = { 4 };
		Pageable pageable = null;
		ProbableMatchCount totalRecords = new ProbableMatchCount();
		pageable = PageRequest.of(Integer.parseInt(request.getStart()), Integer.parseInt(request.getLength()));
		ckyc = lerepo.findleProbableMatchCustomers(statusArray, pageable);
		totalRecords.setTotalCount(lerepo.findleProbableMatchCustomersCount(statusArray));
		List<ProbableMatchResponse> probableMatchResponse = ckyc.stream().map(customer -> {
			ProbableMatchResponse response = new ProbableMatchResponse();
			response.setRowId(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerID(customer.getCustomerId().toString());
			String fulnm = customer.getFullName();
			JSONObject fullname = new JSONObject(fulnm);
			if (fulnm.contains("legalentitytype") || fulnm.contains("legalentityname")) {
				String legalentitytype = fullname.getString("legalentitytype");
				String legalentityname = fullname.getString("legalentityname");
				response.setCustomerName(legalentityname + " " + legalentitytype);
			} else {
				String prefix = fullname.getString("prefix");
				String firstName = fullname.getString("firstName");
				String middleName = fullname.getString("middleName");
				String lastName = fullname.getString("lastName");
				response.setCustomerName(prefix + " " + firstName + " " + middleName + " " + lastName);
			}
			response.setReferenceNumber(customer.getSysReferenceNo());
			response.setDate(customer.getPeriodicResponseUploadDate());
			return response;
		}).collect(Collectors.toList());
		totalRecords.setData(probableMatchResponse);
		return totalRecords;
	}
}