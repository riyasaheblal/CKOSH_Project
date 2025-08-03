package com.kyc.serviceimpl;

import java.util.*;
import com.google.gson.Gson;
import com.kyc.BankRepository.AttachmentMinorCustRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.BankRepository.AttachmentDetailRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.Bankentity.AttachmentDetails;
import com.kyc.Bankentity.AttachmentMinorCust;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerContactInfo;
import com.kyc.model.CKYC_CustomerCorrespondingAddress;
import com.kyc.model.CKYC_CustomerDetails;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.CKYC_CustomerResidentialAddress;
import com.kyc.model.CKYC_VerifierDetails;
import com.kyc.model.FailedRecordsRequest;
import com.kyc.model.FailedRecordsResponse;
import com.kyc.model.FailedRecordsCount;
import com.kyc.model.PendingFormRequest;
import com.kyc.model.PendingFormResponse;
import com.kyc.service.FailedRecords;
import com.kyc.utility.ageCalculator;

/**
 *
 * @author shubham.k
 */
@Service
public class FailedRecordsServiceImpl implements FailedRecords {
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
	private ageCalculator agecal;
	@Autowired
	private AttachmentDetailRepository attachment;
	@Autowired
	private AttachmentMinorCustRepository guardianAttachments;
	@Autowired
	private MappingService mappingService;

	@Override
	public ResponseBean getFailed_Records(FailedRecordsRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CKYC_Customer ckyc1 = new CKYC_Customer();
			ckyc1.setRecordType(recordType);
			ckyc1.setBranchId(user.getBranch());
			//ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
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
			} else if (request.getType().equals("3")
					&& (request.getBranch().equals("") || request.getBranch() == null)) {
				response.setMessage("Please select the branch");
				response.setErrorCode(errorcode.ERRORCODE);
			} else {
				FailedRecordsCount failed_Response = getCustomers(user, request, ckyc1);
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

	public FailedRecordsCount getCustomers(UserMaster user, FailedRecordsRequest request, CKYC_Customer ckyc1) {
		List<CKYC_Customer> ckyc = null;
		int[] status = { 9, 12 };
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
		FailedRecordsCount totalRecords = new FailedRecordsCount();
		System.out.println(request.getType() + user.getRole());

		// for checker
		if (user.getRole() == 40) {
			
			
			// for type one if user search by customer id
			if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
				System.out.println(" Branch Login  : : :  search By Customer");
				ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
				ckyc = repo.findbycifBranch(ckyc1, status);
				totalRecords.setTotalCount(1);
			}
			
			// for type 2 if user search by date
			else if (request.getSearchId().equals("") && request.getType().equals("2")) {
				System.out.println(" Branch Login  : : :  search By Date");
				ckyc = repo.findFailedRecordsByDate(ckyc1, status, startDate, endDate, pageable);
				totalRecords.setTotalCount(repo.findBranchCountall(ckyc1, status, startDate, endDate));
			}
			
			// for type 3 if user search by branch
			else if (request.getType().equals("3")) {
				System.out.println(" Branch Login  : : :  search By Branch");
				pageable = PageRequest.of(request.getStart(), request.getLength());
				ckyc1.setBranchId(user.getBranch());
			//	ckyc1.setBranchId(Integer.parseInt(request.getBranch()));
				ckyc = repo.findBranchFailedWithoutDate(ckyc1.getRecordType(), request.getBranch(),status, pageable);
				//ckyc = repo.findBranchFailedWithoutDate(ckyc1, request.getBranch(),status, pageable);
				totalRecords.setTotalCount(repo.findBranchFailedCountWithoutDate(ckyc1, status));
			}

		}

		// for admin search by customer id
		else if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
			System.out.println(" Admin search by customer id ");
			ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
			ckyc = repo.findbycif(ckyc1, status);
			totalRecords.setTotalCount(1);
		}

		// for admin search by date
		else if (request.getSearchId().equals("") && request.getType().equals("2")) {
			System.out.println(" Admin search by date ");
			ckyc = repo.findFailedRecodsByAdmin(ckyc1, status, startDate, endDate, pageable);
			totalRecords.setTotalCount(repo.findFailedRecodsCountByAdmin(ckyc1, status, startDate, endDate));
		} 
		
		// for admin search by branch
		else if (request.getType().equals("3")) {
			System.out.println(" Admin search by branch ");
			pageable = PageRequest.of(request.getStart(), request.getLength());
			ckyc1.setBranchId(request.getBranch());
			System.out.println(ckyc1.getRecordType()+" "+request.getBranch()+" "+status);
		//	ckyc1.setBranchId(Integer.parseInt(request.getBranch()));
			ckyc = repo.findBranchFailedWithoutDate(ckyc1.getRecordType(), request.getBranch(),status, pageable);
			totalRecords.setTotalCount(repo.findBranchFailedCountWithoutDate(ckyc1, status));
		}

		List<FailedRecordsResponse> Failed_Records_Response = ckyc.stream().map(customer -> {
			FailedRecordsResponse response = new FailedRecordsResponse();
			response.setRowId(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerId(customer.getCustomerId().toString());
			response.setStageOneResponse(customer.getResponseOneTime());
			response.setAmmendDate(customer.getAmendDate());
			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
					CKYC_CustomerFullName.class);
			response.setName(name.getFirstName() + " " + name.getMiddleName() + " " + name.getLastName());
			response.setError(customer.getErrorDetails());
			response.setData("Need to review");
			int age = agecal.agecalcluatefromjson(customer.getCustomerDetails());
			if (age < 10) {
				List<AttachmentMinorCust> guardianimages = guardianAttachments
						.getRelatedPersonDocuments(customer.getCustomerId().toString());
				List<AttachmentDetails> customerattachments = attachment
						.getAttachments(customer.getCustomerId().toString());
				if (customerattachments.size() == 0) {
					if (guardianimages.size() == 0) {
						response.setImages("Required: Photograph, POI, POA, G Photograph,G POI");
					} else {
						response.setImages("G Photograph,G POI, Required: Photograph, POI, POA");
					}
				} else {
					if (guardianimages.size() == 0) {
						response.setImages(customerattachments.get(0).getAttachmentDetailsType() + " ,"
								+ customerattachments.get(1).getAttachmentDetailsType() + " ,"
								+ customerattachments.get(2).getAttachmentDetailsType()
								+ " , Required:G Photograph,G I&AProof");
					} else {
						response.setImages(customerattachments.get(0).getAttachmentDetailsType() + " ,"
								+ customerattachments.get(1).getAttachmentDetailsType() + " ,"
								+ customerattachments.get(2).getAttachmentDetailsType() + ", G "
								+ guardianimages.get(0).getAttachmentDetailsType() + ", G "
								+ guardianimages.get(1).getAttachmentDetailsType());
					}
				}

			} else {
				List<AttachmentDetails> customerattachments = attachment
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
			}
			return response;
		}).collect(Collectors.toList());
		totalRecords.setData(Failed_Records_Response);
		return totalRecords;
	}

	@Override
	public ResponseBean updateFailedRecords(FailedRecordsRequest request) {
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
				int i = repo.updateFailedRecords(status, date.toString(), customerId, rowId, username);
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