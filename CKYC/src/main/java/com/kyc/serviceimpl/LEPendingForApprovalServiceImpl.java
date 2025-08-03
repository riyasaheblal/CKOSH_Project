package com.kyc.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.kyc.BankRepository.AttachmentDetailLegalRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.LEPendingForApprovalRecordsCount;
import com.kyc.model.LEPendingForApprovalResponse;
import com.kyc.model.PendingForApprovalRecordsCount;
import com.kyc.model.PendingForApprovalRequest;
import com.kyc.service.LEPendingForApprovalService;
import com.kyc.utility.ageCalculator;
import com.kyc.utility.jsonExtractor;

@Service
public class LEPendingForApprovalServiceImpl implements LEPendingForApprovalService {
	@Autowired
	private jwtutil jwt;
	@Autowired
	private ageCalculator agecal;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private Ckyc_customer_legal_Repository repo;
	@Autowired
	private AttachmentDetailLegalRepository attachment;

	@Autowired
	private jsonExtractor extractFromJson;

	@Override
	public ResponseBean getLegalPendingForApprovalRecords(PendingForApprovalRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CKYC_Customer_legal ckyc1 = new CKYC_Customer_legal();
			ckyc1.setRecordType(recordType);
			if (request.getType().equals("1") && (request.getSearchId().equals("") || request.getSearchId() == null)) {
				System.out.println(" customer id is null");
				response.setMessage("Customer Id can't be null");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			}
			if (request.getRole() == "" || request.getRole() == null) {
//				System.out.println(" >>>>>>>>>>>>>>>>>>>>>>>>>>>>  user role " + request.getUserRole());
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
			} else if (String.valueOf(request.getLength()).equals("0") && request.getType().equals("2")) {
				response.setMessage("invalid pageable size");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else {
//				System.out.println(" line 80");
				LEPendingForApprovalRecordsCount legalResponse = getCustomers(user, request, ckyc1);
				if (legalResponse == null) {
					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					if (legalResponse.getData() == null || legalResponse.getData().size() == 0) {
						response.setMessage("No Data Found");
						response.setErrorCode(errorcode.ERRORCODE);
					} else {
//						System.out.println("    76");
						response.setResponse(legalResponse);
					}
				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	private LEPendingForApprovalRecordsCount getCustomers(UserMaster user, PendingForApprovalRequest request,
			CKYC_Customer_legal ckyc1) {
		List<CKYC_Customer_legal> ckyc = null;
		int[] statusArray = { 3 };
		Gson toJSON = new Gson();
		LocalDate end = null;
		Pageable pageable = null;
		LEPendingForApprovalRecordsCount totalRecords = new LEPendingForApprovalRecordsCount();

		if (request.getRole().equals("40") || request.getRole().equals("50")) {

			if (request.getType().equals("2")) {
				pageable = PageRequest.of(request.getStart(), request.getLength());
				String branch = request.getBranch();
				ckyc = repo.findLegalPendingForApprovalByBranch(branch, ckyc1, statusArray, pageable);
				totalRecords.setTotalCount(repo.findCountPendingForApprovalBranch(statusArray,branch));
			}else {
				ckyc = repo.findPendingForApprovalCustomer(request.getSearchId(), statusArray);
				totalRecords.setTotalCount(1);
			}
		} else {
			if (request.getType().equals("1") && !(request.getSearchId() == null || request.getSearchId().equals(""))) {
//				System.out.println(" >>>>>>>>>>>>>>>>>>>>>>> type 1");
				ckyc = repo.findPendingForApprovalCustomer(request.getSearchId(), statusArray);
				totalRecords.setTotalCount(1);

			} else if (request.getType().equals("2")) {
				System.out.println(" search by ONLOADING page ............ ADMIN");
//				System.out.println(" >>>>>>>>>>>>>>>>>>>>>>> type 2");
				pageable = PageRequest.of(request.getStart(), request.getLength());
				ckyc = repo.findPendingForApprovalAdmin(ckyc1, statusArray, pageable);
//				System.out.println(" list >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> size" + ckyc.size());
				System.out.println(" Count Of amdin >>>>>>>>>>>>> "+repo.findCountPendingForApprrovalAdmin(statusArray[0]));
				System.out.println(">>>>>>>>>>>>>>>>>>>>>>> status >> "+statusArray[0]);
				totalRecords.setTotalCount(repo.findCountPendingForApprrovalAdmin(statusArray[0]));
			}
		}
		List<LEPendingForApprovalResponse> legalPendingForApprovalResponse = ckyc.stream().map(customer -> {
			LEPendingForApprovalResponse response = new LEPendingForApprovalResponse();
			List<String> images = attachment.getImages(customer.getCustomerId());
			if (images != null) {
				String image = "";
				for (String imageName : images) {
					image = image + " " + imageName;
				}
				response.setImages(image);
			} else {
				response.setImages("Required : Photograph , POI , POA");
			}
			response.setRowId(customer.getId());
//			System.out.println(customer.getCustomerId());
			response.setBranch(customer.getBranchId());
			response.setCustomerId(customer.getCustomerId().toString());
			response.setData("Review Data");
//			System.out.println("   customer full name " + customer.getFullName());
//			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
//					CKYC_CustomerFullName.class);
//			System.out.println(name.getFirstName() + " " + name.getMiddleName() + " " + name.getLastName());
//			System.out.println();
			response.setName(extractFromJson.getLegalEntityName(customer.getFullName()));
			response.setUpdatedBy(customer.getLastUpdateBy());
			response.setUpdatedOn(customer.getLastUpdateTime());
			response.setLinkedCustomers(customer.getLinkedCustomer());
			return response;
		}).collect(Collectors.toList());
		totalRecords.setData(legalPendingForApprovalResponse);
		return totalRecords;
	}

	@Override
	public ResponseBean updateLegalApprovedRecords(PendingForApprovalRequest request) {
		ResponseBean response = new ResponseBean();
		Gson toJSON = new Gson();
		LocalDate date = LocalDate.now();
		 LocalDateTime now = LocalDateTime.now();
		if (tokenvalidation.validateToken(request.getToken())) {
			String username = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(username);
			String customerId = request.getSearchId();
			String declineReason = request.getComment();
			String updatedBy = request.getUsername();
			String rowId = request.getRowId();
			if (request.getType().equals("1")) {
				int status = 4;
				int i = repo.updateLegalApprovedRecords(status, declineReason, updatedBy, customerId, rowId,now);
				if (i == 1) {
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Record approved ");
				} else {
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Record not approved ");
				}
			} else if (request.getType().equals("2") && request.getComment().equals("")) {
				response.setErrorCode(errorcode.SUCCESSCODE);
				response.setMessage("Comment cant be null");

			} else {
				int status = 1;
				int i = repo.updateLegalApprovedRecords(status, declineReason, updatedBy, customerId, rowId,now);
				if (i == 1) {
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Record declined ");
				} else {
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Record not declined ");
				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}
}
