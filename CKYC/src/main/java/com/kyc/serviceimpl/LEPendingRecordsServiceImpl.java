package com.kyc.serviceimpl;
import java.sql.Timestamp;
import java.text.DateFormat;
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
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;
import com.google.gson.Gson;
import com.kyc.BankRepository.AttachmentDetailLegalRepository;
import com.kyc.BankRepository.CkycPoaMappingLegalRepo;
import com.kyc.BankRepository.CkycPoiMappingLegalRepo;
import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.BankRepository.ConstitutionMappingIndRepo;
import com.kyc.BankRepository.ConstitutionTypeMappingRepo;
import com.kyc.BankRepository.LoggingUserActionRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.Bankentity.ConstitutionMapping;
import com.kyc.Bankentity.ConstitutionMappingLegal;
import com.kyc.Bankentity.LoggingUserAction;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.AttachmentDetailsLegal;
import com.kyc.model.CKYCDataResponse;
import com.kyc.model.CKYC_CustomerFullName;
import com.kyc.model.CKYC_VerifierDetailslegal;
import com.kyc.model.DeleteCif;
import com.kyc.model.DeleteCustomerRequest;
import com.kyc.model.FormUploadLegal;
import com.kyc.model.LegalCustomerDetails;
import com.kyc.model.LegalEntityName;
import com.kyc.model.LegalPendingResponse;
import com.kyc.model.PendingFormRequest;
import com.kyc.model.PendingRecordCount;
import com.kyc.model.PendingRecordsRequest;
import com.kyc.model.PendingRecordsResponse;
import com.kyc.model.ReleatedResponse;
import com.kyc.model.legalCustomerResidentialAddress;
import com.kyc.service.LEPendingRecords;
@Service
public class LEPendingRecordsServiceImpl implements LEPendingRecords {
	@Autowired
	private jwtutil jwt;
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
	private CkycPoaMappingLegalRepo repo2;
	@Autowired
	private CkycPoiMappingLegalRepo repo3;
	@Autowired
	private ConstitutionTypeMappingRepo repo1;
	@Autowired
	private ConstitutionMappingIndRepo constIn;
	@Autowired
	private LoggingUserActionRepository loggingRepo;


	@Override

