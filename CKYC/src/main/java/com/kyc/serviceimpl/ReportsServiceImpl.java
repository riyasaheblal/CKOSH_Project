package com.kyc.serviceimpl;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kyc.BankRepository.BranchMasterRepository;
import com.kyc.BankRepository.BranchSummaryReportLegalRepo;
import com.kyc.BankRepository.BranchSummaryReportRepo;
import com.kyc.BankRepository.CKYCRestoredRecordsIndividualRepo;
import com.kyc.BankRepository.CKYCRestoredRecordsLegalRepo;
import com.kyc.BankRepository.CkycDataRelatedCustomerRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.ProgressiveSummaryLegalRepo;
import com.kyc.BankRepository.ProgressiveSummaryReportRepo;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.BranchSummaryReport;
import com.kyc.Bankentity.BranchSummaryReportLegal;
import com.kyc.Bankentity.Branch_Master;
import com.kyc.Bankentity.CKYCRestoredRecordsIndividual;
import com.kyc.Bankentity.CKYCRestoredRecordsLegal;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CkycDataRelatedCustomer;
import com.kyc.Bankentity.ProgressiveSummaryLegal;
import com.kyc.Bankentity.ProgressiveSummaryReport;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.BranchDetailRequest;
import com.kyc.model.BranchDetailsResponse;
import com.kyc.model.BranchInfo;
import com.kyc.model.BranchInformation;
import com.kyc.model.BranchSummaryReportResponse;
import com.kyc.model.BranchSummaryRequest;
import com.kyc.model.BranchSummaryResponseCount;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.DeletedCIFResponse;
import com.kyc.model.DeletedCifResponseCount;
import com.kyc.model.FailedCIFResponse;
import com.kyc.model.FailedCifResponseCount;
import com.kyc.model.LegalEntityName;
import com.kyc.model.LegalFailedCIFResponse;
import com.kyc.model.LegalFailedCifResponseCount;
import com.kyc.model.LegalPendingCIFResponse;
import com.kyc.model.LegalPendingCifResponseCount;
import com.kyc.model.PendingCIFResponse;
import com.kyc.model.PendingCifResponseCount;
import com.kyc.model.ProgressiveInfo;
import com.kyc.model.ProgressiveSummaryReportResponse;
import com.kyc.model.ProgressiveSummaryRequest;
import com.kyc.model.ProgressiveSummaryResponseCount;
import com.kyc.model.RestoredCIFResponse;
import com.kyc.model.RestoredCifResponseCount;
import com.kyc.model.SummaryDetailsRequest;
import com.kyc.service.ReportsService;
import com.kyc.utility.ExcelUtility;

@Service
public class ReportsServiceImpl implements ReportsService {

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
	private BranchMasterRepository branchRepo;
	@Autowired
	private ExcelUtility excelUtility;
	@Autowired
	private BranchSummaryReportRepo branchSummaryReportRepo;
	@Autowired
	private ProgressiveSummaryReportRepo progressiveSummaryReportRepo;

	@Autowired
	private BranchSummaryReportLegalRepo branchSummaryReportLegalRepo;
	@Autowired
	private ProgressiveSummaryLegalRepo progressiveSummaryLegalRepo;
	@Autowired
	private CkycDataRelatedCustomerRepository ckycDataRelatedCustomerRepository;
	@Autowired
	private CKYCRestoredRecordsIndividualRepo cKYCRestoredRecordsIndividualRepo;
	@Autowired
	private CKYCRestoredRecordsLegalRepo cKYCRestoredRecordsLegalRepo;

