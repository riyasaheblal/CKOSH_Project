package com.kyc.config;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.google.gson.Gson;
import com.kyc.bankMasterRepository.SFTP_Manager;
import com.kyc.constant.AESUtils;
import com.kyc.model.ReadyForBatchRequest;


@Service
public class APICONSUME {

	public String apiconsume(SFTP_Manager sftp, AESUtils AES, String sftpIp, String institution_id, String bankCode,
			Integer limit, String msg, String Batch_Type, ReadyForBatchRequest request) {
//		Map<String, String> ipUserPwdMap = sftp.ipUserPwd("IN4672");
		Map<String, String> ipUserPwdMap = sftp.ipUserPwd(institution_id);
	String username=ipUserPwdMap.get("username");
	String physicalWebIP=ipUserPwdMap.get("PhysicalWebIP");
	String pwd = ipUserPwdMap.get("password");
	System.out.println(pwd);
	String decrypt =null;
	try {
	 decrypt = sftp.decrypt(pwd);
	System.out.println("decrypt :: "+decrypt);
	}
	catch(Exception e) {
		e.printStackTrace();
//	if(decrypt==null || decrypt.isEmpty()) {
		System.out.println("decrypt If null :: "+decrypt);
		decrypt=AES.decrypt(pwd);
//	}
	}
	System.out.println("checking pwd and decrypt pwd::::    "+pwd+"   "+decrypt+" "+ipUserPwdMap.get("username")+" "+ipUserPwdMap.get("PhysicalWebIP"));
	   Map<String, String> sftpCredentialMap = new HashMap<>();
        sftpCredentialMap.put("username", username);
        sftpCredentialMap.put("password", decrypt); // Using decrypted password
        sftpCredentialMap.put("sourceIp", physicalWebIP);
        String jsonBody = new Gson().toJson(sftpCredentialMap);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(jsonBody, headers);
        RestTemplate restTemplate = new RestTemplate();
        String url = "http://" + sftpIp + ":8090/External/ckycIndiaSftpConnecting";
        System.out.println("Sending request to URL: " + url);

        try {
            ResponseEntity<String> response1 = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
            System.out.println("Request Payload: " + jsonBody);
            System.out.println("HTTP Status Code: " + response1.getStatusCode());
            System.out.println("Response from API: " + response1.getBody());
            System.out.println("Response Headers: " + response1.getHeaders());
            if (response1.getStatusCode() == HttpStatus.OK) {
            	
            	if(response1.getBody().contains("successfully")) {
            //	if(body.contains("successfully")) {
            	
                    System.out.println("Request was successful.");
					sftp.batchCreationLog(institution_id, bankCode, new Timestamp((new Date()).getTime()), "success", Batch_Type);
					 int value=10;
						int size=1000;
						String batch="";
					   if(request.getButton().equals("1")) {
					   // bankCode,int value,String flag ,int batchSize
	                   sftp.updaterecordinbatchesInd(bankCode,value,"Y",size);
	                   batch="individual";
					   }
					   if(request.getButton().equals("2")) {
						   sftp.updaterecordinbatchesLegal(bankCode, value, "Y", size);
						   batch="legal";
					   }
	                    msg=response1.getBody()+" flag has been set for "+batch + " batch creation" ;
            	
            	
            	
            	} else {
                	
                	//to ask user if you want to set manual batch creation after connevtitvy fail 
                	msg=response1.getBody() + " do you want to set manual batch creation flag";
                }
                	
                	
//                    if (limit <= 100 || limit == null)
//					{
  
//                    	 System.out.println("limit is greater than 1000 update to 100");
//                         System.out.println("Request failed with response: " + response1.getBody());
//
//						sftp.batchCreationLog(institution_id, bankCode, new Timestamp((new Date()).getTime()), "success", Batch_Type);
//                        sftp.updaterecordinbatches(bankCode,100);

//					}
//					else
//					{
//
//						 System.out.println("limit is not1000 update to 100");
			//			msg=response1.getBody();
					//	msg="01";
					//	msg="Unable to connect SFTP using Username:" + institution_id+" with CKYC India. Click 'OK' to go to update SFTP details.";
						//    ajaxRes.put("msg", "Unable to connect SFTP using Username:" + (String)sftpCredentialMap.get("username") + " with CKYC India. Click 'OK' to go to update SFTP details.");
		//			} 

   //             }
            } else {
                System.out.println("API call failed with status: " + response1.getStatusCode());
            }
        } catch (Exception e) {
            // Handle exceptions
            System.out.println("Error during API call: " + e.getMessage());
            e.printStackTrace();
        }
        return msg;
	}

	
}