	public ResponseBean getpendingRecords(PendingRecordsRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			UserMaster user = userRepo.findbyUserName(userid);
			int recordType = 1;
			String flag = request.getFlag();
			String legalType="M";
			if(flag.equals("Y")) {
				if(request.getPrimaryId().equals("") || request.getSearchId().equals("")) {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("PrimaryID and SearchId Cannot be empty");
					return response;	
				}
				legalType="R";

			}
			CKYC_Customer_legal ckyc1 = new CKYC_Customer_legal();
			ckyc1.setRecordType(recordType);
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
				PendingRecordCount pendingresponse = getCustomers(user, request, ckyc1,legalType,flag);

				// Check the result of getCustomers
				if (pendingresponse == null) {
					System.out.println("No pending records found");
					response.setMessage("No data available");
					response.setErrorCode(errorcode.ERRORCODE);
				}else {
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

	public PendingRecordCount getCustomers(UserMaster user, PendingRecordsRequest request, CKYC_Customer_legal ckyc1,String legalType,String flag) {
		PendingRecordCount res=new PendingRecordCount();
		ReleatedResponse relatedcust1 =null;
		List<CKYC_Customer_legal> ckyc = null;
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

			//ckyc1.setBranchId(Integer.parseInt(user.getBranch()));
			ckyc1.setBranchId(user.getBranch());
			if (request.getSearchId() != null && !request.getSearchId().equals("") && request.getType().trim().equals("1")) {
				ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
				System.out.println(ckyc1.getCustomerId()+" "+ ckyc1.getBranchId()+" "+ckyc1.getRecordType());
				ckyc = repo.findbycifBranch(ckyc1, statusArray,legalType);
				totalRecords.setTotalCount(1);
				if(flag.equals("Y")) {
					if(ckyc.isEmpty() || ckyc==null) {
						legalType="M";
						System.out.println(ckyc1.getBranchId()+" "+ ckyc1.getRecordType()+" "+ ckyc1.getLegalType());
						ckyc = repo.findbycifBranch(ckyc1, statusArray,legalType);
					}
					relatedcust1 = relatedcust1(request.getSearchId(),request.getPrimaryId());
					totalRecords.setRelatedRes(relatedcust1);
				}


			} 


			// else if (request.getSearchId() == null && request.getAction().equals("all") && request.getType().equals("2") && request.getStartDate() == null &&  request.getEndDate()== null)
			else if ((request.getSearchId()  == null || request.getSearchId().equals("") )&& 
					request.getAction().equals("all") && request.getType().equals("2") && 
					(request.getStartDate() == null || request.getStartDate().equals("")) &&  
					(request.getEndDate().equals("") || request.getEndDate()== null))
			{
				ckyc= repo.findByStatusAndBranchAndLegalType(ckyc1,statusArray,pageable,legalType);	
				totalRecords.setTotalCount(repo.countByStatusAndBranchAndLegalType(ckyc1,statusArray,legalType));               
			}	
			else if (request.getSearchId().equals("") && request.getAction().equals("all")
					&& request.getType().equals("2")) {
				ckyc = repo.findbydateall(ckyc1, statusArray, startDate, endDate, pageable,legalType);
				// ckyc=repo.findbydateall(ckyc1, statusArray, startDate,endDate,pageable);
				totalRecords.setTotalCount(repo.findBranchCountall(ckyc1, statusArray, startDate, endDate,legalType));
			} else if (request.getSearchId().equals("") && request.getAction().equals("amend")
					&& request.getType().equals("2")) {
				ckyc = repo.findbydateamend(ckyc1, statusArray, startDate, endDate, pageable);
				totalRecords.setTotalCount(repo.findBranchcountamend(ckyc1, statusArray, startDate, endDate));
			} else if (request.getSearchId().equals("") && request.getAction().equals("decline")
					&& request.getType().equals("2")) {
				ckyc = repo.findbydatedecline(ckyc1, statusArray, startDate, endDate, pageable);
				totalRecords.setTotalCount(repo.findBranchcountdecline(ckyc1, statusArray, startDate, endDate));
			}


		} 
		else if (request.getSearchId() != null && !request.getSearchId().equals("")
				&& request.getType().equals("1")) {
			ckyc1.setCustomerId(Long.parseLong(request.getSearchId()));
			//	@Query("select c from CKYC_Customer_legal c where c.status in :status and c.recordType = :#{#customer.recordType} and c.customerId =:#{#customer.customerId} and c.legalType= :legalType")
			System.out.println(statusArray+" "+ ckyc1.getRecordType()+" "+ legalType);

			ckyc = repo.findbycif(ckyc1, statusArray,legalType);
			totalRecords.setTotalCount(1);
			System.out.println("type 1: "+ ckyc);

			if(flag.equals("Y")) {

				if(ckyc.isEmpty() || ckyc==null) {
					System.out.println("Its Empty");
					legalType="M";
					ckyc = repo.findbycif(ckyc1, statusArray,legalType);
					System.out.println(ckyc);

				}
				relatedcust1 = relatedcust1(request.getSearchId(),request.getPrimaryId());
				totalRecords.setRelatedRes(relatedcust1);

				System.out.println(relatedcust1.getRowId()+" :: relatedcust1.getRowId()");
			}

		} 
		else if ((request.getSearchId()  == null || request.getSearchId().equals("") )&& 
				request.getAction().equals("all") && request.getType().equals("2") && 
				(request.getStartDate() == null || request.getStartDate().equals("")) &&  
				(request.getEndDate().equals("") || request.getEndDate()== null))
		{
			ckyc=repo.findbylegalstatus(ckyc1,statusArray,pageable);
			int status = repo.findStatus(ckyc1, statusArray);
			totalRecords.setTotalCount(status);
		}

		else if (request.getSearchId().equals("") && request.getAction().equals("all")
				&& request.getType().equals("2")) {
			System.out.println("===========all==================");
			// ckyc=repo.findbydateadminAll(ckyc1, statusArray);
			System.out.println(" ckyc 1 record type "+ ckyc1.getRecordType());
			System.out.println(" statusArray "+ statusArray[0]);
			System.out.println(" startDate "+ startDate);
			System.out.println(" endDate "+ endDate);
			ckyc = repo.findbydateadminAll(ckyc1, statusArray, startDate, endDate, pageable);
			System.out.println(" ckyc size "+ckyc.size());
			totalRecords.setTotalCount(repo.findBranchCountallAdmin(ckyc1, statusArray, startDate, endDate));
		} else if (request.getSearchId().equals("") && request.getAction().equals("amend")
				&& request.getType().equals("2")) {
			System.out.println("============ammend======================");
			ckyc = repo.findbydateadminAmend(ckyc1, statusArray, startDate, endDate, pageable);
			totalRecords.setTotalCount(repo.findcountAmendAdmin(ckyc1, statusArray, startDate, endDate));
		} else if (request.getSearchId().equals("") && request.getAction().equals("decline")
				&& request.getType().equals("2")) {
			//Integer recordType = ckyc1.getRecordType();
			ckyc = repo.findbydateadminDecline(ckyc1, statusArray, startDate, endDate, pageable);
			totalRecords.setTotalCount(repo.findcountDeclineAdmin(ckyc1, statusArray, startDate, endDate));
		}
		List<PendingRecordsResponse> pendingresponse = ckyc.stream().map(customer -> {
			PendingRecordsResponse response = new PendingRecordsResponse();
			//	System.out.println(customer.getId()+">>>>");
			response.setRowId(customer.getId());
			response.setBranch(customer.getBranchId());
			response.setCustomerId(customer.getCustomerId().toString());
			response.setCifCreationDate(customer.getCreateDt());
			response.setRelatedCustomers(customer.getLinkedCustomer());
			response.setDeclinedReason(customer.getDeclineReason());
			LegalEntityName legal=(LegalEntityName) toJSON.fromJson(customer.getFullName(),LegalEntityName.class);

			//		System.out.println(customer.getFullName());
			CKYC_CustomerFullName name = (CKYC_CustomerFullName) toJSON.fromJson(customer.getFullName(),
					CKYC_CustomerFullName.class);
			System.out.println("Name:: "+legal.getLegalentityname());
			System.out.println(legal.getLegalentityname()+" "+name.getFirstName()+" Legal and Name"); 
			//		String identityProofExpiryDateStr = (identityProofExpiryDateObject != null) ? identityProofExpiryDateObject.toString() : "";

			if(legal.getLegalentityname()!=null && !legal.getLegalentityname().isEmpty()) {
				response.setName(legal.getLegalentityname());
			}
			else if(name.getFirstName()!=null && !name.getFirstName().isEmpty()) {
				response.setName(name.getFirstName()+" "+name.getMiddleName()+" "+name.getLastName());

			}

			response.setUpdateOn(customer.getLastUpdateTime());
			try {
				System.out.println(customer.getLastUpdateBy());
				UserMaster userlast=userRepo.findByUserNameAndNotDeleted(customer.getUpdateByChecker());
				//	UserMaster userentity = userRepo.findbyUserName(customer.getLastUpdateBy());
				response.setUpdatedBy(userlast.getFirstName());
			} catch (NullPointerException ex) {
				response.setUpdatedBy("");
			}
			response.setUpdatedByMaker(customer.getUpdateByMaker());
			response.setError(customer.getErrorDetails());
			if (customer.getStatus() == 2) {
				response.setData("No issues");
			} else if ("01".equals(customer.getConstitutionType())) {
				response.setData("Need to review");
			}else {
				response.setData("Need to review");
			}
			System.out.println(customer.getCustomerId());
			List<AttachmentDetailsLegal> customerattachments = attachment
					.getAttachments(customer.getCustomerId().toString());
			if (customerattachments.size() == 0) {
				response.setImages("Required: Photograph, POI, POA");
			} else {
				int imageCount =customerattachments.size();
				StringBuilder attachmentDetails = new StringBuilder();

				for (int i = 0; i < imageCount; i++) {
					attachmentDetails.append(customerattachments.get(i).getAttachmentType());
					if (i < imageCount - 1) {
						attachmentDetails.append(" ,");
					}
				}

				String result = attachmentDetails.toString();
				response.setImages(result);
			}

			String relatedcust = customer.getLinkedCustomer();
			System.out.println(" Linkded customers : "+customer.getLinkedCustomer());
			String[] related_person_ids = relatedcust != null ? relatedcust.split(",") : new String[0];
			String relatedCust = "";
			String statusData = "Y";
			String attachmentDetailsFinal ="Y";
			List<String> statusList=new ArrayList<>();
			List<String> attachment1=new ArrayList<>();
			if (related_person_ids != null && related_person_ids.length <= 0) {
				for (String custId : related_person_ids) {
					System.out.println(custId+"----------- custId --------");
					int	status = repo.getRelatedCifStatus(custId.toString());


					System.out.println(custId+" :: "+status);
					if (status != 0 && !statusData.equals("N") && !attachmentDetailsFinal.equals("N")) {
						statusList.add(String.valueOf(status)); 
						statusData = statusList.contains("1") ? "N" : "Y"; 
					}

					if(!custId.isEmpty() &&  custId!=null) {


						if( !attachmentDetailsFinal.equals("N") && !statusData.equals("N")) {
							List<AttachmentDetailsLegal> attachmentsByCustomerId = attachment.findAttachmentsByCustomerId(custId);


							if(attachmentsByCustomerId!=null && !attachmentsByCustomerId.isEmpty() ) {
								attachment1.add("N"); 
							} else {
								attachment1.add("Y"); 
							}
							attachmentDetailsFinal = attachment1.contains("N") ? "N" : "Y"; 

						}
					}



					System.out.println("check");
					// Add a comma separator if relatedCust is not empty
					if (!relatedCust.isEmpty()) {
						relatedCust += ", ";
					}

					// Append the customer ID with appropriate HTML formatting
					if (status == 3) {
						relatedCust += custId ;
					} else {
						relatedCust += custId;
					}
				}
				System.out.println(statusList+" "+attachment1);
				System.out.println(statusData +" "+ attachmentDetailsFinal);
				System.out.println(statusData=="N" || attachmentDetailsFinal=="N");
				String f=statusData=="N" || attachmentDetailsFinal=="N"?"N":"Y";

				response.setAttachmentdetailstatus(f);

				// Set the related customers in the response
				response.setRelatedCustomers(relatedCust);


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

		if(tokenvalidation.validateToken(request.getToken())) {


			String[] locales = Locale.getISOCountries();
			Map<String, String> countryMap = new LinkedHashMap();
			for (String countryCode : locales) {
				Locale obj = new Locale("", countryCode);
				countryMap.put(obj.getCountry(), obj.getDisplayCountry());
			}
			try {

				if(request.getCustomerId().equals("") || request.getRowId()==0 ) {
					response.setMessage("Please check the customerid and rowid should not be null");
					response.setErrorCode(errorcode.ERRORCODE);
					return response;
				}
				//	LegalCustomer ckyc=repo.findbycifNumber(request.getCustomerId(), request.getRowId());
				CKYC_Customer_legal ckyc =repo.findbycifNumberlegal(request.getCustomerId(), request.getRowId());
				System.out.println("ckyc*******************"+ckyc);
				if (ckyc != null) {
					String fullName = ckyc.getFullName();
				} else {
					System.out.println("ckyc is null!");
				}

				LegalEntityName legal=(LegalEntityName) toJSON.fromJson(ckyc.getFullName(),LegalEntityName.class);
				System.out.println(ckyc.getConstitutionType());
				//		String constitutionType = ckyc.getConstitutionType();
				List<ConstitutionMappingLegal> lastOccurrenceByCkycCode = repo1.findLastOccurrenceByCkycCode(ckyc.getConstitutionType());
				List<ConstitutionMapping> lastOccurrenceByCkycCode1 = constIn.findLastOccurrenceByCkycCode(ckyc.getConstitutionType());


				String cbsDescription=null;
				System.out.println(lastOccurrenceByCkycCode+" lastOccurrenceByCkycCode");
				System.out.println(lastOccurrenceByCkycCode1+" lastOccurrenceByCkycCode1");

				if(lastOccurrenceByCkycCode!=null  && !lastOccurrenceByCkycCode.isEmpty()) {
					System.out.println("lastOccurrenceByCkycCode going in");

					for(ConstitutionMappingLegal test: lastOccurrenceByCkycCode) {
						cbsDescription = test.getCbsDescription();
					}
				}else if(lastOccurrenceByCkycCode1!=null &&  !lastOccurrenceByCkycCode1.isEmpty()) {
					System.out.println("lastOccurrenceByCkycCode1 going in");
					for(ConstitutionMapping test: lastOccurrenceByCkycCode1) {
						cbsDescription = test.getCbsDescription();
					}
				}
				System.out.println(cbsDescription+" cbsDescription");

				LegalCustomerDetails custdetails=(LegalCustomerDetails) toJSON.fromJson(ckyc.getCustomerDetails(),LegalCustomerDetails.class);
				System.out.println(custdetails.getTinRegistrationNumber()+ " "+custdetails.getTinCountry());
				legalCustomerResidentialAddress address=(legalCustomerResidentialAddress) toJSON.fromJson(ckyc.getResidentialAddress(),legalCustomerResidentialAddress.class);
				CKYC_VerifierDetailslegal kyclegal=(CKYC_VerifierDetailslegal) toJSON.fromJson(ckyc.getKycVerifierDetails(),CKYC_VerifierDetailslegal.class);
				System.out.println(legal.getLegalentityname()+" , "+legal.getLegalentitytype()+" , "+cbsDescription+" , "+
						Date(custdetails.getDateOfIncorporationObj())+" , "+Date(custdetails.getDateOfCommencementObj())+" , "+custdetails.getPlaceOfIncorporation()
						+" , "+custdetails.getCountryOfIncorporation()+" , "+custdetails.getTinRegistrationNumber()+" , "+custdetails.getTinCountry()+" , "+custdetails.getPan_form60()+" , "+
						address.getLine1()+" "+	address.getLine2()	+" "+address.getLine3()+" , "+address.getCity_town_village()+address.getPinCode()+" , "+address.getProofOfAddressSubmitted()+" , "+address.getCountry()+" , "+address.getAddressProofType()+" , "+
						Date(custdetails.getDateOfDeclaration())+" , "+kyclegal.getKyc_verification_date()+" , "+kyclegal.getkYC_Verifier_Designation()+" , "+kyclegal.getkYC_Verification_EMP_code()+" , "+custdetails.getPlacedofdeclaration()+" , "+kyclegal.getkYC_Verifier_Name()+" , "+kyclegal.getkYC_Verification_Branch()+" , "+
						custdetails.getIdentityProof().getType()+" , "+custdetails.getIdentityProof().getNumber());


				// change for legal entity type .....
				String LegalEntitytype = repo1.findLastOccurrenceByCkycCode1(ckyc.getConstitutionType());
				// if legal entity type is others then only add one field in response cbs description from same query 
				String legalTypeOthersDesc = "";
				if(LegalEntitytype.equals("Others")) {
					legalTypeOthersDesc = repo1.findLastOccurrenceByCbsCode(ckyc.getConstitutionType());
				}
				
				
				String addressprooftype = repo2.findLastOccurrenceByCkycCode(address.getAddressProofType());
				String identityprooftype = repo3.findLastOccurrenceByCkycCode(custdetails.getIdentityProof().getType());
				System.out.println(" LegalEntitytype: "+LegalEntitytype+" addressprooftype: "+addressprooftype+" identityprooftype:"+identityprooftype);
				String isProofOfAddressSubmitted ="";
				if (address.getIsProofOfAddressSubmitted() != null && !address.getIsProofOfAddressSubmitted().isEmpty()) {
					isProofOfAddressSubmitted = address.getIsProofOfAddressSubmitted();
					if (isProofOfAddressSubmitted.equals("01")) {
						isProofOfAddressSubmitted = "Yes";
					}
				}


				ReleatedResponse relatedcust1 = relatedcust1(request.getCustomerId(),request.getPrimaryId());
				System.out.println(relatedcust1 +" releatedCust");
				LegalPendingResponse response1=null;

				response1=new LegalPendingResponse(legal.getLegalentityname(), LegalEntitytype,legalTypeOthersDesc,
						Date(custdetails.getDateOfIncorporationObj()), Date(custdetails.getDateOfCommencementObj()), custdetails.getPlaceOfIncorporation(), 
						custdetails.getCountryOfIncorporation(), custdetails.getTinRegistrationNumber(), custdetails.getTinCountry(), custdetails.getPan_form60(), 
						address.getLine1(), address.getLine2(), address.getLine3(), address.getCity_town_village(), address.getPinCode(), isProofOfAddressSubmitted, 
						address.getCountry(), addressprooftype, identityprooftype,
						Date(custdetails.getDateOfDeclaration()), Date(kyclegal.getKyc_verification_date()), kyclegal.getkYC_Verifier_Designation(), 
						kyclegal.getkYC_Verification_EMP_code(), custdetails.getPlacedofdeclaration(), kyclegal.getkYC_Verifier_Name(), kyclegal.getkYC_Verification_Branch(),
						identityprooftype, custdetails.getIdentityProof().getNumber());


				response.setResponse(response1);

			}
			catch(NullPointerException ex) {
				ex.printStackTrace();
				response.setMessage("No Data Avaliable");
				response.setErrorCode(errorcode.ERRORCODE);
			}
			catch (Exception e) {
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

	private String Date(String inputDate) {
		System.out.println(inputDate);
		//		SimpleDateFormat inputFormat = new SimpleDateFormat("MMM dd, yyyy hh:mm:ss a");
		//		SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat inputFormat = new SimpleDateFormat("MMM dd, yyyy HH:mm:ss a");
		SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy");


		try {
			if(inputDate==null) {
				return null;
			}
			Date date = inputFormat.parse(inputDate);
			String formattedDate = outputFormat.format(date);
			return formattedDate;
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Invalid date format!");
			return null;
		}
	}

	public ResponseBean formUpload(FormUploadLegal request) {
		ResponseBean response = new ResponseBean();
		if(tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			String extractuserId = jwt.extractuserId(request.getToken());
			String[] locales = Locale.getISOCountries();
			Map<String, String> countryMap = new LinkedHashMap();
			for (String countryCode : locales) {
				Locale obj = new Locale("", countryCode);
				countryMap.put( obj.getDisplayCountry(), obj.getCountry());
			}
			System.out.println(request.getCustomerId()+"    "+request.getId());
			CKYC_Customer_legal oldCustomer =repo.findbycifNumberlegal(request.getCustomerId(),request.getId());

			Timestamp timestamp = new Timestamp((new Date()).getTime());  
			String action="";
			int i = 0;
			String status = "";
			System.out.println(oldCustomer.getStatus()+ request.getStatus());
			if(oldCustomer.getStatus()==9)
			{
				status = "12";
				action="failed data update";
				i=repo.updateCustomer(request.getCustomerId(),request.getId(),extractuserId,timestamp,status);
				response.setMessage("Data uploaded Succesfully");
			}
			else if(oldCustomer.getStatus()==1)
			{
				status = "2";
				action="new data update";
				i=repo.updateCustomer(request.getCustomerId(),request.getId(),extractuserId,timestamp,status);
				response.setMessage("Data uploaded Succesfully");

			}

			else if(oldCustomer.getStatus()==2||oldCustomer.getStatus()==12) {
				response.setMessage("Customer data already updated");
			}

			else {
				action="simultaneosus data update";
			}


			Timestamp actionTime = new Timestamp((new Date()).getTime());  
			LoggingUserAction userAction =new LoggingUserAction(action,request.getCustomerId(),request.getId(),userid,actionTime);
			loggingRepo.save(userAction);

			response.setErrorCode(errorcode.SUCCESSCODE);


		}

		else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;

	}

	@Override
	public ResponseBean sendToChecker(PendingFormRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {

			System.out.println(repo.setStatus(request.getCustomerId(), request.getRowId(),3));	


			response.setMessage("Customer sent to approval");
			response.setErrorCode(errorcode.SUCCESSCODE);
		}	
		else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;

	}

	@Override
	public ResponseBean deleteCustomer(DeleteCustomerRequest request) {
		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			List<DeleteCif> customerList =request.getDeleteCif();
			String userid = jwt.extractuserId(request.getToken());
			String action="Customer Deleted";
			for (DeleteCif delete:customerList)
			{
				System.out.println(repo.setStatus(delete.getCustomerId(), delete.getRowId(),11));

				Timestamp timestamp = new Timestamp((new Date()).getTime());  
				LoggingUserAction userAction =new LoggingUserAction(action,delete.getCustomerId(), delete.getRowId(),userid,timestamp);
				loggingRepo.save(userAction);
			}

			response.setMessage("Customer Deleted");
			response.setErrorCode(errorcode.SUCCESSCODE);
		}	
		else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.ERRORCODE);
		}
		return response;
	}




	public ReleatedResponse relatedcust1(String custId,String primaryId) {
		ReleatedResponse response = new ReleatedResponse();
		List<CKYCDataResponse> ckycDataRelated = repo.findCKYCDataRelated(custId, primaryId);
		if (ckycDataRelated.isEmpty()) {
			response.setMessage("No related CKYC data found.");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		}
		String constitutionType = ckycDataRelated.get(0).getConstitutionType();
		Integer id = ckycDataRelated.get(0).getId();
		System.out.println(constitutionType + " ckycDataRelated ");
		String msg;
		if ("01".equals(constitutionType)) { // Ensure proper string comparison
			msg = "Call Individual API";
			response.setMessage(msg);
			response.setErrorCode(errorcode.SUCCESSCODE);
			response.setFlag("Y");
			response.setType("I");
			response.setRowId(id);
			response.setApiCall("indFormRequest");
		} else if (constitutionType.matches(".*[a-zA-Z]+.*")) { // Check for alphabets
			msg = "Call Legal API";
			response.setMessage(msg);
			response.setErrorCode(errorcode.SUCCESSCODE);
			response.setFlag("Y");
			response.setType("L");
			response.setRowId(id);
			response.setApiCall("leFormRequest");

		} else {
			msg = "Default case";
			response.setMessage(msg);
			response.setErrorCode(errorcode.ERRORCODE);
		}

		return response;
	}


}