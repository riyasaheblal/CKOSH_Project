package com.kyc.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.Batch_Details_Repo;
import com.kyc.BankRepository.CKYCRestoredRecordsIndividualRepo;
import com.kyc.BankRepository.CKYCRestoredRecordsLegalRepo;
import com.kyc.BankRepository.CkycDataRelatedCustomerRepository;
import com.kyc.BankRepository.CkycDataRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CountRequest;
import com.kyc.model.CountResponse;
import com.kyc.model.LapsedRecordCountResponse;
import com.kyc.service.CountService;
import com.kyc.utility.ExcelUtility;

@Service
public class CountServiceImp implements CountService {

	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private CkycDataRepository ckycDataRepository;
	@Autowired
	private Ckyc_customerRepository ckyc_customerRepository;
	@Autowired
	private CkycDataRelatedCustomerRepository ckycDataRelatedCustomerRepository;
	@Autowired
	private CKYCRestoredRecordsIndividualRepo cKYCRestoredRecordsIndividualRepo;
	@Autowired
	private CKYCRestoredRecordsLegalRepo cKYCRestoredRecordsLegalRepo;

	@Override
	public ResponseBean calculateCount(CountRequest request) {
		String type = request.getType();
		String branchId = request.getBranchId();
		String startDate = request.getStartDate();
		String endDate = request.getEndDate();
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

			if ("A".equals(type)) {
				int count = ckycDataRepository.fetchLapsedCount();
				CountResponse countResponse = new CountResponse();
				countResponse.setCount(count);
				response.setResponse(countResponse);
			} else if ("B".equals(type)) {
				int count = 0;
				if (request.getBranchId() != null && !request.getBranchId().equals("")) {
					count = ckyc_customerRepository.countByBranchId(branchId);
				} else if (request.getStartDate() != null && !request.getStartDate().equals("")
						&& request.getEndDate() != null && !request.getEndDate().equals("")) {
					count = ckyc_customerRepository.countByDate(startDate, endDate);
				}
				CountResponse countResponse = new CountResponse();
				countResponse.setCount(count);
				response.setResponse(countResponse);
			} else if ("C".equals(type)) {
				//int count = ckyc_customerRepository.deletedCIFCount();
				CountResponse countResponse = new CountResponse();
				//countResponse.setCount(count);
				response.setResponse(countResponse);
			} else if ("D".equals(type)) {
			//	int count = ckycDataRelatedCustomerRepository.deletedLegalCIFCount();
			//	CountResponse countResponse = new CountResponse();
			//	countResponse.setCount(count);
			//	response.setResponse(countResponse);
			} else if ("E".equals(type)) {
			//	int count = cKYCRestoredRecordsIndividualRepo.restoredCount();
				CountResponse countResponse = new CountResponse();
			//	countResponse.setCount(count);
				response.setResponse(countResponse);
			} else if ("F".equals(type)) {
			//	int count = cKYCRestoredRecordsLegalRepo.legalrestoredCount();
				CountResponse countResponse = new CountResponse();
			//	countResponse.setCount(count);
				response.setResponse(countResponse);
			}

		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

}