	@Override
	public ResponseBean getSummaryDetails(SummaryDetailsRequest summaryDetailsRequest) {
		ResponseBean response = new ResponseBean();
		String type = summaryDetailsRequest.getType();
		if (tokenvalidation.validateToken(summaryDetailsRequest.getToken())) {
			String userid = jwt.extractuserId(summaryDetailsRequest.getToken());
			System.out.println("userid : " + userid);
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			CKYC_Customer ckyc1 = new CKYC_Customer();
			ckyc1.setRecordType(recordType);
			ckyc1.setBranchId(user.getBranch());
			// ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			if ("A".equals(type) || "B".equals(type) || "C".equals(type) || "D".equals(type) || "E".equals(type)
					|| "F".equals(type) || "G".equals(type) || "H".equals(type) || "I".equals(type) || "J".equals(type)
					|| "K".equals(type) || "L".equals(type)) {
				if ("A".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<BranchSummaryReportResponse> responseData = new ArrayList<>();

					int count = 0;

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							count++;
						}
					}

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<BranchSummaryReport> branchSummaryList = branchSummaryReportRepo
							.findBranchSummaryByBranchIds(branchIds, pageable);

					if (!branchSummaryList.isEmpty()) {
						for (BranchSummaryReport br : branchSummaryList) {
							BranchSummaryReportResponse res = new BranchSummaryReportResponse();
							res.setBranchCode(br.getBranchId());
							res.setFailedReord(br.getFailedRecord());
							res.setBranchName(br.getBranchName());
							res.setPendingNewRecords(br.getPendingNewRecords());
							res.setDeletedCif(br.getDeletedCif());
							res.setPendingForApproval(br.getPendingForApproval());
							res.setCkycProcessing(br.getCkycProcessing());
							res.setBatchGenerated(br.getBatchGenerated());
							res.setCkycNumberAssigned(br.getCkycNumberAssigned());
							res.setAwaitingCkycNumber(br.getAwaitingCkycNumber());
							responseData.add(res);
						}
					}

					BranchSummaryResponseCount bsrc = new BranchSummaryResponseCount();

					if (branchSummaryList.size() == 0) {
						response.setMessage("No data found");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				} else if ("B".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<BranchSummaryReportResponse> responseData = new ArrayList<>();

					int count = 0;

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							count++;
						}
					}

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<BranchSummaryReportLegal> branchSummaryList = branchSummaryReportLegalRepo
							.findBranchSummaryLegalByBranchIds(branchIds, pageable);

					if (!branchSummaryList.isEmpty()) {
						for (BranchSummaryReportLegal br : branchSummaryList) {
							BranchSummaryReportResponse res = new BranchSummaryReportResponse();
							res.setBranchCode(br.getBranchId());
							res.setFailedReord(br.getFailedRecord());
							res.setBranchName(br.getBranchName());
							res.setPendingNewRecords(br.getPendingNewRecords());
							res.setDeletedCif(br.getDeletedCif());
							res.setPendingForApproval(br.getPendingForApproval());
							res.setCkycProcessing(br.getCkycProcessing());
							res.setBatchGenerated(br.getBatchGenerated());
							res.setCkycNumberAssigned(br.getCkycNumberAssigned());
							res.setAwaitingCkycNumber(br.getAwaitingCkycNumber());
							responseData.add(res);
						}
					}

