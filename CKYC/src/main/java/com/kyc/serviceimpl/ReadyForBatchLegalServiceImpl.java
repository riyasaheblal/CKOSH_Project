package com.kyc.serviceimpl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.bankMasterRepository.SFTP_Manager;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.LegalEntityName;
import com.kyc.model.ReadyForBatchLegalRequest;
import com.kyc.model.ReadyForBatchResponse;
import com.kyc.model.ReadyForBtachCount;

@Service
public class ReadyForBatchLegalServiceImpl {
	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private Ckyc_customer_legal_Repository repo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private SFTP_Manager sftp;
	@Value("${expiry.days.limit}")
	private int expiryDaysLimit;
	@Value("${storage.path1}")
	private String storagePath;
	//	@Autowired
	//	private RestTemplate restTemplate;
	public ResponseBean getRecords(ReadyForBatchLegalRequest request) {
		ResponseBean response = new ResponseBean();
		Gson toJSON = new Gson();
		String token = request.getToken();
		String bankCode = jwt.extractBankCode(token);
        String extractuserId = jwt.extractuserId(token);
        String extractpwd = jwt.extractpwd(token);
		if(tokenvalidation.validateToken(request.getToken())) {
			if (request.getType() != null) {
			if(request.getType().equals("1")) {
				if(request.getSearchId().isEmpty() || request.getSearchId()==null) {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("Please check customerId cannot be blank");
					return response;
				}
				List<ReadyForBatchResponse> singlecust = singlecust(request.getSearchId());
				if(singlecust==null) {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("No Data");
					return response;
				}
				response.setErrorCode(errorcode.SUCCESSCODE);
				response.setMessage("Single Customer Data");
				response.setResponse(singlecust);
				return response;
			}}
			int Total=0;
			try {
				List<CKYC_Customer_legal> customerData = null;
				Pageable pageable = PageRequest.of(request.getStart(), request.getLength());
				if(request.getRole()==40) {
					customerData=repo.getReadyForBatchBranch(4,Integer.parseInt(request.getBranchCode())  , pageable);
					Total=	repo.ReadyForBatchCountBranch(4,Integer.parseInt(request.getBranchCode()));
				}
				else {

					customerData=repo.getReadyForBatch(4, pageable);
					Total=	repo.getReadyForBatchCount(4);
				}

				ReadyForBtachCount TotalRecords = new  ReadyForBtachCount();
				TotalRecords.setIndBatchCreationFlag(sftp.invidualbatchquery(bankCode));
				TotalRecords.setLeBatchCreationFlag(sftp.legalbatchquery(bankCode));
				//sftp part
		   		String user = userRepo.checkinstitution(extractuserId,extractpwd);

				String msg="";
				String expiryDate = sftp.getExpiryDate(user);
				int checkExpiryDateIsGoingToExpired = sftp.checkExpiryDateIsGoingToExpired(user);
	//			System.out.println(user.getInstitutionId()+" "+login.getLoginId()+" "+checkExpiryDateIsGoingToExpired);
				if(checkExpiryDateIsGoingToExpired==1) {
					msg="Your SFTP Password is going to expire.Your expirydate is "+expiryDate +", Kindly update using SFTP Credentials tab under Adminstration menu.";
				}else {
					int checkExpiryAlreadyExpired = sftp.checkExpiryAlreadyExpired(user);
					System.out.println("iiiiiiiiiiiiiii"+ checkExpiryAlreadyExpired);
					if(checkExpiryAlreadyExpired==1) {
						msg="Your password has Already expired as per "+ expiryDate+" submitted by you. Kindly update password for further application access.";

					}
				}
				
				
				TotalRecords.setSftpExpiryMsg(msg);
				TotalRecords.setSftpExpiryDate(expiryDate);
				TotalRecords.setTotalCount(Total);
				if(customerData.isEmpty() || customerData==null) {
					response.setMessage("No Data Available");
					response.setErrorCode(errorcode.ERRORCODE);
					return response;
				}
				List<ReadyForBatchResponse> ReadyResponse = customerData.stream().map(customer -> {
					ReadyForBatchResponse batch = new ReadyForBatchResponse();
					batch.setId(customer.getId().toString());
					batch.setBranch(customer.getBranchId().toString());
					batch.setCustomerId(customer.getCustomerId().toString());
					System.out.println(customer.getFullName());
					LegalEntityName name = (LegalEntityName) toJSON.fromJson(customer.getFullName(),
							LegalEntityName.class);
					batch.setName(name.getLegalentityname());
					batch.setUpdateOn(customer.getLastUpdateTime());
					batch.setUpdatedBy(customer.getLastUpdateBy());


					return batch;
				}).collect(Collectors.toList());


				if (ReadyResponse == null)
				{

					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
				}
				else
				{
					if (ReadyResponse.size() == 0)
					{
						response.setMessage("data is available ");
						TotalRecords.setData(ReadyResponse);
						response.setErrorCode(errorcode.SUCCESSCODE);
					}
					else
					{
						TotalRecords.setData(ReadyResponse);
						response.setErrorCode(errorcode.SUCCESSCODE);
					}
				}


				response.setResponse(TotalRecords); 
			}
			catch(Exception  ex) {
				ex.printStackTrace();
				response.setMessage("Internal Server Error");
				response.setErrorCode(errorcode.ERRORCODE);
			}
		}
		else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}

