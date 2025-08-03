package com.kyc.serviceimpl;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.kyc.BankRepository.AttachmentDetailRepository;
import com.kyc.BankRepository.AttachmentMinorCustRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.BankRepository.LoggingUserActionRepository;
import com.kyc.BankRepository.ResidencyStatusMappingRepo;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.AttachmentDetails;
import com.kyc.Bankentity.AttachmentMinorCust;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.Bankentity.LoggingUserAction;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerContactInfo;
import com.kyc.model.CKYC_CustomerCorrespondingAddress;
import com.kyc.model.CKYC_CustomerDetails;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.CKYC_CustomerResidentialAddress;
import com.kyc.model.CKYC_VerifierDetails;
import com.kyc.model.CurrentAddress;
import com.kyc.model.DeleteCif;
import com.kyc.model.DeleteCustomerRequest;
import com.kyc.model.FormUpload;
import com.kyc.model.GuardianDetails;
import com.kyc.model.PendingFormRequest;
import com.kyc.model.PendingFormResponse;
import com.kyc.model.PendingRecordCount;
import com.kyc.model.PendingRecordsRequest;
import com.kyc.model.PendingRecordsResponse;
import com.kyc.model.ResidencyStatusMapping;
import com.kyc.service.PendingRecords;
import com.kyc.utility.ageCalculator;
import com.kyc.utility.jsonExtractor;

@Service
public class PendingRecordsServiceImpl implements PendingRecords {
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
	private Ckyc_customer_legal_Repository repo1;
	@Autowired
	private ageCalculator agecal;
	@Autowired
	private AttachmentDetailRepository attachment;
	@Autowired
	private AttachmentMinorCustRepository guardianAttachments;
	@Autowired
	private MappingService mappingService;
	@Autowired
	private ResidencyStatusMappingRepo residencyStatusMappingRepo;
	// @Autowired
	// private BankMasterRepository bankrepository;
	@Autowired
	private jsonExtractor jsonExtract;
	@Autowired
	private LoggingUserActionRepository loggingRepo;

	@Override

	public ResponseBean getpendingRecords(PendingRecordsRequest request) {
		ResponseBean response = new ResponseBean();

		// Validate the token here

		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());

			UserMaster user = userRepo.findbyUserName(userid);

			int recordType = 1;
			CKYC_Customer ckyc1 = new CKYC_Customer();
			ckyc1.setRecordType(recordType);
			// try {
			// ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			// }
			// catch(NumberFormatException ex) {
			// ckyc1.setBranchId(request.getStart());
			// }

