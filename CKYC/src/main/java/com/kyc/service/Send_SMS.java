//package com.kyc.service;
//
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.net.URI;
//import java.net.URLEncoder;
//import org.apache.http.HttpHost;
//import org.apache.http.client.config.RequestConfig;
//import org.apache.http.client.methods.HttpGet;
//import org.apache.http.impl.client.CloseableHttpClient;
//import org.apache.http.impl.client.HttpClients;
//import org.springframework.stereotype.Service;
///**
// *
// * @author shubham.k
// */
//@Service
//public class Send_SMS
//{
//    public boolean sendSms (String customer_name, String customer_mobileNo, String customer_ckyc_Number, String Bank_Name, String Bank_Brand_Name, String API_SenderID, String API_Username, String API_Password, String API_Endpoint) throws Exception
//    {
//    	boolean SMS_Status = false;
//    	String smsTemplate = "Dear " + customer_name + ", Your CKYC record number " + customer_ckyc_Number + " is registered with Central KYC registry by " + Bank_Name + ", in case of any clarification kindly contact your branch, Thank you for banking with us. " + Bank_Brand_Name;
//        String reqU = "https://hahttp2.myvfirst.com/smpp/sendsms?";
//        String stRemitterMobileNo = customer_mobileNo.replace("-", "").replace("+", "");
//        String stOTPParameters = "username=" + API_Username + "&password=" + API_Password + "&to=" + stRemitterMobileNo.trim() + "&from=" + API_SenderID + "&text=" + URLEncoder.encode(smsTemplate, "UTF-8");
//        String requestURL1 = reqU.concat(stOTPParameters);
//        System.out.println("URL: " + requestURL1);
//        String proxyHost = "10.1.24.97";
//        int proxyPort = 8080;
////        String proxyHost = "10.45.19.6";
////        int proxyPort = 3128;
//        HttpHost proxy = new HttpHost(proxyHost, proxyPort);
//        RequestConfig requestConfig = RequestConfig.custom().setProxy(proxy).build();
//        try (CloseableHttpClient httpClientSms = HttpClients.custom().setDefaultRequestConfig(requestConfig).build())
//        {
//        	HttpGet httpGet = new HttpGet(new URI(requestURL1));
//            try (BufferedReader in = new BufferedReader(new InputStreamReader(httpClientSms.execute(httpGet).getEntity().getContent())))
//            {
//            	String line;
//                StringBuilder response = new StringBuilder();
//                while ((line = in.readLine()) != null)
//                {
//                	response.append(line);
//                }
//                System.out.println("Response from server: " + response.toString());
//                if (response.toString().equals("Sent."))
//                {
//                	SMS_Status = true;
//                }
//                else
//                {
//                	SMS_Status = false;
//                }
//           }
//        }
//        catch (Exception e)
//        {
//        	System.out.println("Exception in sending message --" + e.getMessage());
//        	SMS_Status = false;
//        }
//		return SMS_Status;
//       }
//}
