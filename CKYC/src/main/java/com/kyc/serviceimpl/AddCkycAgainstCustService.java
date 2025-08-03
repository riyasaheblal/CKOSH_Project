package com.kyc.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CIFData;
import com.kyc.serviceimpl.jwtutil;

@Service
public class AddCkycAgainstCustService {
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcodeutility;
	//	@Autowired
	//	private CIF_Search_Dao cif_Search_Dao;
	@Autowired
	private jwtutil jwt;
	@Autowired
	private Ckyc_customerRepository ckyc_customerRepository;

	private static final String CKYC_NUMBER_REGEX = "^[0-9]{14}$";


	public ResponseBean addckycAginstcust(String ckycNumber, String customerId, String token,String type) {
		ResponseBean response = new ResponseBean();
		if(tokenvalidation.validateToken(token)) {


			String bankShortName =jwt.extractBankCode(token);
			if(customerId==null || customerId.isEmpty()) {
				response.setMessage("customerId cannot be null");
				response.setErrorCode(errorcodeutility.ERRORCODE);
				return response;
			}
			if(type.equals("1")) {
				List<CKYC_Customer> searchIDList = ckyc_customerRepository.getCIFSearch(customerId);
				System.out.println("searchIDList:: "+searchIDList);
				if(searchIDList!=null && !searchIDList.isEmpty()) {
					for (CKYC_Customer row : searchIDList) {
						Long customerId1 = row.getCustomerId();  // customer_id
						String ckycNumber1 = row.getCkycNumber();  // ckycNumber

						System.out.println("Customer ID: " + customerId1 + ", CKYC Number: " + ckycNumber1);
						if(customerId1==null || customerId1==0) {
							response.setMessage("Customerid is not valid please check");
							response.setErrorCode(errorcodeutility.ERRORCODE);
							return response;
						}
						if(ckycNumber1!=null && !ckycNumber1.isEmpty()) {
							response.setMessage("CKYC Number Already Exist For This CustomerId:: "+customerId);
							response.setErrorCode(errorcodeutility.ERRORCODE);
							return response;
						}else {
							response.setMessage("Please Add CKYC Number");
							response.setErrorCode(errorcodeutility.SUCCESSCODE);
							return response;
						}
					}

				}else {
					response.setMessage("This CustomerId Is Not Present");
					response.setErrorCode(errorcodeutility.ERRORCODE);
					return response;}
			}
			else if(type.equals("2")) {
				//searchIDList = cif_Search_Dao.getCIFSearch(bankShortName, customerId);
				System.out.println("Going to add CKYC NUMBER");
				if(ckycNumber==null || ckycNumber.isEmpty()) {
					response.setMessage("ckycNumber cannot be null");
					response.setErrorCode(errorcodeutility.ERRORCODE);
					return response;
				}
				List<CIFData> searchIDList = ckyc_customerRepository.getCkycSearch(ckycNumber);
				if(searchIDList!=null && !searchIDList.isEmpty()) {
					response.setMessage("This CKYC Number Already Exist Please Add New CKYCNumber");
					response.setErrorCode(errorcodeutility.ERRORCODE);
					return response;
				}

				LocalDateTime date = LocalDateTime.now();
				String lastupdatedempId = jwt.extractuserId(token);
				System.out.println("lastupdatedempId :: "+lastupdatedempId);

				int updateByCkycNumByCustId =ckyc_customerRepository.updateByCkycNumByCustId(ckycNumber, date, lastupdatedempId, customerId);
				//	boolean updateByCkycNumByCustId = cif_Search_Dao.updateByCkycNumByCustId(bankShortName,ckycNumber,customerId,date,lastupdatedempId);
				if(updateByCkycNumByCustId>=1) {
					if (!isValidCkycNumber(ckycNumber)) {
						response.setMessage("CKYC Number should be 14 digit");
						response.setErrorCode(errorcodeutility.ERRORCODE);
						return response;
					}
					response.setMessage("CKYC number added succesfully");
					response.setErrorCode(errorcodeutility.SUCCESSCODE);
					return response;
				}
				else {
					response.setMessage("CKYC is not valid please check");
					response.setErrorCode(errorcodeutility.ERRORCODE);
					return response;
				}

			}
			else {
				System.out.println("Token validation failed. User not authenticated.");
				response.setMessage(errorcodeutility.reLoginMsg);
				response.setErrorCode(errorcodeutility.unAuthenticated);


			}
			return response;
		}else {
			response.setMessage("Please check type");
			response.setErrorCode(errorcodeutility.ERRORCODE);
			return response;
		}
	}

	private boolean isValidCkycNumber(String ckycNumber) {
		return ckycNumber != null && ckycNumber.matches(CKYC_NUMBER_REGEX);
	}

}