		return response;
	}
	
	
//	public List<ReadyForBatchResponse> singlecust(String cutomerId) {
//	    List<Integer> statusList = Collections.singletonList(4); // Convert single value to a List		if(type.equals("01")) {
//		
//	    Gson toJSON = new Gson();														// {
//	    CKYC_Customer_legal getsinglecust = repo.getsinglecust(cutomerId, statusList);
//	    LegalEntityName name=(LegalEntityName) toJSON.fromJson(getsinglecust.getFullName(), LegalEntityName.class);
////		CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(getsinglecust.getFullName(),
////				CKYC_CustomerFullName.class);
//		ReadyForBatchResponse r=new ReadyForBatchResponse();
//		r.setBranch(String.valueOf(getsinglecust.getBranchId()));
//		r.setCustomerId(String.valueOf(getsinglecust.getCustomerId()));
//		r.setName(name.getLegalentityname());
//		r.setUpdatedBy(getsinglecust.getLastUpdateBy());
//		r.setId(String.valueOf(getsinglecust.getId()));
//		r.setUpdateOn(getsinglecust.getLastUpdateTime());
//		System.out.println(getsinglecust);
//		return r;
//	    
//		}
	
	
	public List<ReadyForBatchResponse> singlecust(String customerId) {
	    List<Integer> statusList = Collections.singletonList(4);
	    	    Gson gson = new Gson();
	    	    CKYC_Customer_legal getSingleCust = repo.getsinglecust(customerId, statusList);
	    	    if (getSingleCust == null) {
	        System.out.println("Customer not found for ID: " + customerId);
	        return Collections.emptyList();
	    }
	
	  //  CKYC_CustomerFullName name = gson.fromJson(getSingleCust.getFullName(), CKYC_CustomerFullName.class);
	    	    LegalEntityName name=(LegalEntityName) gson.fromJson(getSingleCust.getFullName(), LegalEntityName.class);
    
	    ReadyForBatchResponse response = new ReadyForBatchResponse();
	    response.setBranch(String.valueOf(getSingleCust.getBranchId()));
	    response.setCustomerId(String.valueOf(getSingleCust.getCustomerId()));
	    
	    response.setName((name.getLegalentityname()));   
	    response.setUpdatedBy(getSingleCust.getLastUpdateBy());
	    response.setId(String.valueOf(getSingleCust.getId()));
	    response.setUpdateOn(getSingleCust.getLastUpdateTime());
	    System.out.println("Customer Data: " + getSingleCust);
	   return Collections.singletonList(response);
	}
}