			// Check the conditions based on request values
			if (request.getSearchId().equals("") && request.getType().equals("1")) {
				System.out.println("1st block executed: Search ID is empty and Type is 1");
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if (request.getSearchId() != null && !request.getSearchId().equals("")
					&& request.getType().equals("2")) {
				System.out.println("2nd block executed: Search ID is not empty and Type is 2");
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else if (request.getType().equals("") || request.getType() == null) {
				System.out.println("3rd block executed: Type is null or empty");
				response.setMessage("invalid option selected");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			} else {
				System.out.println("Else block executed: Proceeding to get customer data");
				// Call the method to fetch pending records
				PendingRecordCount pendingresponse = getCustomers(user, request, ckyc1);

				// Check the result of getCustomers
				if (pendingresponse == null) {
					System.out.println("No pending records found");
					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					if (pendingresponse.getData().size() == 0) {
						System.out.println("Pending records returned, but no data found");
						response.setMessage("No Data Found");
						response.setErrorCode(errorcode.ERRORCODE);
					} else {
						System.out.println("Pending records found: " + pendingresponse.getData().size() + " records");
						response.setResponse(pendingresponse);
					}
				}
			}
		} else {
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	public PendingRecordCount getCustomers(UserMaster user, PendingRecordsRequest request, CKYC_Customer ckyc1) {
		List<CKYC_Customer> ckyc = null;
		int[] statusArray = { 1, 2 };
		Gson toJSON = new Gson();
		LocalDate date = null;
		LocalDateTime startDate = null;
		LocalDate end = null;
		LocalDateTime endDate = null;
		Pageable pageable = null;

		System.out.println("Start Date ==> " + request.getStartDate());
		System.out.println("End Date ==> " + request.getEndDate());
		if ((request.getStartDate() != null && !request.getStartDate().equals(""))
				&& (request.getEndDate() != null && !request.getEndDate().equals(""))) {
			date = LocalDate.parse(request.getStartDate());
			System.out.println("date ==> " + date);
			startDate = date.atStartOfDay();
			System.out.println("startDate ==> " + startDate);

			end = LocalDate.parse(request.getEndDate());
			System.out.println("end ==> " + end);
			endDate = end.atTime(23, 59, 59);
			System.out.println("endDate ==> " + endDate);
			pageable = PageRequest.of(request.getStart(), request.getLength());
			System.out.println("pageable ==> " + pageable);
		}
		PendingRecordCount totalRecords = new PendingRecordCount();
		if (user.getRole() == 40 || user.getRole() == 50) {
			ckyc1.setBranchId(user.getBranch());
			// ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().equals("1")) {
				ckyc1.setCustomerId(Long.parseLong(request.getSearchId())); /// id
				ckyc = repo.findbycifBranch(ckyc1, statusArray);
				totalRecords.setTotalCount(1);
			} else if (request.getSearchId().equals("") && request.getAction().equals("all")
					&& request.getType().equals("2")) {
				ckyc = repo.findbydateall(ckyc1, statusArray, startDate, endDate);
				// ckyc=repo.findbydateall(ckyc1, statusArray, startDate,endDate,pageable);
				totalRecords.setTotalCount(repo.findBranchCountall(ckyc1, statusArray, startDate, endDate));
			} else if (request.getSearchId().equals("") && request.getAction().equals("amend")
					&& request.getType().equals("2")) {
				ckyc = repo.findbydateamend(ckyc1, statusArray, startDate, endDate, pageable);
				totalRecords.setTotalCount(repo.findBranchcountamend(ckyc1, statusArray, startDate, endDate));
			} else if (request.getSearchId().equals("") && request.getAction().equals("decline")
					&& request.getType().equals("2")) {
				ckyc = repo.findBranchCMdecline(ckyc1, statusArray, startDate, endDate);
				totalRecords.setTotalCount(repo.findBranchcountdecline(ckyc1, statusArray, startDate, endDate));
			}
		} else if (request.getSearchId() != null && !request.getSearchId().equals("")
				&& request.getType().equals("1")) {
			ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
			ckyc = repo.findbycif(ckyc1, statusArray);

			totalRecords.setTotalCount(1);
		} else if (request.getSearchId().equals("") && request.getAction().equals("all")
				&& request.getType().equals("2")) {
			System.out.println("===========all==================");
			// ckyc=repo.findbydateadminAll(ckyc1, statusArray);
			ckyc = repo.findbydateadminAll(ckyc1, statusArray, startDate, endDate, pageable);
			totalRecords.setTotalCount(repo.findBranchCountallAdmin(ckyc1, statusArray, startDate, endDate));
		} else if (request.getSearchId().equals("") && request.getAction().equals("amend")
				&& request.getType().equals("2")) {
			System.out.println("============ammend======================");
			ckyc = repo.findbydateadminAmend(ckyc1, statusArray, startDate, endDate, pageable);
			totalRecords.setTotalCount(repo.findcountAmendAdmin(ckyc1, statusArray, startDate, endDate));
		} else if (request.getSearchId().equals("") && request.getAction().equals("decline")
				&& request.getType().equals("2")) {
			ckyc = repo.findbydateadminDecline(ckyc1, statusArray, startDate, endDate, pageable);
			totalRecords.setTotalCount(repo.findcountDeclineAdmin(ckyc1, statusArray, startDate, endDate));
		}
		List<PendingRecordsResponse> pendingresponse = ckyc.stream().map(customer -> {
			PendingRecordsResponse response = new PendingRecordsResponse();
			System.out.println(customer.getId() + ">>>>");
			response.setRowId(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerId(customer.getCustomerId().toString());
			response.setCifCreationDate(customer.getCreateDate());
			response.setDeclinedReason(customer.getDeclineReason());
			System.out.println(customer.getFullName());
			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
					CKYC_CustomerFullName.class);
			response.setName(name.getFirstName() + " " + name.getMiddleName() + " " + name.getLastName());
			response.setUpdateOn(customer.getLastUpdateTime());
			try {
				UserMaster userentity = userRepo.findbyUserName(customer.getLastUpdateBy());
				response.setUpdatedBy(userentity.getFirstName()+" "+userentity.getLastName());
			} catch (NullPointerException ex) {
				response.setUpdatedBy("");
			}
			response.setUpdatedByMaker(customer.getUpdateByMaker());
			response.setError(customer.getErrorDetails());
			if (customer.getStatus() == 2) {
				response.setData("No issues");
			} else if ("01".equals(customer.getConstitutionType())) {
				response.setData("Need to review");
			}
			int age = agecal.agecalcluatefromjson(customer.getCustomerDetails());
			System.out.println("age : " + age + "  " + customer.getConstitutionType());
			if (age < 10) {
				// response.setImages("Required: Photograph, POI, POA, G Photograph,G POI");
				List<AttachmentMinorCust> guardianimages = guardianAttachments
						.getRelatedPersonDocuments(customer.getCustomerId().toString());
				List<AttachmentDetails> customerattachments = attachment
						.getAttachments(customer.getCustomerId().toString());
				if (customerattachments.size() == 0) {
					if (guardianimages.size() == 0) {
						response.setImages("Required: Photograph, POI, POA, G Photograph,G POI , G POA");
					} else {
						response.setImages("G Photograph,G POI, Required: Photograph, POI, POA");
					}
				} else {
					if (guardianimages.size() == 0) {
						int imageCount = customerattachments.size();
						int guarImageCount = guardianimages.size();
						StringBuilder attachmentDetails = new StringBuilder();

						for (int i = 0; i < imageCount; i++) {
							attachmentDetails.append(customerattachments.get(i).getAttachmentDetailsType());
							if (i < imageCount - 1) {
								attachmentDetails.append(" ,");
							}
						}
						attachmentDetails.append(" , Required:G Photograph,G I&AProof");

						String result = attachmentDetails.toString();
						response.setImages(result);

					} else {

						int imageCount = customerattachments.size();
						int guarImageCount = guardianimages.size();
						StringBuilder attachmentDetails = new StringBuilder();

						for (int i = 0; i < imageCount; i++) {
							attachmentDetails.append(customerattachments.get(i).getAttachmentDetailsType());
							if (i < imageCount - 1) {
								attachmentDetails.append(" ,");
							}
						}

						for (int i = 0; i < guarImageCount; i++) {
							attachmentDetails.append("G " + guardianimages.get(i).getAttachmentDetailsType());
							if (i < imageCount - 1) {
								attachmentDetails.append(" ,");
							}
						}

						String result = attachmentDetails.toString();
						response.setImages(result);

					}
				}

			} else {
				List<AttachmentDetails> customerattachments = attachment
						.getAttachments(customer.getCustomerId().toString());
				if (customerattachments.size() == 0) {
					response.setImages("Required: Photograph, POI, POA");
				} else {

					int imageCount = customerattachments.size();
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

		totalRecords.setData(pendingresponse);
		return totalRecords;
	}

	@Override
	public ResponseBean getpendingform(PendingFormRequest request) {
		ResponseBean response = new ResponseBean();
		Gson toJSON = new Gson();

		if (tokenvalidation.validateToken(request.getToken())) {
			String[] locales = Locale.getISOCountries();
			Map<String, String> countryMap = new LinkedHashMap();
			for (String countryCode : locales) {
				Locale obj = new Locale("", countryCode);
				countryMap.put(obj.getCountry(), obj.getDisplayCountry());
			}
			try {

				CKYC_Customer ckyc = repo.findbycifNumber(request.getCustomerId(), request.getRowId());
				System.out.println(ckyc.getFullName());
				CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(ckyc.getFullName(),
						CKYC_CustomerFullName.class);
				CKYC_CustomerDetails custDetails = (CKYC_CustomerDetails) toJSON.fromJson(ckyc.getCustomerDetails(),
						CKYC_CustomerDetails.class);
				CKYC_CustomerResidentialAddress custResdetails = (CKYC_CustomerResidentialAddress) toJSON
						.fromJson(ckyc.getResidentialAddress(), CKYC_CustomerResidentialAddress.class);
				CKYC_CustomerCorrespondingAddress custCorrAdd = (CKYC_CustomerCorrespondingAddress) toJSON
						.fromJson(ckyc.getCorrespondingAddress(), CKYC_CustomerCorrespondingAddress.class);
				CKYC_CustomerContactInfo custContactInfo = (CKYC_CustomerContactInfo) toJSON
						.fromJson(ckyc.getCustomerContactInfo(), CKYC_CustomerContactInfo.class);
				CKYC_VerifierDetails kycVerifierDetails = (CKYC_VerifierDetails) toJSON
						.fromJson(ckyc.getKycVerifierDetails(), CKYC_VerifierDetails.class);
				GuardianDetails guardian = (GuardianDetails) toJSON.fromJson(ckyc.getGuardianDetails(),
						GuardianDetails.class);
				CKYC_CustomerResidentialAddress relatedPersonAddressDetailsAll = guardian !=null ?  guardian.getResidentialAddress() : null;
				String relatedPersonAddressDetails = null;
				String residentailStatusGuardiaan = null;
				if (relatedPersonAddressDetailsAll == null) {
					relatedPersonAddressDetails = null;
				} else {
					relatedPersonAddressDetails = relatedPersonAddressDetailsAll.getResidencyStauts();
					if (relatedPersonAddressDetails == null) {
						residentailStatusGuardiaan = null;
					} else {
						if (relatedPersonAddressDetails.equals("1")) {
							relatedPersonAddressDetails = normalizeResidencyStatus(relatedPersonAddressDetails);
						}

						ResidencyStatusMapping residencyMappingGuardian = residencyStatusMappingRepo
								.getResidencyStatusMapping(relatedPersonAddressDetails);

						if (residencyMappingGuardian != null) {
							residentailStatusGuardiaan = residencyMappingGuardian.getCkycDescription();
						} else {
							residentailStatusGuardiaan = null;
						}
					}

				}

				String customertype = mappingService.getCustomerTypeMap().get(ckyc.getCustomerType());
				String gender = mappingService.getGender().get(custDetails.getGender());
				String residencystatus = custResdetails.getResidencyStauts();

				String residentailStatus = null;
				if (residencystatus == null) {
					residencystatus = null;
				} else {

					if (residencystatus.equals("1")) {
						residencystatus = normalizeResidencyStatus(residencystatus);
					}

					ResidencyStatusMapping residencyMapping = residencyStatusMappingRepo
							.getResidencyStatusMapping(residencystatus);

					if (residencyMapping != null) {
						residentailStatus = residencyMapping.getCkycDescription();
					} else {
						residentailStatus = null;
					}

				}

				String country = countryMap.get(custResdetails.getCountry());
				String poaType = mappingService.Getpoa().get(custResdetails.getAddressProofType());
				String dob = custDetails.getDob().toString();
				String corrCountry = countryMap.get(custCorrAdd.getCountry());
				String poaNumber = (custResdetails != null && custResdetails.getAddressProofNumber() != null)
						? custResdetails.getAddressProofNumber()
						: "";

				String idExpDate = "";
				try {
					idExpDate = custDetails.getIdentityProof().getExpiryDate().toString();
				} catch (NullPointerException ex) {
					idExpDate = "";
				}
				String corraddtype = "";
				if (custCorrAdd.getCorrespondingAddIsSameAs().equals("Y")) {
					corraddtype = mappingService.Getpoa().get(custResdetails.getAddressProofType());
				} else {
					corraddtype = mappingService.Getpoa().get(custCorrAdd.getAddressProofType());
				}

				int age = agecal.agecalcluatefromjson(ckyc.getCustomerDetails());
				System.out.println(age);
				if (age < 10) {

					String relatedGender = mappingService.getGender().get(guardian != null ? guardian.getGender() : "");

					String relatedcountry = countryMap
							.get((guardian != null && guardian.getResidentialAddress() != null)
									? guardian.getResidentialAddress().getCountry()
									: "");

					String relatedPOAtype = mappingService.Getpoa()
							.get((guardian != null && guardian.getResidentialAddress() != null)
									? guardian.getResidentialAddress().getAddressProofType()
									: "");
					String guardianNationality = countryMap.get(guardian != null ? guardian.getNationality() : "");

					PendingFormResponse minorcustomer = getMinorConstructor(customertype, name, custDetails, guardian,
							kycVerifierDetails, custContactInfo, custCorrAdd, custResdetails, poaNumber, corrCountry,
							dob, country, poaType, gender, age, idExpDate, corraddtype, relatedGender, relatedcountry,
							relatedPOAtype, guardianNationality, residentailStatus, residentailStatusGuardiaan);

					response.setResponse(minorcustomer);
				} else {
					PendingFormResponse majorcustomer = getMajorConstructor(customertype, name, custDetails,
							kycVerifierDetails, custContactInfo, custCorrAdd, custResdetails, poaNumber, corrCountry,
							dob, country, poaType, gender, age, idExpDate, corraddtype, residentailStatus,
							residentailStatusGuardiaan);

					response.setResponse(majorcustomer);
				}

			} catch (NullPointerException ex) {
				ex.printStackTrace();

				response.setMessage("No Data Avaliable");
				response.setErrorCode(errorcode.ERRORCODE);
			} catch (Exception e) {
				e.printStackTrace();

			}
		}

		// if token is wrong
		else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}

		return response;
	}

	@Override
	public ResponseBean getpendingform1(PendingFormRequest request) {
		ResponseBean response = new ResponseBean();
		Gson toJSON = new Gson();

		if (tokenvalidation.validateToken(request.getToken())) {
			String[] locales = Locale.getISOCountries();
			Map<String, String> countryMap = new LinkedHashMap();
			for (String countryCode : locales) {
				Locale obj = new Locale("", countryCode);
				countryMap.put(obj.getCountry(), obj.getDisplayCountry());
			}
			try {

				CKYC_Customer_legal ckyc = repo1.findbycifNumberlegal(request.getCustomerId(), request.getRowId());
				System.out.println(ckyc.getCustomerDetails());
				CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(ckyc.getFullName(),
						CKYC_CustomerFullName.class);
				CKYC_CustomerDetails custDetails = (CKYC_CustomerDetails) toJSON.fromJson(ckyc.getCustomerDetails(),
						CKYC_CustomerDetails.class);
				CKYC_CustomerResidentialAddress custResdetails = (CKYC_CustomerResidentialAddress) toJSON
						.fromJson(ckyc.getResidentialAddress(), CKYC_CustomerResidentialAddress.class);
				CKYC_CustomerCorrespondingAddress custCorrAdd = (CKYC_CustomerCorrespondingAddress) toJSON
						.fromJson(ckyc.getCorrespondingAddress(), CKYC_CustomerCorrespondingAddress.class);
				CKYC_CustomerContactInfo custContactInfo = (CKYC_CustomerContactInfo) toJSON
						.fromJson(ckyc.getCustomerContactInfo(), CKYC_CustomerContactInfo.class);
				CKYC_VerifierDetails kycVerifierDetails = (CKYC_VerifierDetails) toJSON
						.fromJson(ckyc.getKycVerifierDetails(), CKYC_VerifierDetails.class);
				GuardianDetails guardian = (GuardianDetails) toJSON.fromJson(ckyc.getGuardianDetails(),
						GuardianDetails.class);
				CKYC_CustomerResidentialAddress relatedPersonAddressDetailsAll = guardian.getResidentialAddress();
				String relatedPersonAddressDetails = relatedPersonAddressDetailsAll.getResidencyStauts();

				if (relatedPersonAddressDetails.equals("1")) {
					relatedPersonAddressDetails = normalizeResidencyStatus(relatedPersonAddressDetails);
				}

				ResidencyStatusMapping residencyMappingGuardian = residencyStatusMappingRepo
						.getResidencyStatusMapping(relatedPersonAddressDetails);
				String residentailStatusGuardiaan = null;
				if (residencyMappingGuardian != null) {
					residentailStatusGuardiaan = residencyMappingGuardian.getCkycDescription();
				} else {
					residentailStatusGuardiaan = null;
				}

				String residencystatus = custResdetails.getResidencyStauts();
				if (residencystatus.equals("1")) {
					residencystatus = normalizeResidencyStatus(residencystatus);
				}

				ResidencyStatusMapping residencyMapping = residencyStatusMappingRepo
						.getResidencyStatusMapping(residencystatus);
				String residentailStatus = null;
				if (residencyMapping != null) {
					residentailStatus = residencyMapping.getCkycDescription();
				} else {
					residentailStatus = null;
				}
				// String residentailStatus = residencyMapping.getCkycDescription();
				String customertype = mappingService.getCustomerTypeMap().get(ckyc.getCustomerType());
				String gender = mappingService.getGender().get(custDetails.getGender());
				String country = countryMap.get(custResdetails.getCountry());
				String poaType = mappingService.Getpoa().get(custResdetails.getAddressProofType());
				String dob = "";
				if (custDetails.getDob() != null) {
					dob = custDetails.getDob().toString();
				}
				String corrCountry = "";
				if (custCorrAdd.getCountry() != null) {
					corrCountry = countryMap.get(custCorrAdd.getCountry());
				}
				String poaNumber = custResdetails.getAddressProofNumber();

				String idExpDate = "";
				try {
					idExpDate = custDetails.getIdentityProof().getExpiryDate().toString();
				} catch (NullPointerException ex) {
					idExpDate = "";
				}
				String corraddtype = "";
				if (custCorrAdd.getCorrespondingAddIsSameAs().equals("Y")) {
					corraddtype = mappingService.Getpoa().get(custResdetails.getAddressProofType());
				} else {
					corraddtype = mappingService.Getpoa().get(custCorrAdd.getAddressProofType());
				}

				int age = agecal.agecalcluatefromjson(ckyc.getCustomerDetails());
				System.out.println(age);
				if (age < 10) {

					String relatedGender = mappingService.getGender().get(guardian != null ? guardian.getGender() : "");
					String relatedcountry = countryMap
							.get((guardian != null && guardian.getResidentialAddress() != null)
									? guardian.getResidentialAddress().getCountry()
									: "");

					String relatedPOAtype = mappingService.Getpoa()
							.get((guardian != null && guardian.getResidentialAddress() != null)
									? guardian.getResidentialAddress().getAddressProofType()
									: "");

					String guardianNationality = countryMap.get(guardian != null ? guardian.getNationality() : "");

					String poaType2 = "";
					if (poaType != null) {
						poaType2 = poaType;
					} else {
						poaType2 = null;
					}

					PendingFormResponse minorcustomer = getMinorConstructor(customertype, name, custDetails, guardian,
							kycVerifierDetails, custContactInfo, custCorrAdd, custResdetails, poaNumber, corrCountry,
							dob, country, poaType2, gender, age, idExpDate, corraddtype, relatedGender, relatedcountry,
							relatedPOAtype, guardianNationality, residentailStatus, residentailStatusGuardiaan);

					response.setResponse(minorcustomer);
				} else {
					PendingFormResponse majorcustomer = getMajorConstructor(customertype, name, custDetails,
							kycVerifierDetails, custContactInfo, custCorrAdd, custResdetails, poaNumber, corrCountry,
							dob, country, poaType, gender, age, idExpDate, corraddtype, residentailStatus,
							residentailStatusGuardiaan);

					response.setResponse(majorcustomer);
				}

			} catch (NullPointerException ex) {
				ex.printStackTrace();

				response.setMessage("No Data Avaliable");
				response.setErrorCode(errorcode.ERRORCODE);
			} catch (Exception e) {
				e.printStackTrace();

			}
		}

		// if token is wrong
		else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.ERRORCODE);
		}

		return response;
	}

	public PendingFormResponse getMajorConstructor(String customertype, CKYC_CustomerFullName name,
			CKYC_CustomerDetails custDetails, CKYC_VerifierDetails kycVerifierDetails,
			CKYC_CustomerContactInfo custContactInfo, CKYC_CustomerCorrespondingAddress custCorrAdd,
			CKYC_CustomerResidentialAddress custResdetails, String poaNumber, String corrCountry, String dob,
			String country, String poaType, String gender, int age, String idExpDate, String corraddtype,
			String residentailStatus, String residentailStatusGuardiaan) {
		String poiType = mappingService.Getpoi().get(custDetails.getIdentityProof().getType());
		String poinumber = custDetails.getIdentityProof().getNumber();
		System.out.println(custDetails.getIdentityProof().getType() + ">>>>>");
		if (custDetails.getIdentityProof().getType().equals("E") && (poinumber.matches("[0-9]+"))) {
			poinumber = getMaskedAadhar(custDetails.getIdentityProof().getNumber());
		}
		System.out.println(poinumber + ">>>>>");
		System.out.println(poaNumber);
		if (poaType.contains("UID") && (poaNumber.matches("[0-9]+"))) {
			System.out.println(poaNumber);
			poaNumber = getMaskedAadhar(poaNumber);
		}

		PendingFormResponse majorcustomer = new PendingFormResponse(customertype, name.getPrefix(), name.getFirstName(),
				name.getMiddleName(), name.getLastName(), "", "", "", "",
				custDetails.getFather_spouse().getRelation() != null ? custDetails.getFather_spouse().getRelation()
						: "",
				custDetails.getFather_spouse().getPrefix(), custDetails.getFather_spouse().getFirstName(),
				custDetails.getFather_spouse().getLastName(), custDetails.getFather_spouse().getMiddleName(),
				custDetails.getMother().getPrefix(), custDetails.getMother().getFirstName(),
				custDetails.getMother().getMiddleName(), custDetails.getMother().getLastName(), gender,
				custDetails.getPanNumber_form60(), dob, custResdetails.getLine1(), custResdetails.getLine2(),
				custResdetails.getLine3(), custResdetails.getCityTownVillage(), country, custResdetails.getPinCode(),
				poaType, poaNumber, custCorrAdd.getCorrespondingAddIsSameAs(), custCorrAdd.getLine1(),
				custCorrAdd.getLine2(), custCorrAdd.getLine3(), custCorrAdd.getCity_town_village(), corrCountry,
				custCorrAdd.getPinCode(), corraddtype, custCorrAdd.getAddressProofNumber(),
				custContactInfo.getHomePhoneNo(), custContactInfo.getOfficePhoneNo(),
				custContactInfo.getMobileIsdCode(), custContactInfo.getMobileNo(), custContactInfo.getFaxNo(),
				custContactInfo.getEmail(), custContactInfo.getRemarks(),
				custDetails.getOtherDetails().getDateOfDeclaration().toString(),
				custDetails.getOtherDetails().getPlaceOfDeclaration(),
				kycVerifierDetails.getkYC_Verification_Date().toString(), kycVerifierDetails.getkYC_Verifier_Name(),
				kycVerifierDetails.getkYC_Verifier_Designation(), kycVerifierDetails.getkYC_Verification_Branch(),
				kycVerifierDetails.getkYC_Verification_EMP_code(), poiType, poinumber, idExpDate,
				custDetails.getIdentityProof().getIsIdentityProofSubmitted(), custDetails.getIdentityProof().getType(),
				age, residentailStatus, residentailStatusGuardiaan);
		return majorcustomer;

	}

	public String getMaskedAadhar(String aadhaarNumber) {

		if (aadhaarNumber == null || aadhaarNumber.length() < 4) {
			aadhaarNumber = "";
		}
		int visibleDigits = 4;
		String maskedSection = "*".repeat(aadhaarNumber.length() - visibleDigits);
		String visibleSection = aadhaarNumber.substring(aadhaarNumber.length() - visibleDigits);
		aadhaarNumber = maskedSection + visibleSection;
		return aadhaarNumber;
	}

	public ResponseBean formUpload(FormUpload request) {
		ResponseBean response = new ResponseBean();
		Gson toJSON = new Gson();

		if (tokenvalidation.validateToken(request.getToken())) {
			// String bankcode = jwt.extractBankCode(request.getToken());
			// SchemaContextHolder.setSchemaType(bankcode);

			String userid = jwt.extractuserId(request.getToken());

			String[] locales = Locale.getISOCountries();
			Map<String, String> countryMap = new LinkedHashMap();
			for (String countryCode : locales) {
				Locale obj = new Locale("", countryCode);
				// countryMap.put(obj.getCountry(), obj.getDisplayCountry());
				countryMap.put(obj.getDisplayCountry(), obj.getCountry());
			}
			DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
			CKYC_CustomerFullName maidenName = new CKYC_CustomerFullName(request.getCustMaidenTitle(),
					request.getCustMaidenFirtstName(), request.getCustMaidenMiddleName(),
					request.getCustMaidenLastName());
			CKYC_CustomerResidentialAddress residentialAddress = new CKYC_CustomerResidentialAddress(request.getCity());
			CKYC_CustomerCorrespondingAddress corrAddress = new CKYC_CustomerCorrespondingAddress(
					request.getCorecity());
			CKYC_CustomerContactInfo contactInfo = new CKYC_CustomerContactInfo(request.getHomePhone(),
					request.getOfficePhone(), request.getFaxno(), request.getRemarks());

			String identityProofExpiryDate = request.getIdentityProofExpiryDate();
			System.out.println(identityProofExpiryDate + "{}{}{}");
			Date identityProofExpiryDateObject = null;
			if (identityProofExpiryDate != null && !identityProofExpiryDate.equals("")) {
				try {
					identityProofExpiryDateObject = format.parse(identityProofExpiryDate);

				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			String identityProofExpiryDateStr = (identityProofExpiryDateObject != null)
					? identityProofExpiryDateObject.toString()
					: "";

			CKYC_CustomerFullName relatedPersonMaidenName = new CKYC_CustomerFullName(
					request.getRelatedPersonMaidenNamePrefix(), request.getRelatedPersonMaidenFirstName(),
					request.getRelatedPersonMaidenMiddleName(), request.getRelatedPersonMaidenLastName());
			CKYC_CustomerResidentialAddress relatedPersonResidentialAddress = new CKYC_CustomerResidentialAddress(
					request.getRelatedPersonAddressCityTownVillage());
			CurrentAddress relatedPerson_Current_Address = new CurrentAddress(
					request.getRelatedPersonCurrentAddressCityTownVillage());

			CKYC_Customer oldCustomer = repo.findbycifNumber(request.getCustomerId(),
					Integer.parseInt(request.getRowId()));

			Timestamp timestamp = new Timestamp((new Date()).getTime());
			String action = "";
			int i = 0;
			if (oldCustomer.getStatus() == 9) {
				int Status = 12;
				action = "failed data update";
				i = repo.updateCustomer(request.getCustomerId(), toJSON.toJson(maidenName), Status,
						jwt.extractuserId(request.getToken()), timestamp,
						jsonExtract.getCity(toJSON.toJson(residentialAddress)),
						jsonExtract.getCity(toJSON.toJson(corrAddress)),
						jsonExtract.gethomePhoneNo(toJSON.toJson(contactInfo)),
						jsonExtract.getofficePhoneNo(toJSON.toJson(contactInfo)),
						jsonExtract.getfaxNo(toJSON.toJson(contactInfo)),
						jsonExtract.getremarks(toJSON.toJson(contactInfo)), identityProofExpiryDateStr,
						request.getIdentityProofSubmitted(), request.getRelatedPersonKYCNumber(),
						toJSON.toJson(relatedPersonMaidenName),
						jsonExtract.getCity(toJSON.toJson(relatedPersonResidentialAddress)),
						countryMap.get(request.getRelatedPersonNationality()),
						jsonExtract.getCity(toJSON.toJson(relatedPerson_Current_Address)));
				response.setMessage("Data uploaded Succesfully");
			} else if (oldCustomer.getStatus() == 1) {
				try {
					int Status = 2;
					action = "new data update";
					i = repo.updateCustomer(request.getCustomerId(), toJSON.toJson(maidenName), Status,
							jwt.extractuserId(request.getToken()), timestamp,
							jsonExtract.getCity(toJSON.toJson(residentialAddress)),
							jsonExtract.getCity(toJSON.toJson(corrAddress)),
							jsonExtract.gethomePhoneNo(toJSON.toJson(contactInfo)),
							jsonExtract.getofficePhoneNo(toJSON.toJson(contactInfo)),
							jsonExtract.getfaxNo(toJSON.toJson(contactInfo)),
							jsonExtract.getremarks(toJSON.toJson(contactInfo))

							, identityProofExpiryDateStr, request.getIdentityProofSubmitted(),
							request.getRelatedPersonKYCNumber(), toJSON.toJson(relatedPersonMaidenName),
							jsonExtract.getCity(toJSON.toJson(relatedPersonResidentialAddress)),
							countryMap.get(request.getRelatedPersonNationality()),
							jsonExtract.getCity(toJSON.toJson(relatedPerson_Current_Address)));
					response.setMessage("Data uploaded Succesfully");
				} catch (Exception e) {
					e.printStackTrace();
				}

			}

			else if (oldCustomer.getStatus() == 2 || oldCustomer.getStatus() == 12) {
				response.setMessage("Customer data already updated");
			}

			else {
				action = "simultaneosus data update";
			}

			Timestamp actionTime = new Timestamp((new Date()).getTime());
			LoggingUserAction userAction = new LoggingUserAction(action, request.getCustomerId(),
					Integer.parseInt(request.getRowId()), userid, actionTime);
			loggingRepo.save(userAction);

			response.setErrorCode(errorcode.SUCCESSCODE);

		}

		else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.ERRORCODE);
		}
		return response;

	}

	@Override
	public ResponseBean sendToChecker(PendingFormRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {

			System.out.println(repo.setStatus(request.getCustomerId(), request.getRowId(), 3));

			response.setMessage("Customer sent to approval");
			response.setErrorCode(errorcode.SUCCESSCODE);
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.ERRORCODE);
		}
		return response;

	}

	@Override
	public ResponseBean deleteCustomer(DeleteCustomerRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			List<DeleteCif> customerList = request.getDeleteCif();
			String userid = jwt.extractuserId(request.getToken());
			String action = "Customer Deleted";
			for (DeleteCif delete : customerList) {
				System.out.println(repo.setStatus(delete.getCustomerId(), delete.getRowId(), 11));

				Timestamp timestamp = new Timestamp((new Date()).getTime());
				LoggingUserAction userAction = new LoggingUserAction(action, delete.getCustomerId(), delete.getRowId(),
						userid, timestamp);
				loggingRepo.save(userAction);
			}

			response.setMessage("Customer Deleted");
			response.setErrorCode(errorcode.SUCCESSCODE);
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.ERRORCODE);
		}
		return response;
	}

	public PendingFormResponse getMinorConstructor(String customertype, CKYC_CustomerFullName name,
			CKYC_CustomerDetails custDetails, GuardianDetails guardian, CKYC_VerifierDetails kycVerifierDetails,
			CKYC_CustomerContactInfo custContactInfo, CKYC_CustomerCorrespondingAddress custCorrAdd,
			CKYC_CustomerResidentialAddress custResdetails, String poaNumber, String corrCountry, String dob,
			String country, String poaType, String gender, int age, String idExpDate, String corraddtype,
			String relatedGender, String relatedcountry, String relatedPOAtype, String guardianNationality,
			String residentailStatus, String residentailStatusGuardiaan) {
		String poiType = mappingService.Getpoi() != null && custDetails.getIdentityProof() != null
				? mappingService.Getpoi().get(custDetails.getIdentityProof().getType())
				: "";
		String poinumber = custDetails.getIdentityProof() != null ? custDetails.getIdentityProof().getNumber() : "";
		// Ensure poiType is not null before checking conditions
		if (poiType != null && poiType.contains("UID") && poinumber.matches("[0-9]+")) {
			poinumber = getMaskedAadhar(custDetails.getIdentityProof().getNumber());
		}

		// Ensure poaType is not null before checking conditions
		if (poaType != null && poaType.contains("UID") && poaNumber.matches("[0-9]+")) {
			System.out.println(poaNumber);
			poaNumber = getMaskedAadhar(poaNumber);
		}

		// Ensure mappingService and guardian identity proof are not null before
		// accessing Getpoi()
		String gPoiType = (mappingService.Getpoi() != null && guardian.getIdentityProof() != null)
				? mappingService.Getpoi().get(guardian.getIdentityProof().getType())
				: "";

		String gPoiNumber = (guardian.getIdentityProof() != null) ? guardian.getIdentityProof().getNumber() : "";

		System.out.println(gPoiType + "    " + gPoiNumber);

		// Ensure gPoiType is not null before calling .contains()
		if (gPoiType != null && gPoiType.contains("UID") && gPoiNumber.matches("[0-9]+")) {
			gPoiNumber = getMaskedAadhar(gPoiNumber);
		}

		PendingFormResponse minorcustomer = new PendingFormResponse(customertype, name != null ? name.getPrefix() : "",
				name != null ? name.getFirstName() : "", name != null ? name.getMiddleName() : "",
				name != null ? name.getLastName() : "", "", "", "", "",
				custDetails.getFather_spouse() != null ? custDetails.getFather_spouse().getRelation() : "",
				custDetails.getFather_spouse() != null ? custDetails.getFather_spouse().getPrefix() : "",
				custDetails.getFather_spouse() != null ? custDetails.getFather_spouse().getFirstName() : "",
				custDetails.getFather_spouse() != null ? custDetails.getFather_spouse().getLastName() : "",
				custDetails.getFather_spouse() != null ? custDetails.getFather_spouse().getMiddleName() : "",
				custDetails.getMother() != null ? custDetails.getMother().getPrefix() : "",
				custDetails.getMother() != null ? custDetails.getMother().getFirstName() : "",
				custDetails.getMother() != null ? custDetails.getMother().getMiddleName() : "",
				custDetails.getMother() != null ? custDetails.getMother().getLastName() : "", gender,
				custDetails.getPanNumber_form60() != null ? custDetails.getPanNumber_form60() : "", dob,
				custResdetails != null ? custResdetails.getLine1() : "",
				custResdetails != null ? custResdetails.getLine2() : "",
				custResdetails != null ? custResdetails.getLine3() : "",
				custResdetails != null ? custResdetails.getCityTownVillage() : "", country,
				custResdetails != null ? custResdetails.getPinCode() : "", poaType, poaNumber,
				custCorrAdd != null ? custCorrAdd.getCorrespondingAddIsSameAs() : "",
				custCorrAdd != null ? custCorrAdd.getLine1() : "", custCorrAdd != null ? custCorrAdd.getLine2() : "",
				custCorrAdd != null ? custCorrAdd.getLine3() : "",
				custCorrAdd != null ? custCorrAdd.getCity_town_village() : "", corrCountry,
				custCorrAdd != null ? custCorrAdd.getPinCode() : "", corraddtype,
				custCorrAdd != null ? custCorrAdd.getAddressProofNumber() : "",
				custContactInfo != null ? custContactInfo.getHomePhoneNo() : "",
				custContactInfo != null ? custContactInfo.getOfficePhoneNo() : "",
				custContactInfo != null ? custContactInfo.getMobileIsdCode() : "",
				custContactInfo != null ? custContactInfo.getMobileNo() : "",
				custContactInfo != null ? custContactInfo.getFaxNo() : "",
				custContactInfo != null ? custContactInfo.getEmail() : "",
				custContactInfo != null ? custContactInfo.getRemarks() : "",
				custDetails.getOtherDetails() != null && custDetails.getOtherDetails().getDateOfDeclaration() != null
						? custDetails.getOtherDetails().getDateOfDeclaration().toString()
						: "",
				custDetails.getOtherDetails() != null ? custDetails.getOtherDetails().getPlaceOfDeclaration() : "",
				kycVerifierDetails != null && kycVerifierDetails.getkYC_Verification_Date() != null
						? kycVerifierDetails.getkYC_Verification_Date().toString()
						: "",
				kycVerifierDetails != null ? kycVerifierDetails.getkYC_Verifier_Name() : "",
				kycVerifierDetails != null ? kycVerifierDetails.getkYC_Verifier_Designation() : "",
				kycVerifierDetails != null ? kycVerifierDetails.getkYC_Verification_Branch() : "",
				kycVerifierDetails != null ? kycVerifierDetails.getkYC_Verification_EMP_code() : "",
				// mappingService.Getpoi() != null && custDetails.getIdentityProof() != null ?
				// mappingService.Getpoi().get(custDetails.getIdentityProof().getType()) : "",
				poiType,
				// custDetails.getIdentityProof() != null ?
				// custDetails.getIdentityProof().getNumber() : "",
				poinumber, idExpDate,
				custDetails.getIdentityProof() != null ? custDetails.getIdentityProof().getIsIdentityProofSubmitted()
						: "",
				custDetails.getIdentityProof() != null ? custDetails.getIdentityProof().getType() : "", age,
				guardian != null ? guardian.getGuardianRelation() : "",
				guardian != null ? guardian.getCkycNumber() : "",
				guardian.getGuardianFullName() != null ? guardian.getGuardianFullName().getPrefix() : "",
				guardian.getGuardianFullName() != null ? guardian.getGuardianFullName().getFirstName() : "",
				guardian.getGuardianFullName() != null ? guardian.getGuardianFullName().getMiddleName() : "",
				guardian.getGuardianFullName() != null ? guardian.getGuardianFullName().getLastName() : "",
				guardian.getMaiden_name() != null ? guardian.getMaiden_name().getPrefix() : "",
				guardian.getMaiden_name() != null ? guardian.getMaiden_name().getFirstName() : "",
				guardian.getMaiden_name() != null ? guardian.getMaiden_name().getMiddleName() : "",
				guardian.getMaiden_name() != null ? guardian.getMaiden_name().getLastName() : "",
				guardian.getGuardianFatherSpouse() != null ? guardian.getGuardianFatherSpouse().getRelation() : "",
				guardian.getGuardianFatherSpouse() != null ? guardian.getGuardianFatherSpouse().getPrefix() : "",
				guardian.getGuardianFatherSpouse() != null ? guardian.getGuardianFatherSpouse().getFirstName() : "",
				guardian.getGuardianFatherSpouse() != null ? guardian.getGuardianFatherSpouse().getMiddleName() : "",
				guardian.getGuardianFatherSpouse() != null ? guardian.getGuardianFatherSpouse().getLastName() : "",
				guardian.getMother_name() != null ? guardian.getMother_name().getPrefix() : "",
				guardian.getMother_name() != null ? guardian.getMother_name().getFirstName() : "",
				guardian.getMother_name() != null ? guardian.getMother_name().getMiddleName() : "",
				guardian.getMother_name() != null ? guardian.getMother_name().getLastName() : "", relatedGender,
				guardian.getDob() != null ? guardian.getDob().toString() : "",
				guardian.getResidentialAddress() != null ? guardian.getResidentialAddress().getLine1() : "",
				guardian.getResidentialAddress() != null ? guardian.getResidentialAddress().getLine2() : "",
				guardian.getResidentialAddress() != null ? guardian.getResidentialAddress().getLine3() : "",
				guardian.getResidentialAddress() != null ? guardian.getResidentialAddress().getCityTownVillage() : "",
				relatedcountry,
				guardian.getResidentialAddress() != null ? guardian.getResidentialAddress().getPinCode() : "",
				relatedPOAtype, guardianNationality,

				// mappingService.Getpoi() != null && guardian.getIdentityProof() != null ?
				// mappingService.Getpoi().get(guardian.getIdentityProof().getType()) : "",
				// guardian.getIdentityProof() != null ? guardian.getIdentityProof().getNumber()
				// : "",
				gPoiType, gPoiNumber,

				guardian.getOtherDetails() != null && guardian.getOtherDetails().getDateOfDeclaration() != null
						? guardian.getOtherDetails().getDateOfDeclaration().toString()
						: "",
				guardian.getOtherDetails() != null ? guardian.getOtherDetails().getPlaceOfDeclaration() : "",
				guardian.getGuardianKYCVerifier() != null
						&& guardian.getGuardianKYCVerifier().getkYC_Verification_Date() != null
								? guardian.getGuardianKYCVerifier().getkYC_Verification_Date().toString()
								: "",
				guardian.getGuardianKYCVerifier() != null ? guardian.getGuardianKYCVerifier().getkYC_Verifier_Name()
						: "",
				guardian.getGuardianKYCVerifier() != null
						? guardian.getGuardianKYCVerifier().getkYC_Verifier_Designation()
						: "",
				guardian.getGuardianKYCVerifier() != null
						? guardian.getGuardianKYCVerifier().getkYC_Verification_Branch()
						: "",
				guardian.getGuardianKYCVerifier() != null
						? guardian.getGuardianKYCVerifier().getkYC_Verification_EMP_code()
						: "",
				guardian.getOrganisationName(), guardian.getOrganisationCode(),
				guardian.getCurrentAddress() != null
						? guardian.getCurrentAddress()
								.getFlag_indicating_if_Proof_of_Identity_and_Address_is_same_as_current_Address()
						: "",
				guardian.getCurrentAddress() != null ? guardian.getCurrentAddress().getLine1() : "",
				guardian.getCurrentAddress() != null ? guardian.getCurrentAddress().getLine2() : "",
				guardian.getCurrentAddress() != null ? guardian.getCurrentAddress().getLine3() : "",
				guardian.getCurrentAddress() != null ? guardian.getCurrentAddress().getCity_town_village() : "",
				guardian.getCurrentAddress() != null ? guardian.getCurrentAddress().getPinCode() : "", "", "", "", "",
				"", "", "", "", "", "", "", residentailStatus, residentailStatusGuardiaan);

		return minorcustomer;
	}

	public String normalizeResidencyStatus(String status) {
		if ("1".equals(status)) {
			return "01";
		}
		return status;
	}

}