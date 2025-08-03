package com.kyc.serviceimpl;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.CKYCRecordsStatusRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.ViewCustDetailsResponse;
import com.kyc.model.ViewCustomerDetailsRequest;
import com.kyc.model.ViewCustomerStatusRequest;
import com.kyc.model.ViewCustomerStatusResponse;
import com.kyc.service.ViewCustomerStatusService;

@Service
public class ViewCustomerStatusServiceImpl implements ViewCustomerStatusService {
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
	private Ckyc_customer_legal_Repository legalRepo;
	@Autowired
	private CKYCRecordsStatusRepository recordStatusRepo;

	@Override
	public ResponseBean get_CustomerStatusResponse(ViewCustomerStatusRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			if (request.getCustomerId().isEmpty()) {
				response.setMessage("Invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			}
			ViewCustomerStatusResponse CustomerStatusResponse = get_CustomerStatusResponse(user, request);
			if (CustomerStatusResponse.getStatusDescriptionIndividual() == null
					&& CustomerStatusResponse.getStatusDescriptionLegal() == null) {
				response.setMessage("No data available");
				response.setErrorCode(errorcode.ERRORCODE);
			} else {
				response.setResponse(CustomerStatusResponse);
				response.setMessage("Data is available");
				response.setErrorCode(errorcode.SUCCESSCODE);
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	private ViewCustomerStatusResponse get_CustomerStatusResponse(UserMaster user, ViewCustomerStatusRequest request) {
		ViewCustomerStatusResponse customerStatus = new ViewCustomerStatusResponse();
		if (user.getRole() == 1 || user.getRole() == 3 || user.getRole() == 4 || user.getRole() == 40) {
			CKYC_Customer c = repo.findCustomerStatusIndividual(request.getCustomerId());
			Integer ckycIndividual = 0;
			int statusIndividual = 0;
			if (c != null) {
				ckycIndividual = c.getStatus();
				statusIndividual = ckycIndividual;
			}
			System.out.println(" customer id in request :::: " + request.getCustomerId());
			CKYC_Customer_legal legalCustomer = legalRepo.findCustomerStatusLegal(request.getCustomerId());
			if (c == null && legalCustomer == null) {
				return customerStatus;
			}
			Integer ckycLegal = null;
			if (legalCustomer != null) {
				ckycLegal = legalCustomer.getStatus();
			}

			Integer statusLegal = (ckycLegal != null) ? ckycLegal : 0;
			String individualcustomerStatusDescription = recordStatusRepo.getStatusDesc(statusIndividual);
			System.out.println(" individual ::: " + ckycIndividual);
			System.out.println(" legal ::: " + ckycLegal);
			String legalcustomerStatusDescription = (ckycLegal != null) ? recordStatusRepo.getStatusDesc(statusLegal)
					: null;
			String customerType = (ckycLegal != null) ? legalCustomer.getLegalType() : null;
			System.out.println(ckycIndividual + " " + ckycLegal);

			if (ckycIndividual != 0 && ckycLegal == null) {
				System.out.println("78");
				if (statusIndividual != 0 && individualcustomerStatusDescription != null
						&& !individualcustomerStatusDescription.isEmpty()) {
					System.out.println("81");
					System.out.println(" individualcustomerStatusDescription > " + individualcustomerStatusDescription);
					customerStatus.setStatusDescriptionIndividual(individualcustomerStatusDescription);
					customerStatus.setCustomertype("Individual");
				}
			}

			else if (ckycIndividual == 0 && ckycLegal != null) {
				boolean isIndividual = statusIndividual != 0 && individualcustomerStatusDescription != null
						&& !individualcustomerStatusDescription.isEmpty();
				boolean isLegal = statusLegal != 0 && legalcustomerStatusDescription != null
						&& !legalcustomerStatusDescription.isEmpty();

				System.out.println(isIndividual + " " + isLegal);
				if (isIndividual && isLegal) {
					customerStatus.setStatusDescriptionIndividual(individualcustomerStatusDescription);
					customerStatus.setStatusDescriptionLegal(legalcustomerStatusDescription);
					customerStatus.setCustomertype("Individual, " + customerType);
				} else if (isIndividual) {
					customerStatus.setStatusDescriptionIndividual(individualcustomerStatusDescription);
					customerStatus.setCustomertype("Individual");
				} else if (isLegal) {
					customerStatus.setStatusDescriptionLegal(legalcustomerStatusDescription);
					customerStatus.setCustomertype(customerType);
				}
			}
		}
		return customerStatus;
	}

	@Override
	public ResponseBean getCustomerDetails(ViewCustomerDetailsRequest request) {

		ResponseBean response = new ResponseBean();
		
		if (tokenvalidation.validateToken(request.getToken())) {

			// this was initially created for only admin now changed to allow all users.
//			String userid = jwt.extractuserId(request.getToken());
//			UserMaster user = null;
//			try {
//				user = userRepo.findbyUserName(userid);
//			} catch (Exception e) {
//				response.setMessage("Some Error occurred getting user details");
//				response.setErrorCode(1);
//				e.printStackTrace();
//				return response;
//			}

			if (request.getType() == 1) {

				ViewCustDetailsResponse custDetails = new ViewCustDetailsResponse();

				if (request.getCustomerId() != null && !(request.getCustomerId() == "")) {

					CKYC_Customer customer = null;
					CKYC_Customer_legal customerLegal = null;
					try {

						customer = repo.findbycif_Individual(request.getCustomerId());
						if (customer != null) {

							// call the method
							custDetails = setIndividualCustomerResponseResponse(customer, "Individual");

							response.setErrorCode(0);
							response.setMessage("Customer details fetched successfully...");
							response.setResponse(custDetails);

							return response;

						} else {

							// handle legal customer.
							customerLegal = legalRepo.findCustomerStatusLegal(request.getCustomerId());

							if (customerLegal == null) {
								response.setErrorCode(1);
								response.setMessage("Customer not found or wrong CIF entered.");
								return response;
							}

							custDetails = setLegalCustomerDetails(customerLegal, "Legal");

							response.setErrorCode(0);
							response.setMessage("Customer details fetched successfully...");
							response.setResponse(custDetails);

							return response;

						}
					} catch (Exception e) {
						response.setMessage("Some Error occurred getting customer details");
						response.setErrorCode(1);
						e.printStackTrace();
						return response;
					}

				} else {
					response.setMessage("Customer id can not be empty");
					response.setErrorCode(1);
					return response;
				}

			} else if (request.getType() == 2) {
				// handle type 2 - search with ckyc no
				ViewCustDetailsResponse custDetails = new ViewCustDetailsResponse();

				if (request.getCkycNumber() != null && !(request.getCkycNumber() == "")) {

					CKYC_Customer customer = null;
					CKYC_Customer_legal customerLegal = null;

					try {

						customer = repo.findByCkycNumber(request.getCkycNumber());
						if (customer != null) {

							custDetails = setIndividualCustomerResponseResponse(customer, "Individual");

							response.setErrorCode(0);
							response.setMessage("Customer details fetched successfully...");
							response.setResponse(custDetails);

							return response;

						} else {
							
							// handle legal customer.
							customerLegal = legalRepo.findByCkycNo(request.getCkycNumber());

							if (customerLegal == null) {
								response.setErrorCode(1);
								response.setMessage("Customer not found or wrong CKYC No entered.");
								return response;
							}

							custDetails = setLegalCustomerDetails(customerLegal, "Legal");

							response.setErrorCode(0);
							response.setMessage("Success");
							response.setResponse(custDetails);

							return response;

						}
					} catch (Exception e) {
						response.setMessage("Some Error occurred getting customer details");
						response.setErrorCode(1);
						e.printStackTrace();
						return response;
					}

				} else {
					response.setMessage("CKYC No can not be empty");
					response.setErrorCode(1);
					return response;
				}

			} else {
				response.setErrorCode(1);
				response.setMessage("Invalid Request Type.");
				return response;
			}

		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	public ViewCustDetailsResponse setIndividualCustomerResponseResponse(CKYC_Customer customer, String customerType) {

		ViewCustDetailsResponse custDetails = new ViewCustDetailsResponse();

		// handle individual customer
		// set status
		try {
			custDetails.setStatus(recordStatusRepo.getStatusDesc(customer.getStatus()));
		} catch (Exception e) {
			custDetails.setStatus("N/A");
			e.printStackTrace();
		}
		String fullName = null;
		// set full name
		JSONObject jsonName = new JSONObject(customer.getFullName());
		fullName = new StringBuilder().append(jsonName.get("prefix")).append(" ").append(jsonName.get("firstName"))
				.append(" ").append(jsonName.get("middleName")).append(" ").append(jsonName.get("lastName")).toString();

		// set residential address
		JSONObject jsonResidentialAddr = new JSONObject(customer.getResidentialAddress());
		custDetails.setResedentialAddressLine1(
				(jsonResidentialAddr.get("line1") != null) ? String.valueOf(jsonResidentialAddr.get("line1")) : null);
		custDetails.setResedentialAddressLine2(
				(jsonResidentialAddr.get("line2") != null) ? String.valueOf(jsonResidentialAddr.get("line2")) : null);
		custDetails.setResedentialAddressLine3(
				(jsonResidentialAddr.get("line3") != null) ? String.valueOf(jsonResidentialAddr.get("line3")) : null);
		custDetails.setResedentialAddressPinCode(
				(jsonResidentialAddr.get("pinCode") != null) ? String.valueOf(jsonResidentialAddr.get("pinCode"))
						: null);

		// set corresponding address
		JSONObject jsonCorrsAddr = new JSONObject(customer.getCorrespondingAddress());
		custDetails.setCorrespondingAddressLine1(
				(jsonCorrsAddr.get("line1") != null) ? String.valueOf(jsonCorrsAddr.get("line1")) : null);
		custDetails.setCorrespondingAddressLine2(
				(jsonCorrsAddr.get("line2") != null) ? String.valueOf(jsonCorrsAddr.get("line2")) : null);
		custDetails.setCorrespondingAddressLine3(
				(jsonCorrsAddr.get("line3") != null) ? String.valueOf(jsonCorrsAddr.get("line3")) : null);
		custDetails.setCorrespondingAddressPinCode(
				(jsonCorrsAddr.get("pinCode") != null) ? String.valueOf(jsonCorrsAddr.get("pinCode")) : null);

		// set batch no
		custDetails
				.setBatchNo((customer.getCkycDataCol1() != null) ? String.valueOf(customer.getCkycDataCol1()) : null);
		// set linked customer
		custDetails.setLinkedCustomer(
				(customer.getLinkedCustomer() != null) ? String.valueOf(customer.getLinkedCustomer()) : null);
		// set mobile number
		JSONObject jsonContactDetails = new JSONObject(customer.getCustomerContactInfo());
		custDetails.setMobileNo(
				String.valueOf((jsonContactDetails.has("mobileNo2") ? jsonContactDetails.get("mobileNo2") : "N/A")));

		// set last updated on and by
		custDetails.setLastUpdatedBy(
				(customer.getLastUpdateBy() != null) ? String.valueOf(customer.getLastUpdateBy()) : null);
		custDetails.setLastUpdatedOn(
				(customer.getLastUpdateTime() != null) ? String.valueOf(customer.getLastUpdateTime()) : null);

		// set dates
		custDetails.setAmmendDate((customer.getAmendDate() != null) ? String.valueOf(customer.getAmendDate()) : null);
		custDetails.setCreateDate((customer.getCreateDate() != null) ? String.valueOf(customer.getCreateDate()) : null);
		custDetails.setResponseOneTime(
				(customer.getResponseOneTime() != null) ? String.valueOf(customer.getResponseOneTime()) : null);
		custDetails.setPeriodicResponse((customer.getPeriodicResponseUploadDate() != null)
				? String.valueOf(customer.getPeriodicResponseUploadDate())
				: null);

		custDetails.setCustomerId(String.valueOf(customer.getCustomerId()));
		custDetails.setCkycNo((customer.getCkycNumber() != null) ? customer.getCkycNumber() : "N/A");
		custDetails.setFullName(fullName);
		custDetails.setBranch(String.valueOf(customer.getBranchId()));
		custDetails.setCustomerType(customerType);

		// in case(future) any new detail added to the response set it from here onwards
		// for Individual

		return custDetails;
	}

	public ViewCustDetailsResponse setLegalCustomerDetails(CKYC_Customer_legal customerLegal, String customerType) {

		ViewCustDetailsResponse custDetails = new ViewCustDetailsResponse();

		try {
			custDetails.setStatus(recordStatusRepo.getStatusDesc(customerLegal.getStatus()));
		} catch (Exception e) {
			custDetails.setStatus("Error");
			e.printStackTrace();
		}
		String fullName = null;
		// construct legal full name
		JSONObject jsonName = new JSONObject(customerLegal.getFullName());
		if (jsonName.has("legalentityname") || jsonName.has("legalentitytype")) {
			fullName = new StringBuilder().append(jsonName.get("legalentityname")).toString();
		} else {
			fullName = new StringBuilder().append(jsonName.get("prefix")).append(" ").append(jsonName.get("firstName"))
					.append(" ").append(jsonName.get("middleName")).append(" ").append(jsonName.get("lastName"))
					.toString();
		}

		custDetails.setCustomerId(String.valueOf(customerLegal.getCustomerId()));
		custDetails.setCkycNo((customerLegal.getCkycNumber() != null) ? customerLegal.getCkycNumber() : "N/A");
		custDetails.setFullName(fullName);

		// set residential address
		JSONObject jsonResidentialAddr = new JSONObject(customerLegal.getResidentialAddress());
		custDetails.setResedentialAddressLine1(
				(jsonResidentialAddr.get("line1") != null) ? String.valueOf(jsonResidentialAddr.get("line1")) : null);
		custDetails.setResedentialAddressLine2(
				(jsonResidentialAddr.get("line2") != null) ? String.valueOf(jsonResidentialAddr.get("line2")) : null);
		custDetails.setResedentialAddressLine3(
				(jsonResidentialAddr.get("line3") != null) ? String.valueOf(jsonResidentialAddr.get("line3")) : null);
		custDetails.setResedentialAddressPinCode(
				(jsonResidentialAddr.get("pinCode") != null) ? String.valueOf(jsonResidentialAddr.get("pinCode"))
						: null);

		// set corresponding address
		JSONObject jsonCorrsAddr = new JSONObject(customerLegal.getCorrespondingAddress());
		custDetails.setCorrespondingAddressLine1(
				(jsonCorrsAddr.get("line1") != null) ? String.valueOf(jsonCorrsAddr.get("line1")) : null);
		custDetails.setCorrespondingAddressLine2(
				(jsonCorrsAddr.get("line2") != null) ? String.valueOf(jsonCorrsAddr.get("line2")) : null);
		custDetails.setCorrespondingAddressLine3(
				(jsonCorrsAddr.get("line3") != null) ? String.valueOf(jsonCorrsAddr.get("line3")) : null);
		custDetails.setCorrespondingAddressPinCode(
				(jsonCorrsAddr.get("pinCode") != null) ? String.valueOf(jsonCorrsAddr.get("pinCode")) : null);

		// set batch no
		custDetails.setBatchNo(
				(customerLegal.getCkycDataCol1() != null) ? String.valueOf(customerLegal.getCkycDataCol1()) : null);
		// set linked customer
		custDetails.setLinkedCustomer(
				(customerLegal.getLinkedCustomer() != null) ? String.valueOf(customerLegal.getLinkedCustomer()) : null);
		// set mobile number
		JSONObject jsonContactDetails = new JSONObject(customerLegal.getCustomerContactInfo());
		custDetails.setMobileNo(
				String.valueOf((jsonContactDetails.has("mobileNo2") ? jsonContactDetails.get("mobileNo2") : "N/A")));

		// set last updated on and by
		custDetails.setLastUpdatedBy(
				(customerLegal.getLastUpdateBy() != null) ? String.valueOf(customerLegal.getLastUpdateBy()) : null);
		custDetails.setLastUpdatedOn(
				(customerLegal.getLastUpdateTime() != null) ? String.valueOf(customerLegal.getLastUpdateTime()) : null);

		// set dates
		custDetails.setAmmendDate(
				(customerLegal.getAmendDt() != null) ? String.valueOf(customerLegal.getAmendDt()) : null);
		custDetails.setCreateDate(
				(customerLegal.getCreateDt() != null) ? String.valueOf(customerLegal.getCreateDt()) : null);
		custDetails.setResponseOneTime(
				(customerLegal.getResponseOneTime() != null) ? String.valueOf(customerLegal.getResponseOneTime())
						: null);
		custDetails.setPeriodicResponse((customerLegal.getPeriodicResponseUploadDate() != null)
				? String.valueOf(customerLegal.getPeriodicResponseUploadDate())
				: null);

		custDetails
				.setBranch((customerLegal.getBranchId() != null) ? String.valueOf(customerLegal.getBranchId()) : null);
		custDetails.setCustomerType(customerType);

		// in case(future) any new detail added to the response set it from here onwards
		// for legal

		return custDetails;
	}

}