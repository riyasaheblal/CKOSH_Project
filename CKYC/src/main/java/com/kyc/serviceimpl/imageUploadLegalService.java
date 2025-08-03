package com.kyc.serviceimpl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Timestamp;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import com.google.gson.Gson;
import com.kyc.BankRepository.AttachmentDetailLegalRepository;
import com.kyc.BankRepository.CkycDataRelatedCustomerRepository;
import com.kyc.BankRepository.LoggingUserActionRepository;
import com.kyc.Bankentity.AttachmentDetails;
import com.kyc.Bankentity.AttachmentMinorCust;
import com.kyc.Bankentity.CkycDataRelatedCustomer;
import com.kyc.Bankentity.LoggingUserAction;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.AttachmentDetailsLegal;
import com.kyc.model.ImageType;
import com.kyc.model.LegalCustomerDetails;
import com.kyc.model.PendingFormRequest;
import com.kyc.model.imageUploadRequest;
import com.kyc.model.imagedetailsLegalResponse;
import com.kyc.model.legalCustomerResidentialAddress;
import com.kyc.model.viewImageResponse;
import com.kyc.service.LegalMappingService;

@Service
public class imageUploadLegalService {
	@Autowired
	private CkycDataRelatedCustomerRepository repo;
	@Autowired
	private Environment environment;
	@Autowired
	private LegalMappingService mappingService;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private jwtutil jwt;
	@Autowired
	private AttachmentDetailLegalRepository attachmentdetails;
	@Autowired
	private LoggingUserActionRepository loggingRepo;
	@Autowired
	private LEPendingRecordsServiceImpl pendingService;

	
	@SuppressWarnings("null")
	public ResponseBean uploadimages(imageUploadRequest Request) {
		
		
		String userid = jwt.extractuserId(Request.getToken());
		
		ResponseBean response = new ResponseBean();
		
		if(!tokenvalidation.validateToken(Request.getToken())) {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.ERRORCODE);
			
			return response;
		}
	
			
			String bankcode = jwt.extractBankCode(Request.getToken());
	        System.out.println(environment.getProperty("storage.path"));
	        String uploadDirectory =environment.getProperty("storage.path")+bankcode+"/AttachmentFiles/"+Request.getCustomerId()+"/";

	       
	            File directory = new File(uploadDirectory);
	            if (!directory.exists()) {
	            	 boolean created = directory.mkdirs();
	            	    System.out.println("Directory created: " + created);
	            }
	            
	            if (directory.exists())
                {
                    File[] files = directory.listFiles();
                      for (File f : files)
                    {
                        if (f.isFile())
                        {
                            f.delete();
                        }
                    }
                }

	           	Timestamp timestamp = new Timestamp((new Date()).getTime()); 
	           	
	            
	            List<ImageType> imagetype = Request.getImages();
	            
	            for(ImageType image : imagetype) {
	            	System.out.println();
	            	System.out.println(image.getImageName());
	            
	            	
	            	
	            	System.out.println();
	            	String [] imageSplit=image.getImageBlob().split(",");
	            	byte[] imageBytes=Base64.getDecoder().decode(imageSplit[1]);
	                if (image.getImageBlob()==null) {
	                	response.setErrorCode(errorcode.ERRORCODE);
	                	response.setMessage("Empty image file provided");
	                    return response;
	                }
	                String path="";
	                try {
	                	 if(image.getImageName().contains("G")) {
	                			path = uploadDirectory+Request.getCustomerId()+"_relatedPerson_"+image.getImageType()+".jpg";
	                	  }else {
	                	path = uploadDirectory+Request.getCustomerId()+"_"+image.getImageType()+".jpg";}
	                	File imageFile = new File(path);
	                	try(FileOutputStream fos = new FileOutputStream(imageFile)){
	                		fos.write(imageBytes);
	                	}
	                	
	            	response.setMessage("image uploaded succesfully at "+imageFile.getAbsolutePath());
	            		response.setErrorCode(errorcode.SUCCESSCODE);
	            		
	            	}
	            	catch(IOException ex) {
	            		ex.printStackTrace();
	            	}
	    catch (Exception ex) {
	    	ex.printStackTrace();
		}
//	                if(image.getImageName().contains("G")) {
//	 	        	  String[] ImageName=image.getImageName().split("_");
//	 	        	   AttachmentMinorCust attach = new  AttachmentMinorCust(Request.getCustomerId(), path,ImageName[1], userid, image.getImageType(), timestamp);
//	 	        	   minorattach.save(attach);   
//	 	           }
//	                else {
	 	        
	        			AttachmentDetailsLegal attach = new AttachmentDetailsLegal(Request.getCustomerId(), path, image.getImageName(), userid,image.getImageType(), timestamp);
	 	            	attachmentdetails.save(attach); 
	 	            	
	 	 //          }
	                
	            	
	    
	            	
	            }
             
	            
	             String action="";
	            
