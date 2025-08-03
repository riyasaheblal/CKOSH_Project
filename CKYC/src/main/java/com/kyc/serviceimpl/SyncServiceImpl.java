package com.kyc.serviceimpl;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DownloadReportResponse;
import com.kyc.model.SyncRequestBody;
import com.kyc.service.SyncService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class SyncServiceImpl implements SyncService {
	@Autowired
	private Environment environment;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
    @Override
    public ResponseBean syncData(SyncRequestBody requestBody) {
       
    	ResponseBean response=new ResponseBean();
		
		if (!tokenvalidation.validateToken(requestBody.getToken())) {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return response;
		}
    	try {
            if (requestBody.getCustid() == null || requestBody.getBankcode() == null) {
            	response.setResponse("Missing 'custid' or 'bankcode' parameters");
                response.setErrorCode(errorcode.ERRORCODE);
            	
            	return response;
            }

            String dbUrl =environment.getProperty("spring.datasource.url");
            System.out.println("dbUrl>><<M<<"+dbUrl);

            // Extract IP address from dbUrl
            String urlPart = dbUrl.split("://")[1];  // Take the part after 'mysql://'
            String ipAddress = urlPart.split(":")[0];

            System.out.println("Received custid: " + requestBody.getCustid());
            System.out.println("Received bankcode: " + requestBody.getBankcode());

            // Construct URL using the IP address
            String urlString = "http://" + ipAddress + ":8090/test";
            System.out.println("urlString: " + urlString);

            // Convert the string URL to a URL object
            URL url = new URL(urlString);

            // Open the connection
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");

            String bodyContent = "{\"custid\": \"" + requestBody.getCustid() + "\", \"bankcode\": \"" + requestBody.getBankcode() + "\"}";

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = bodyContent.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder responseContent = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    responseContent.append(inputLine);
                }
                in.close();

                String responseJson = responseContent.toString();
                System.out.println("Response from external service: " + responseJson);

                // Return combined response
                if(responseJson.isEmpty()||responseJson=="") {
                	 response.setResponse("no data");
                     response.setErrorCode(errorcode.ERRORCODE);
                }else {
                	 response.setResponse("{\"data\": \"" + responseJson + "\"}");
                     response.setErrorCode(errorcode.SUCCESSCODE);
                }
               
                return response;
            } else {
            	
            	 response.setResponse("{\"error\": \"Failed to sync, server returned " + responseCode + "\"}");
                 response.setErrorCode(errorcode.ERRORCODE);
                 return response;
                
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setResponse("{\"error\": \"Failed to sync due to an exception: " + e.getMessage() + "\"}");
            response.setErrorCode(errorcode.ERRORCODE);
            return response;
            
        }
    }
}
