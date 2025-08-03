package com.kyc.service;

import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

public class ApiConsumer {

    public static void main(String[] args) {
        String username = "IA012692";
        String encryptedPassword = "U2FsdGVkX18Ab6Ox+ppx9vzRmmy8m/GHfSNEQcc08NNcq0ukGdfr/LOKiUh+mhOZ"; // Encrypted password
        String physicalWebIP = "10.42.119.53";
        String sftpIp = "10.42.119.11";

        // Decrypt password if needed (you can uncomment and implement this if decryption is necessary)
        // String decryptedPassword = decryptPassword(encryptedPassword);
        // if (decryptedPassword == null || decryptedPassword.isEmpty()) {
        //     System.out.println("Decryption failed. Exiting.");
        //     return;
        // }

        // In this case, you are using the plaintext password directly for testing
        String decryptedPassword = "SunilDubey##05032025"; // Using plaintext password (you can replace with decryptedPassword if needed)

        // Create the map for the request payload
        Map<String, String> sftpCredentialMap = new HashMap<>();
        sftpCredentialMap.put("username", username);
        sftpCredentialMap.put("password", decryptedPassword); // Using decrypted password
        sftpCredentialMap.put("sourceIp", physicalWebIP);
        String jsonBody = new Gson().toJson(sftpCredentialMap);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(jsonBody, headers);
        RestTemplate restTemplate = new RestTemplate();
        String url = "http://" + sftpIp + ":8090/External/ckycIndiaSftpConnecting";
        System.out.println("Sending request to URL: " + url);

        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
            System.out.println("Request Payload: " + jsonBody);
            System.out.println("HTTP Status Code: " + response.getStatusCode());
            System.out.println("Response from API: " + response.getBody());
            System.out.println("Response Headers: " + response.getHeaders());
            if (response.getStatusCode() == HttpStatus.OK) {
                if ("true".equals(response.getBody())) {
                    System.out.println("Request was successful.");
                } else {
                    System.out.println("Request failed with response: " + response.getBody());
                }
            } else {
                System.out.println("API call failed with status: " + response.getStatusCode());
            }
        } catch (Exception e) {
            // Handle exceptions
            System.out.println("Error during API call: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