	             PendingFormRequest uploadRequest= new PendingFormRequest(Request.getCustomerId(),Integer.parseInt(Request.getRowId()),Request.getToken()); 
	            if(Request.getSendToChecker().equals("yes")) {
	            	action="documents uploaded and sent to checker";
	            	pendingService.sendToChecker(uploadRequest);
	            }
	            else if(Request.getSendToChecker().equals("no")||Request.getSendToChecker().equals(""	)){
	            	action="documents uploaded ";
	            }
	            
	          LoggingUserAction userAction =new LoggingUserAction(action,Request.getCustomerId(),Integer.parseInt(Request.getRowId()),userid,timestamp);
	 		   loggingRepo.save(userAction);
	        	response.setMessage("Images uploaded successfully.");
				response.setErrorCode(errodcode.SUCCESSCODE);
	            
		
		return response;
	}

	
//	@SuppressWarnings("null")
//	public ResponseBean uploadimages(imageUploadRequest Request) {
////		private String customerId;
////		private String rowId;
////	    private String token;
////	    private String sendToChecker;
////	    private List<ImageType> images;
//		String userid = jwt.extractuserId(Request.getToken());
//		ResponseBean response = new ResponseBean();
//		if(!tokenvalidation.validateToken(Request.getToken())) {
//			response.setMessage(errorcode.reLoginMsg);
//			response.setErrorCode(errorcode.ERRORCODE);
//			return response;
//		}
//		String bankcode = jwt.extractBankCode(Request.getToken());
//		System.out.println(environment.getProperty("storage.path"));
//		String uploadDirectory =environment.getProperty("storage.path")+bankcode+"/AttachmentFiles/"+Request.getCustomerId()+"/";
//		File directory = new File(uploadDirectory);
//		if (!directory.exists()) {
//			directory.mkdir(); // Create the directory if it doesn't exist
//		}
//		if (directory.exists())
//		{
//			File[] files = directory.listFiles();
//			for (File f : files)
//			{
//				if (f.isFile())
//				{
//					f.delete();
//				}
//			}
//		}
//
//		Timestamp timestamp = new Timestamp((new Date()).getTime()); 
//		List<ImageType> imagetype = Request.getImages();
//
//		for(ImageType image : imagetype) {
//			byte[] imageBytes=Base64.getDecoder().decode(image.getImageBlob());
//			if (image.getImageBlob()==null) {
//				response.setErrorCode(errorcode.ERRORCODE);
//				response.setMessage("Empty image file provided");
//				return response;
//			}
//			String path="";
//			try {
//				path = uploadDirectory+Request.getCustomerId()+"_"+image.getImageType()+".jpg";
//				File imageFile = new File(path);
//				try(FileOutputStream fos = new FileOutputStream(imageFile)){
//					fos.write(imageBytes);
//				}
//
//				response.setMessage("image uploaded succesfully at "+imageFile.getAbsolutePath());
//				response.setErrorCode(errorcode.SUCCESSCODE);
//
//			}
//			catch(IOException ex) {
//				ex.printStackTrace();
//			}
//			catch (Exception ex) {
//				ex.printStackTrace();
//			}
//			AttachmentDetailsLegal attach = new AttachmentDetailsLegal(Request.getCustomerId(), path, image.getImageName(), userid,image.getImageType(), timestamp);
//			attachmentdetails.save(attach); 
//		}
//		String action="";
//		PendingFormRequest uploadRequest= new PendingFormRequest(Request.getCustomerId(),Integer.parseInt(Request.getRowId()),Request.getToken()); 
//		if(Request.getSendToChecker().equals("yes")) {
//			action="documents uploaded and sent to checker";
//			pendingService.sendToChecker(uploadRequest);
//		}
//		else if(Request.getSendToChecker().equals("no")){
//			action="documents uploaded ";
//		}
//		LoggingUserAction userAction =new LoggingUserAction(action,Request.getCustomerId(),Integer.parseInt(Request.getRowId()),userid,timestamp);
//		loggingRepo.save(userAction);
//		response.setMessage("Images uploaded successfully.");
//		response.setErrorCode(errodcode.SUCCESSCODE);
//		return response;
//	}


	public ResponseBean getimagedetails(PendingFormRequest request) {
		ResponseBean response = new ResponseBean();
		Gson toJSON = new Gson();

		if(tokenvalidation.validateToken(request.getToken())) {
			try {
				CkycDataRelatedCustomer ckyc =repo.findbycifNumber(request.getCustomerId());
				legalCustomerResidentialAddress custResdetails = (legalCustomerResidentialAddress)toJSON.fromJson(ckyc.getResidentialAddress(), legalCustomerResidentialAddress.class);
				LegalCustomerDetails custDetails =(LegalCustomerDetails)toJSON.fromJson(ckyc.getCustomerDetails(), LegalCustomerDetails.class);
				Map<String,String> poidocmap =mappingService.GetpoidocType();
				Map<String,String> poadocmap =mappingService.Getpoadoctype();
				Map<String,String> docMap =mappingService.GetDocumentType(1);
				System.out.println(custResdetails.getAddressProofType()+" "+custDetails.getIdentityProof().getType());
				String poaDoctype = poadocmap.get(custResdetails.getAddressProofType());
				String poiDocType=poidocmap.get(custDetails.getIdentityProof().getType());
				System.out.println(poaDoctype+" "+poiDocType+" "+docMap);
				String poaType =docMap.get(poaDoctype);
				String poiType= docMap.get(poiDocType);
				System.out.println(poaType+" "+poiType);
				imagedetailsLegalResponse responseimagesdetails = new imagedetailsLegalResponse(poaType,poaDoctype,poiType,poiDocType);
				response.setResponse(responseimagesdetails);
			}
			catch(NullPointerException ex) {
				response.setMessage("No Data Avaliable");
				response.setErrorCode(errorcode.ERRORCODE);
			}
		}
		else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.ERRORCODE);
		}

		return response;
	}


	public ResponseBean viewImage(PendingFormRequest request) {
		ResponseBean response = new ResponseBean();
		if(tokenvalidation.validateToken(request.getToken())) {
			try {
				List<AttachmentDetailsLegal> attachments=	attachmentdetails.getAttachments(request.getCustomerId());
				List<viewImageResponse> imageResponse=attachments.stream().map(customerImage -> {

					viewImageResponse streamResponse = new viewImageResponse();
					streamResponse.setImageType(customerImage.getAttachmentType());
					Path imagePath = Path.of(customerImage.getFileName());
					try {
						if (Files.exists(imagePath)) { // Check if the file exists
							byte[] imageBytes = Files.readAllBytes(imagePath);
							streamResponse.setImage(imageBytes);
						} else {
							streamResponse.setImage("image not found".getBytes()); // Default response for non-existing file
						}
					} catch (IOException e) {
						streamResponse.setImage("image not found".getBytes());
						e.printStackTrace();
					}
					return streamResponse;
				}).collect(Collectors.toList());
				response.setErrorCode(errorcode.SUCCESSCODE);
				response.setResponse(imageResponse);
				return response;
			}
			catch(NullPointerException ex) {
				ex.printStackTrace();
				response.setMessage("No Data Avaliable");
				response.setErrorCode(errorcode.ERRORCODE);
			}
		}
		else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

}
