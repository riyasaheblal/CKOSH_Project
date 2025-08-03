package com.kyc.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.Batch_Details_Repo;
import com.kyc.BankRepository.CkycPoaMappingLegalRepo;
import com.kyc.BankRepository.CkycPoiMappingLegalRepo;
import com.kyc.BankRepository.CustomerTypeLegalMappingRepository;
import com.kyc.BankRepository.DocumentTypeRepository;
import com.kyc.BankRepository.GenderMappingRepository;
import com.kyc.BankRepository.LegalDocumentTypeRepository;


@Service
public class LegalMappingService {
	@Autowired
	private CustomerTypeLegalMappingRepository customerTypeMap;
	@Autowired
	private GenderMappingRepository genderMap;
	@Autowired
	private CkycPoaMappingLegalRepo poaMapping;
	@Autowired
	private CkycPoiMappingLegalRepo poiMapping;
	
	@Autowired
	private Batch_Details_Repo batchRepo;
	
	@Autowired
	private  LegalDocumentTypeRepository docrepo;
	 public Map<String, String> getCustomerTypeMap() {
	        List<Object[]> results = customerTypeMap.customerTypeMapping();
	        
	        Map<String, String> customerMap = new HashMap<>();
	        for (Object[] result : results) {
	            String ckyc_id = (String) result[0];
	            String cbs_description = (String) result[1];
	            customerMap.put(ckyc_id,cbs_description);
	        }
	        
	        return customerMap;
	    }
	 
	 public Map<String ,String>getGender(){
		 List<Object[]> results = genderMap.GenderMapping();
		 
		    Map<String, String> gender = new HashMap<>();
	        for (Object[] result : results) {
	            String ckyc_code = (String) result[0];
	            String ckyc_description = (String) result[1];
	            gender.put(ckyc_code, ckyc_description);
	        }
	        
	        return gender;
		 
	 }
	 
	 public Map<String,String>Getpoa(){
		 
		 List<Object[]> results = poaMapping.getCERSAI_POA_Mapping();
				 
		 Map<String,String>poa = new HashMap<>();
		  for (Object[] result : results) {
	            String ckyc_id = (String) result[0];
	            String ckyc_description = (String) result[1];
	            poa.put(ckyc_id, ckyc_description);
	        }
		 return poa;
	 }
	 
 public Map<String,String>Getpoadoctype(){
		 
		 List<Object[]> results = poaMapping.getpoadoc();
				 
		 Map<String,String>poa = new HashMap<>();
		  for (Object[] result : results) {
	            String ckyc_id = (String) result[0];
	            String document_type = (String) result[1];
	            poa.put(ckyc_id, document_type);
	        }
		 return poa;
	 }
	 
	 public Map<String,String>Getpoi(){
		 List<Object[]> results = poiMapping.poiMapping();
		 
		 Map<String,String>poi = new HashMap<>();
		  for (Object[] result : results) {
	            String ckyc_code = (String) result[0];
	            String ckyc_description = (String) result[1];
	            poi.put(ckyc_code, ckyc_description);
	        }
		 return poi;
	 }
	 
	 
	 public Map<String,String>GetpoidocType(){
		 List<Object[]> results = poiMapping.poidoctype();
		 
		 Map<String,String>poi = new HashMap<>();
		  for (Object[] result : results) {
	            String ckyc_code = (String) result[0];
	            String document_type = (String) result[1];
	            poi.put(ckyc_code, document_type);
	        }
		 return poi;
	 }
	 
	 public Map<String,String>GetDocumentType(int classification_Type){
		 List<Object[]> results = docrepo.getDocument_type_Mapping(classification_Type);
		 
		 Map<String,String>poi = new HashMap<>();
		  for (Object[] result : results) {
	            String document_name = (String) result[0];
	            String document_type = (String) result[1];
	          //  System.out.println(document_name+">>>>>>>"+document_type);
	            poi.put(document_type, document_name);
	        }
		  
		 return poi;
	 }
	 
	 
	 public Map<String,String>getBatchDetails(){
		 List<Object[]> results = batchRepo.getBatchDetails();
		 
		 Map<String,String>poi = new HashMap<>();
		  for (Object[] result : results) {
	            String batch = (String) result[0];
	            String created_at = (String) result[1];
	          //  System.out.println(document_name+">>>>>>>"+document_type);
	            poi.put(batch, created_at);
	        }
		  
		 return poi;
	 }
	 
	
}
