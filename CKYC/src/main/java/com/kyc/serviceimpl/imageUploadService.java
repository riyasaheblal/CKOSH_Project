package com.kyc.serviceimpl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.google.gson.Gson;
import com.kyc.BankRepository.AttachmentDetailRepository;
import com.kyc.BankRepository.AttachmentMinorCustRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.LoggingUserActionRepository;
import com.kyc.Bankentity.AttachmentDetails;
import com.kyc.Bankentity.AttachmentMinorCust;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.LoggingUserAction;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CKYC_CustomerDetails;
import com.kyc.model.CKYC_CustomerResidentialAddress;
import com.kyc.model.GuardianDetails;
import com.kyc.model.ImageType;
import com.kyc.model.PendingFormRequest;
import com.kyc.model.PendingRecordsResponse;
import com.kyc.model.imageUploadRequest;
import com.kyc.model.imagedetailsResponse;
import com.kyc.model.viewImageResponse;
import com.kyc.utility.ageCalculator;


import com.kyc.model.PendingFormRequest;

@Service
public class imageUploadService {
	@Autowired
	private Ckyc_customerRepository repo;
	@Autowired
	private Environment environment;
	@Autowired
	private MappingService mappingService;
	@Autowired
	private tokenValidator tokenvalidation;@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private jwtutil jwt;
	@Autowired
	private ageCalculator agecal;
	@Autowired
	private AttachmentDetailRepository attachmentdetails;
	@Autowired
	private AttachmentMinorCustRepository minorattach;
	@Autowired
	private LoggingUserActionRepository loggingRepo;
	@Autowired
	private PendingRecordsServiceImpl pendingService;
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
	                if(image.getImageName().contains("G")) {
	 	        	  String[] ImageName=image.getImageName().split("_");
	 	        	   AttachmentMinorCust attach = new  AttachmentMinorCust(Request.getCustomerId(), path,ImageName[1], userid, image.getImageType(), timestamp);
	 	        	   minorattach.save(attach);   
	 	           }
	                else {
	 	        
	 AttachmentDetails attach = new AttachmentDetails(Request.getCustomerId(), path, image.getImageName(), userid,image.getImageType(), timestamp);
	 	            	attachmentdetails.save(attach); 
	 	            	
	 	           }
	                
	            	
	    
	            	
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

	
	
	
	public ResponseBean getimagedetails(PendingFormRequest request) {
		ResponseBean response = new ResponseBean();
		 Gson toJSON = new Gson();
	
		if(tokenvalidation.validateToken(request.getToken())) {
			 
			try {
				CKYC_Customer ckyc =repo.findbycifNumber(request.getCustomerId(), request.getRowId());
				CKYC_CustomerResidentialAddress custResdetails = (CKYC_CustomerResidentialAddress)toJSON.fromJson(ckyc.getResidentialAddress(), CKYC_CustomerResidentialAddress.class);
				CKYC_CustomerDetails custDetails =(CKYC_CustomerDetails)toJSON.fromJson(ckyc.getCustomerDetails(), CKYC_CustomerDetails.class);
				Map<String,String> poidocmap =mappingService.GetpoidocType();
				Map<String,String> poadocmap =mappingService.Getpoadoctype();
				Map<String,String> docMap =mappingService.GetDocumentType(1);
				
				
				String poaDoctype = poadocmap.get(custResdetails.getAddressProofType());
				String poiDocType=poidocmap.get(custDetails.getIdentityProof().getType());
				
				
				String poaType =docMap.get(poaDoctype);
				String poiType= docMap.get(poiDocType);
				
				
			
				GuardianDetails guardian = (GuardianDetails)toJSON.fromJson(ckyc.getGuardianDetails(), GuardianDetails.class);
				
				  int age = agecal.agecalcluatefromjson(ckyc.getCustomerDetails());
				if(age<10) {
					String PoiandPoaDocType =poidocmap.get(guardian.getIdentityProof().getType());
					String relatedPOAtype=	docMap.get(PoiandPoaDocType);
					
					
					String corrflag=guardian.getCurrentAddress().getFlag_indicating_if_Proof_of_Identity_and_Address_is_same_as_current_Address();
					if(corrflag!=null&&!corrflag.equals("Y")) {
						
					
						imagedetailsResponse responseimagesdetails = new imagedetailsResponse(poaType,poaDoctype,poiType,poiDocType,PoiandPoaDocType,relatedPOAtype,"No");
						response.setResponse(responseimagesdetails);	}
					else {
						Map<String,String> relatedDocMap =mappingService.GetDocumentType(2);
						List<Map<String, String>> relatedPoiDocDetails = new ArrayList<>();
						relatedPoiDocDetails.add(relatedDocMap);
						System.out.println(relatedDocMap.get(poaDoctype));
					imagedetailsResponse responseimagesdetails = new imagedetailsResponse(poaType,poaDoctype,poiType,poiDocType,relatedPOAtype,PoiandPoaDocType,"Yes",relatedPoiDocDetails);
					response.setResponse(responseimagesdetails);}
					
				}
				
				else {
					imagedetailsResponse responseimagesdetails = new imagedetailsResponse(poaType,poaDoctype,poiType,poiDocType);
					response.setResponse(responseimagesdetails);
				}
			}
			catch(NullPointerException ex) {
				ex.printStackTrace();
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
		 Gson toJSON = new Gson();
	
		if(tokenvalidation.validateToken(request.getToken())) {
			 
			try {
				CKYC_Customer ckyc =repo.findbycifNumber(request.getCustomerId(), request.getRowId());
				int age = agecal.agecalcluatefromjson(ckyc.getCustomerDetails());
				List<AttachmentDetails> attachments=	attachmentdetails.getAttachments(request.getCustomerId());
				List<AttachmentMinorCust> gaurdianAttachments=	minorattach.getRelatedPersonDocuments(request.getCustomerId());
				
			List<viewImageResponse> imageResponse=attachments.stream().map(customerImage -> {
				
				viewImageResponse streamResponse = new viewImageResponse();
				streamResponse.setImageType(customerImage.getAttachmentDetailsType());
				 Path imagePath = Path.of(customerImage.getAttachmentDetailsFileName());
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
			 List<viewImageResponse> guardianImageResponse = null;
			System.out.println(age+"============age================");
			  if(age< 10) {
				  guardianImageResponse =gaurdianAttachments.stream().map(customerImage -> {
						
						viewImageResponse guardianResponse = new viewImageResponse();
						guardianResponse.setImageType("G "+customerImage.getAttachmentDetailsType());
						 Path imagePath = Path.of(customerImage.getAttachmentDetailsFileName());
						 try {
			            	 if (Files.exists(imagePath)) { // Check if the file exists
			            	        byte[] imageBytes = Files.readAllBytes(imagePath);
			            	        guardianResponse.setImage(imageBytes);
			            	    } else {
			            	    	guardianResponse.setImage("image not found".getBytes()); // Default response for non-existing file
			            	    }
						} catch (IOException e) {
							guardianResponse.setImage("image not found".getBytes());
							e.printStackTrace();
						}
				            
				            
				          
						return guardianResponse;
					}).collect(Collectors.toList());
						
	            }
			  
			  
			response.setErrorCode(errorcode.SUCCESSCODE);
			if(guardianImageResponse==null) {
				System.out.println("null guardian images");
			}
			else {
				imageResponse.addAll(guardianImageResponse);
			}
			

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