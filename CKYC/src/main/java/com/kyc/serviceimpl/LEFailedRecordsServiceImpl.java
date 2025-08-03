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
import com.kyc.BankRepository.LEFailedRecordsRepository;
import com.kyc.BankRepository.LeAttachmentDetailRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.Bankentity.LeAttachmentDetails;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.LEFailedRecordsRequest;
import com.kyc.model.LeFailedRecordsCount;
import com.kyc.model.LeFailedRecordsResponse;
import com.kyc.model.LegalEntityName;
import com.kyc.service.LEFailedRecordService;
import com.kyc.utility.ageCalculator;

/**
 *
 * @author Santosh.r
 */

@Service
public class LEFailedRecordsServiceImpl implements LEFailedRecordService {
	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private LEFailedRecordsRepository repo;
	@Autowired
	private ageCalculator agecal;
	@Autowired
	private LeAttachmentDetailRepository attachment;
//	@Autowired
//	private AttachmentMinorCustRepository  guardianAttachments;
	
	@Override
	public ResponseBean getLE_Failed_Records(LEFailedRecordsRequest request) {
		ResponseBean response = new ResponseBean();

		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CKYC_Customer_legal ckyc1 = new CKYC_Customer_legal();
			ckyc1.setRecordType(recordType);
			ckyc1.setBranchId(user.getBranch());
		//	ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			if (request.getSearchId().equals("") && request.getType().equals("1")) {
				response.setMessage("invalid option selected");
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
			} else {
				LeFailedRecordsCount failed_Response = getLeFailedRecordsCount(user, request, ckyc1);
				if (failed_Response == null) {
					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					if (failed_Response.getData().size() == 0) {
						response.setMessage("No Data Found");
						response.setErrorCode(errorcode.ERRORCODE);
					} else {
						response.setResponse(failed_Response);
					}
				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	public LeFailedRecordsCount getLeFailedRecordsCount(UserMaster user, LEFailedRecordsRequest request,
			CKYC_Customer_legal ckyc1) {
		List<CKYC_Customer_legal> ckyc = null;
		int[] status = { 9, 12 };
		Gson toJSON = new Gson();
		LocalDate date = null;
		LocalDateTime startDate = null;
		LocalDate end = null;
		LocalDateTime endDate = null;
		Pageable pageable = null;
		
			pageable = PageRequest.of(request.getStart(), request.getLength());
	

		// Parse dates and create pageable if both start and end dates are provided
		
		if ((request.getStartDate() != null && !request.getStartDate().equals(""))
				&& (request.getEndDate() != null && !request.getEndDate().equals(""))) {
			date = LocalDate.parse(request.getStartDate());
			startDate = date.atStartOfDay();
			end = LocalDate.parse(request.getEndDate());
			endDate = end.atTime(23, 59, 59);
			pageable = PageRequest.of(request.getStart(), request.getLength());
		}
		LeFailedRecordsCount totalRecords = new LeFailedRecordsCount();
		System.out.println(request.getType() + user.getRole());

		// Determine the search logic based on user role and request type
		// for checker
		if (user.getRole() == 40) {

			// for type one if user search by customer id
			if (request.getType().equals("3")) {
//				ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
				ckyc1.setBranchId(request.getBranch());
				ckyc = repo.findDataByBranch(ckyc1, status,pageable);

				totalRecords.setTotalCount(repo.countDataByBranch(ckyc1, status));
			}
			// for type 2 if user search by date
			else if (request.getSearchId().equals("") && request.getType().equals("2")) {
				ckyc = repo.findFailedRecordsByDate(ckyc1, status, startDate, endDate, pageable);
				totalRecords.setTotalCount(repo.findBranchCountall(ckyc1, status, startDate, endDate));
			}
		}

		// for admin search by customer id
		else if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
			ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
			ckyc = repo.findbycif(ckyc1, status);
			totalRecords.setTotalCount(1);

			for (CKYC_Customer_legal c : ckyc) {
				String fullName = c.getFullName();
				System.out.println("FullName::" + fullName);
				ckyc1.setFullName(fullName);

			}
		}

		// for admin search by date
		else if (request.getSearchId().equals("") && request.getType().equals("2")) {

			ckyc = repo.findFailedRecodsByAdmin(ckyc1, status, startDate, endDate, pageable);
			totalRecords.setTotalCount(repo.findFailedRecodsCountByAdmin(ckyc1, status, startDate, endDate));
		}

		// for admin search by branch
		else if (request.getType().equals("3")) {
			ckyc1.setBranchId(user.getBranch());
			//ckyc1.setBranchId(Integer.parseInt(request.getBranch()));
			System.out.println("                         =========================    Legal Failed Records : ");
			System.out.println(" Branch : "+ request.getBranch());
			ckyc1.setBranchId(request.getBranch());
			System.out.println(" status : "+status[0]+" "+status[1]);
			System.out.println(" pageable : "+pageable);
			ckyc = repo.findBranchFailedWithoutDate(ckyc1, status, pageable);
			totalRecords.setTotalCount(repo.findBranchFailedCountWithoutDate(ckyc1, status));
		}

		List<LeFailedRecordsResponse> LE_Failed_Records_Response = ckyc.stream().map(customer -> {
			LeFailedRecordsResponse response = new LeFailedRecordsResponse();
			response.setRowId(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerId(customer.getCustomerId().toString());
			response.setStageOneResponse(customer.getResponseOneTime());
			response.setAmmendDate(customer.getAmendDt());

			LegalEntityName name = (LegalEntityName) toJSON.fromJson(customer.getFullName(), LegalEntityName.class);

            //changed by riyaa
			response.setName(name.getLegalentityname());

			// response.setBranch(name.getLegalentityname());

			response.setError(customer.getErrorDetails());
			if (customer.getStatus() == 12) {
				response.setData("No issues");
			} else if (customer.getStatus() == 9) {
				response.setData("Need to review");
			}
			int age = 11;
			List<LeAttachmentDetails> customerattachments = attachment
					.getAttachments(customer.getCustomerId().toString());
			if (customerattachments.size() == 0) {
				response.setImages("Required: Photograph, POI, POA");
			} else {

				int imageCount =customerattachments.size();
				StringBuilder attachmentDetails = new StringBuilder();

				for (int i = 0; i < imageCount; i++) {
				attachmentDetails.append(customerattachments.get(i).getAttachmentDetailsType());
				if (i < imageCount - 1) {
				attachmentDetails.append(" ,");
				}
				}

				String result = attachmentDetails.toString();
				response.setImages(result);
			}
			return response;
		}).collect(Collectors.toList());
		totalRecords.setData(LE_Failed_Records_Response);
		return totalRecords;
	}

	@Override
	public ResponseBean leUpdateFailedRecords(LEFailedRecordsRequest request) {
		ResponseBean response = new ResponseBean();
		Gson toJSON = new Gson();
		LocalDate date = LocalDate.now();
		int status = 3;
		if (tokenvalidation.validateToken(request.getToken())) {
			String username = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(username);
			if (request.getSearchId() == "" || request.getSearchId() == null || request.getRowId() == ""
					|| request.getRowId() == null || request.getUsername() == "" || request.getUsername() == null) {
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
			} else {
				String customerId = request.getSearchId();
				String rowId = request.getRowId();
				int i = repo.leUpdateFailedRecords(status, date.toString(), customerId, rowId, username);
				if (i == 1) {
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Data Updated Succesfully");
				} else {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("Data not updated");
				}

			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}
}