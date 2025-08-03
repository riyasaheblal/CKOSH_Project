package com.kyc.serviceimpl;
import java.util.List;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.kyc.BankConfig.JdbcTemplateAcess;
import com.kyc.BankMasterentity.BankMaster;
import com.kyc.bankMasterRepository.BankMasterRepository;
import com.kyc.beans.ResponseBean;
import com.kyc.config.CustomLogger;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.ExternalApiReq;
import com.kyc.model.ExternalPojo;
import com.kyc.model.bankMaster;
import com.kyc.service.ExternalService;

import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.http.HttpMethod;
import com.fasterxml.jackson.databind.ObjectMapper;
@Service
public class ExternalServiceImpl implements ExternalService{
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Value("${sftp.ip}")
	private String sftpIp;
	@Autowired
	private JdbcTemplateAcess jdbAcess;
	
	
	@Override
	public ResponseBean search(ExternalPojo request) {
		
		ResponseBean response=new ResponseBean();
		
		if (tokenvalidation.validateToken(request.getToken())) {
			
			String url = "http://"+sftpIp+":8090/External/externalCustomerSearch";
			BankMaster bank=	findByBankMasterInstitution(request.getInsCode());
			
			
			ExternalApiReq jsonData = new ExternalApiReq(request.getInsCode(),request.getFullName(),request.getDob(),request.getGender(),request.getSearchData()
					,request.getSearchByIdCode(),"CersaiSignPublicKey.cer","ckycsearch.jks",
					bank.getAlias(),"password",	bank.getKey_Password(),bank.getPhysicalWebIP());
			try {
	          
	            RestTemplate restTemplate = new RestTemplate();

	          
	            HttpHeaders headers = new HttpHeaders();
	            headers.set("Content-Type", "application/json");
	            headers.set("Authorization", getAuthorizationHeader());

	           
	            ObjectMapper objectMapper = new ObjectMapper();
	            String jsonString = objectMapper.writeValueAsString(jsonData);
System.out.println(jsonString+".......");
	          
	            HttpEntity<String> requestEntity = new HttpEntity<>(jsonString, headers);

	          	            ResponseEntity<String> responseFromApi = restTemplate.exchange(
	                url,
	                HttpMethod.POST,
	                requestEntity,
	                String.class
	            );

	            
	            System.out.println("Response: " + responseFromApi.getBody());
	            
	            JSONObject ckycResponse = new JSONObject(responseFromApi.getBody().toString());
	            
	            if(ckycResponse.has("Error")) {
	            	response.setErrorCode(errorcode.ERRORCODE);
	            	response.setResponse(String.valueOf(ckycResponse.get("Error")));
	            	return response;
	            }
	            response.setResponse(responseFromApi.getBody());
	            response.setErrorCode(errorcode.SUCCESSCODE);
	        }
			catch (HttpServerErrorException e) {
               
                System.err.println("Error: Service Unavailable. Details: " + e.getResponseBodyAsString());
                
                String errorMessage =  e.getResponseBodyAsString();

               
                JSONObject jsonObject = new JSONObject(errorMessage);

             
                String errorDetail = jsonObject.getString("Error");
                response.setResponse(errorDetail);
                response.setErrorCode(errorcode.ERRORCODE);
              
            } 
			catch (RestClientException e) {
                // Handle other RestTemplate-related exceptions
                System.err.println("RestClientException occurred: " + e.getMessage());
                // Log or rethrow as needed
                
                response.setErrorCode(errorcode.ERRORCODE);
            }
			catch (Exception e) {
	            e.printStackTrace();
	        }
			
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		
		return response;
	}
	
	public BankMaster findByBankMasterInstitution(String insCode) {
	    String query = "SELECT PhysicalWebIP, Key_Password, Alias FROM Bank_Master WHERE Bank_Master_Institution = ?";

	    try {
	        List<BankMaster> results = jdbAcess.Connect2BankDB("BankMaster", "1")
	            .query(query, new Object[]{insCode}, (rs, rowNum) -> 
	                new BankMaster(rs.getString("PhysicalWebIP"), rs.getString("Key_Password"), rs.getString("Alias"))
	            );

	        if (results.size() == 1) {
	            return results.get(0);  // Return the single result
	        } else if (results.size() > 1) {
	            // Log or handle the situation where multiple results were found
	            CustomLogger.log("Multiple results found for bankcode: " + insCode, "W");
	            return results.get(0);  // Return the first result (or handle as needed)
	        } else {
	            return null;  // No results found
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        throw new RuntimeException("Error executing query", e);
	    }
	}

	   public String getAuthorizationHeader() {
	       return "HZqJwTTU+6SnoILGiwfD2h6Lgpp977mCfFJ4+XrnVvUDKENPJ0WjgRGO0uv9NODrf7KjCl6d34LQJOvn8w/aih79BZHUU6zKzfcoQDLBHkC76/pREUIp86/D+N9oez0kVk/KZPB6+/f2vBjNy0Dxizvo+kJPceO654eTe/hdd/kI7NywPSdDI50Vlu7Wut1ucW2/ftlFsxTCBZY/D3RtaD1Af5WwIdA0DQ4d5RW0n8Q4jnXikTwfR6jZvPoOhU9p38StHUX/+jvrUpPa5cvS5PwMnPSfpqaUC9VgUp705lyL2/HD2C1O2PzhArEE09Z5ywM6EJcI/H1YfHQZBrpJ3B5e+qe7Fg3dJPEk06p+WF18Zc9cmezFHK8Me89HQGHhk5inJP6PZ785QXckGh2UoXGjtv8QxrhPNaCqApYI9SKD92qbXnEIgkZJyvIGh7Uj";
	    }

	   
	  
}