					BranchSummaryResponseCount bsrc = new BranchSummaryResponseCount();
					if (branchSummaryList.size() == 0) {
						response.setMessage("No data found");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;
				} else if ("C".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<ProgressiveSummaryReportResponse> responseData = new ArrayList<>();

					int count = 0;

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							count++;
						}
					}

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<ProgressiveSummaryReport> branchSummaryList = progressiveSummaryReportRepo
							.findProgressiveSummaryByBranchIds(branchIds, pageable);

					if (!branchSummaryList.isEmpty()) {
						for (ProgressiveSummaryReport pr : branchSummaryList) {
							ProgressiveSummaryReportResponse res = new ProgressiveSummaryReportResponse();
							res.setId(pr.getId());
							res.setBranch(pr.getBranch());
							res.setT1_approved_count(pr.getT1ApprovedCount());
							res.setT2_approved_Count(pr.getT2ApprovedCount());
							responseData.add(res);
						}
					}

					ProgressiveSummaryResponseCount bsrc = new ProgressiveSummaryResponseCount();
					if (branchSummaryList.size() == 0) {
						response.setMessage("No data found");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				} else if ("D".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<ProgressiveSummaryReportResponse> responseData = new ArrayList<>();

					int count = 0;

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							count++;
						}
					}

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<ProgressiveSummaryLegal> branchSummaryList = progressiveSummaryLegalRepo
							.findLegalProgressiveSummaryByBranchIds(branchIds, pageable);

					if (!branchSummaryList.isEmpty()) {
						for (ProgressiveSummaryLegal pr : branchSummaryList) {
							ProgressiveSummaryReportResponse res = new ProgressiveSummaryReportResponse();
							res.setId(pr.getId());
							res.setBranch(pr.getBranch());
							res.setT1_approved_count(pr.getT1ApprovedCount());
							res.setT2_approved_Count(pr.getT2ApprovedCount());
							responseData.add(res);
						}
					}

					ProgressiveSummaryResponseCount bsrc = new ProgressiveSummaryResponseCount();
					if (branchSummaryList.size() == 0) {
						response.setMessage("No data found");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				} else if ("E".equals(type)) {

					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<DeletedCIFResponse> responseData = new ArrayList<>();

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							// count++;
						}
					}

					int count = repo.deletedCIFCount(branchIds);

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<CKYC_Customer> deletedCIF = repo.findDeletedBybranchIds(branchIds, pageable);

					for (CKYC_Customer c : deletedCIF) {
						DeletedCIFResponse dsr = new DeletedCIFResponse();
						dsr.setCustomerId(c.getCustomerId());
						dsr.setBranchId(c.getBranchId());
						String fullnameJson = c.getFullName();
						try {
							String fullname = parseFullName(fullnameJson);
							dsr.setFullname(fullname);
						} catch (Exception e) {
							e.printStackTrace();
						}
						responseData.add(dsr);
					}
					DeletedCifResponseCount bsrc = new DeletedCifResponseCount();
					if (deletedCIF.size() == 0) {
						response.setMessage("No data available");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				} else if ("F".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<DeletedCIFResponse> responseData = new ArrayList<>();

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							// count++;
						}
					}

					int count = ckycDataRelatedCustomerRepository.deletedLegalCIFCount(branchIds);

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<CkycDataRelatedCustomer> deletedCIF = ckycDataRelatedCustomerRepository
							.deletedLegalCIF(branchIds, pageable);

					for (CkycDataRelatedCustomer c : deletedCIF) {
						DeletedCIFResponse dsr = new DeletedCIFResponse();
						dsr.setCustomerId(c.getCustomerId());
						dsr.setBranchId(c.getBranchId());
						String fullnameJson = c.getFullName();
						try {
							String fullname = legalFullName(fullnameJson);
							dsr.setFullname(fullname);
						} catch (Exception e) {
							e.printStackTrace();
						}
						responseData.add(dsr);
					}
					DeletedCifResponseCount bsrc = new DeletedCifResponseCount();
					if (deletedCIF.size() == 0) {
						response.setMessage("No data available");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				} else if ("G".equals(type)) {

					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<RestoredCIFResponse> responseData = new ArrayList<>();

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							// count++;
						}
					}

					int count = cKYCRestoredRecordsIndividualRepo.restoredCount(branchIds);

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<CKYCRestoredRecordsIndividual> restoredCIF = cKYCRestoredRecordsIndividualRepo
							.restoredCIF(branchIds, pageable);

					for (CKYCRestoredRecordsIndividual c : restoredCIF) {
						RestoredCIFResponse dsr = new RestoredCIFResponse();
						dsr.setCustomerId(c.getCustomerId());
						dsr.setBranchId(c.getBranchId());
						Timestamp t = c.getRestoredOn();
						LocalDateTime localDateTime = t.toLocalDateTime();
						DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
						String formattedString = localDateTime.format(formatter);
						dsr.setRestoredOn(formattedString);
						dsr.setUpdatedBy(c.getUpdatedBy());
						responseData.add(dsr);
					}
					RestoredCifResponseCount bsrc = new RestoredCifResponseCount();
					if (restoredCIF.size() == 0) {
						response.setMessage("No data available");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				} else if ("H".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<RestoredCIFResponse> responseData = new ArrayList<>();

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							// count++;
						}
					}

					int count = cKYCRestoredRecordsLegalRepo.legalrestoredCount(branchIds);

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<CKYCRestoredRecordsLegal> restoredCIF = cKYCRestoredRecordsLegalRepo
							.restoredLegalCIF(branchIds, pageable);

					for (CKYCRestoredRecordsLegal c : restoredCIF) {
						RestoredCIFResponse dsr = new RestoredCIFResponse();
						dsr.setCustomerId(c.getCustomerId());
						dsr.setBranchId(c.getBranchId());
						Timestamp t = c.getRestoredOn();
						LocalDateTime localDateTime = t.toLocalDateTime();
						DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
						String formattedString = localDateTime.format(formatter);
						dsr.setRestoredOn(formattedString);
						dsr.setUpdatedBy(c.getUpdatedBy());
						responseData.add(dsr);
					}
					RestoredCifResponseCount bsrc = new RestoredCifResponseCount();
					if (restoredCIF.size() == 0) {
						response.setMessage("No data available");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				} else if ("I".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<PendingCIFResponse> responseData = new ArrayList<>();

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							// count++;
						}
					}

					int count = repo.indiPendingCound(branchIds);

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<CKYC_Customer> restoredCIF = repo.indiPendingRecord(branchIds, pageable);

					for (CKYC_Customer c : restoredCIF) {
						PendingCIFResponse dsr = new PendingCIFResponse();
						dsr.setCustomerId(c.getCustomerId());
						dsr.setBranchId(c.getBranchId());
						dsr.setCifCreationDate(c.getCreateDate());
						dsr.setDeclineReason(c.getDeclineReason());
						String fullnameJson = c.getFullName();
						try {
							String fullname = parseFullName(fullnameJson);
							dsr.setFullName(fullname);
						} catch (Exception e) {
							e.printStackTrace();
						}
						dsr.setUpdatedBy(c.getUpdateByMaker());
						dsr.setError(c.getErrorDetails());
						responseData.add(dsr);
					}
					PendingCifResponseCount bsrc = new PendingCifResponseCount();
					if (restoredCIF.size() == 0) {
						response.setMessage("No data available");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				} else if ("J".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<FailedCIFResponse> responseData = new ArrayList<>();

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							// count++;
						}
					}

					int count = repo.indiFailedCound(branchIds);

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<CKYC_Customer> restoredCIF = repo.indiFailedRecord(branchIds, pageable);

					for (CKYC_Customer c : restoredCIF) {
						FailedCIFResponse dsr = new FailedCIFResponse();
						dsr.setCustomerId(c.getCustomerId());
						dsr.setBranchId(c.getBranchId());
						dsr.setAmmendDate(c.getAmendDate());

						String fullnameJson = c.getFullName();
						try {
							String fullname = parseFullName(fullnameJson);
							dsr.setFullname(fullname);
						} catch (Exception e) {
							e.printStackTrace();
						}

						dsr.setError(c.getErrorDetails());
						responseData.add(dsr);
					}
					FailedCifResponseCount bsrc = new FailedCifResponseCount();
					if (restoredCIF.size() == 0) {
						response.setMessage("No data available");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				} 
				else if ("K".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<LegalPendingCIFResponse> responseData = new ArrayList<>();

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							// count++;
						}
					}

					int count = ckycDataRelatedCustomerRepository.indiLegalPendingCound(branchIds);

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<CkycDataRelatedCustomer> restoredCIF = ckycDataRelatedCustomerRepository
							.indiLegalRecord(branchIds, pageable);

					for (CkycDataRelatedCustomer c : restoredCIF) {
						LegalPendingCIFResponse dsr = new LegalPendingCIFResponse();
						dsr.setCustomerId(c.getCustomerId());
						dsr.setBranchId(c.getBranchId());
						dsr.setCiFCreationDate(c.getCreateDt());
						dsr.setDeclineReason(c.getDeclineReason());
						dsr.setError(c.getErrorDetails());
						dsr.setRelatedCustomer(c.getLinkedCustomer());

						String fullnameJson = c.getFullName();
						try {
							String fullname = legalFullName(fullnameJson);
							dsr.setFullname(fullname);
						} catch (Exception e) {
							e.printStackTrace();
						}

						dsr.setError(c.getErrorDetails());
						responseData.add(dsr);
					}
					LegalPendingCifResponseCount bsrc = new LegalPendingCifResponseCount();
					if (restoredCIF.size() == 0) {
						response.setMessage("No data available");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				}
				//L
				else if ("L".equals(type)) {
					List<BranchInformation> noOfBranchId = summaryDetailsRequest.getBranchInfo();
					List<LegalFailedCIFResponse> responseData = new ArrayList<>();

					List<String> branchIds = new ArrayList<>();
					for (BranchInformation bInfo : noOfBranchId) {
						String branch = String.valueOf(bInfo.getBranchId()).trim();
						if (branch != null && !branch.isEmpty()) {
							branchIds.add(branch);
							// count++;
						}
					}

					int count = ckycDataRelatedCustomerRepository.indiLegalFailedCound(branchIds);

					int start = summaryDetailsRequest.getStart();
					int length = summaryDetailsRequest.getLength();
					Pageable pageable = PageRequest.of(start, length);

					List<CkycDataRelatedCustomer> restoredCIF = ckycDataRelatedCustomerRepository
							.failedLegalRecord(branchIds, pageable);

					for (CkycDataRelatedCustomer c : restoredCIF) {
						LegalFailedCIFResponse dsr = new LegalFailedCIFResponse();
						dsr.setCustomerId(c.getCustomerId());
						dsr.setBranchId(c.getBranchId());
						dsr.setAmendDate(c.getAmendDt());
						dsr.setError(c.getErrorDetails());
						

						String fullnameJson = c.getFullName();
						try {
							String fullname = legalFullName(fullnameJson);
							dsr.setFullname(fullname);
						} catch (Exception e) {
							e.printStackTrace();
						}

						dsr.setError(c.getErrorDetails());
						responseData.add(dsr);
					}
					LegalFailedCifResponseCount bsrc = new LegalFailedCifResponseCount();
					if (restoredCIF.size() == 0) {
						response.setMessage("No data available");
						response.setErrorCode(1);
					} else {
						bsrc.setTotalCount(count);
						bsrc.setData(responseData);
						response.setResponse(bsrc);
					}
					return response;

				}

			} else {
				response.setMessage("Invalid Type");
				response.setErrorCode(1);
			}

		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	public static String parseFullName(String fullNameJson) throws Exception {
		ObjectMapper objectMapper = new ObjectMapper();
		CKYC_CustomerFullName fullName = objectMapper.readValue(fullNameJson, CKYC_CustomerFullName.class);

		StringBuilder sb = new StringBuilder();
		if (fullName.getPrefix() != null) {
			sb.append(fullName.getPrefix()).append(" ");
		}
		if (fullName.getFirstName() != null) {
			sb.append(fullName.getFirstName()).append(" ");
		}
		if (fullName.getMiddleName() != null) {
			sb.append(fullName.getMiddleName()).append(" ");
		}
		if (fullName.getLastName() != null) {
			sb.append(fullName.getLastName());
		}

		return sb.toString().trim();
	}

	public static String legalFullName(String fullNameJson) throws Exception {
		ObjectMapper objectMapper = new ObjectMapper();
		LegalEntityName fullName = objectMapper.readValue(fullNameJson, LegalEntityName.class);

		StringBuilder sb = new StringBuilder();
		if (fullName.getLegalentityname() != null) {
			sb.append(fullName.getLegalentityname()).append(" ");
		}

		return sb.toString().trim();
	}

}
