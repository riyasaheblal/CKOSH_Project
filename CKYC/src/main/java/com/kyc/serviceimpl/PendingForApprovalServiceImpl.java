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
import com.kyc.BankRepository.AttachmentDetailRepository;
import com.kyc.BankRepository.AttachmentMinorCustRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.UserMaster;
import com.kyc.Controller.PendingForApprovalRecordsController;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.CkycAssignedRecordsCount;
import com.kyc.model.CkycAssignedRequest;
import com.kyc.model.CkycAssignedResponse;
import com.kyc.model.PendingForApprovalRecordsCount;
import com.kyc.model.PendingForApprovalRequest;
import com.kyc.model.PendingForApprovalResponse;
import com.kyc.service.PendingForApprovalService;
import com.kyc.utility.ageCalculator;

@Service
public class PendingForApprovalServiceImpl implements PendingForApprovalService {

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
	private Ckyc_customerRepository repo;
	@Autowired
	private AttachmentDetailRepository attachment;
	@Autowired
	private AttachmentMinorCustRepository guardianAttachments;

	@Override
	public ResponseBean getPendingForApprovalRecords(PendingForApprovalRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CKYC_Customer ckyc1 = new CKYC_Customer();
			ckyc1.setRecordType(recordType);

			if (request.getType().equals("1") && (request.getSearchId().equals("") || request.getSearchId() == null)) {
				System.out.println(" customer id is null");
				response.setMessage("Customer Id can't be null");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			}
			if (request.getRole() == "" || request.getRole() == null) {
				System.out.println(" User Role  : "+request.getRole() );
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
			} else if (String.valueOf(request.getLength()).equals("0") && request.getType().equals("2")) {
				response.setMessage("invalid pageable size");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if (request.getType().equals("2") && request.getBranch().equals("")) {
				response.setMessage("Branch can not be null , if branch login");
				response.setErrorCode(errorcode.ERRORCODE);
			} else {
				System.out.println(" line 80");
				PendingForApprovalRecordsCount pendingForApprovalResponse = getCustomers(user, request, ckyc1);
				if (pendingForApprovalResponse == null || pendingForApprovalResponse.getData().size() == 0) {
					System.out.println(" 88");
					if (request.getType().equals("2") && !request.getRole().equals("1")) {
						response.setMessage("No data found for selected branch , please enter correct branch");
					} else {
						response.setMessage("No Data availaible");
					}
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					response.setResponse(pendingForApprovalResponse);
				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	public PendingForApprovalRecordsCount getCustomers(UserMaster user, PendingForApprovalRequest request,
			CKYC_Customer ckyc1) {
		List<CKYC_Customer> ckyc = null;
		int[] statusArray = { 3 };
		Gson toJSON = new Gson();
		LocalDate end = null;
		Pageable pageable = null;
		PendingForApprovalRecordsCount totalRecords = new PendingForApprovalRecordsCount();

		if (request.getRole().equals("40") || request.getRole().equals("50")) {
			
			// fetching pending for approval  by customer id ((maker//checker) ) ----------------role (maker//checker) 
			if (request.getType().equals("1") && !(request.getSearchId() == null || request.getSearchId().equals(""))) {
				System.out.println(" : : : : : : : :  branch user  search by customer id");
				ckyc = repo.findPendingForApprovalCustomerBranch(request.getSearchId(), statusArray,
						request.getBranch());
				totalRecords.setTotalCount(1);
			} 
			
			// fetching pending for approval  on page loadibg(maker//checker) ----------------role (maker//checker) 
			else if (request.getType().equals("2")) {
				System.out.println(" : : : : : : : :  branch user  search on load");
				pageable = PageRequest.of(request.getStart(), request.getLength());
				String branch = request.getBranch();
				ckyc = repo.findPendingForApprovalByBranch(branch, ckyc1, statusArray, pageable);
				totalRecords.setTotalCount(repo.findCountOfPendingForApprovalByBranch(branch, ckyc1, statusArray));
			}

		} else {

			if (request.getType().equals("1") && !(request.getSearchId() == null || request.getSearchId().equals(""))) {
				System.out.println(" : : : : : : : :  admin search by customer id");
				ckyc = repo.findPendingForApprovalCustomer(request.getSearchId(), statusArray);
				totalRecords.setTotalCount(1);

			} else if (request.getType().equals("2")) {
				System.out.println(" : : : : : : : :  admin search on load");
				pageable = PageRequest.of(request.getStart(), request.getLength());
				ckyc = repo.findPendingForApprovalAdmin(ckyc1, statusArray, pageable);
				totalRecords.setTotalCount(repo.findCountOfPendingForApprovalAdmin(ckyc1, statusArray));
			}

		}



		List<PendingForApprovalResponse> pendingForApprovalResponse = ckyc.stream().map(customer -> {
			PendingForApprovalResponse response = new PendingForApprovalResponse();
			int age = agecal.agecalcluatefromjson(customer.getCustomerDetails());
			if (age < 10) {
				List<String> minorImages = attachment.getImages(customer.getCustomerId());
				// guardianAttachments.getMinorCustomerImages(customer.getCustomerId());
				List<String> guardianImgaes = guardianAttachments.getMinorCustomerImages(customer.getCustomerId());
				// attachment.getImages(Long.parseLong(customer.getLinkedCustomer()));
				String minorImage = "";
				String guardianImgae = "";
				if (minorImages != null && guardianImgaes != null) {
					for (String imageName : minorImages) {
						minorImage = minorImage + " " + imageName;
					}
					for (String imageName : guardianImgaes) {
						guardianImgae = guardianImgae + " " + imageName;
					}
					response.setImages(minorImage + "" + guardianImgae);
				} else {
					response.setImages("Required : Photograph , POT ,POA");
				}

			} else {
				List<String> images = attachment.getImages(customer.getCustomerId());
				if (images != null) {
					String image = "";
					for (String imageName : images) {
						if (image.equals("")) {
							image = image + imageName;
						} else {
							image = image + "," + imageName;
						}

					}
					response.setImages(image);
				} else {
					response.setImages("Required : Photograph , POI , POA");
				}
			}
			response.setRowId(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerID(customer.getCustomerId().toString());
			response.setData("Review Data");
			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
					CKYC_CustomerFullName.class);
			response.setName(name.getFirstName() + " " + name.getMiddleName() + " " + name.getLastName());
			response.setUpdatedBy(customer.getLastUpdateBy());
			response.setUpdatedOn(customer.getLastUpdateTime());
			return response;
		}).collect(Collectors.toList());
		totalRecords.setData(pendingForApprovalResponse);
		return totalRecords;
	}

	@Override
	public ResponseBean updateApprovedRecords(PendingForApprovalRequest request) {
		ResponseBean response = new ResponseBean();
		Gson toJSON = new Gson();
		LocalDate date = LocalDate.now();
		if (tokenvalidation.validateToken(request.getToken())) {
			String username = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(username);
			String customerId = request.getSearchId();
			String declineReason = request.getComment();
			String updatedBy = request.getUsername();
			 LocalDateTime now = LocalDateTime.now();
			String rowId = request.getRowId();
			if (request.getType().equals("1")) {
				int status = 4;
				int i = repo.updateApprovedRecords(status, declineReason, updatedBy, customerId, rowId,now);
				if (i == 1) {
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Record approved ");
				} else {
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Record not approved ");
				}

			} else if (request.getType().equals("2") && request.getComment().equals("")) {
				response.setMessage("Comment cant be null");
				response.setErrorCode(errorcode.ERRORCODE);
			} else {
				int status = 1;
				int i = repo.updateApprovedRecords(status, declineReason, updatedBy, customerId, rowId,now);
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
