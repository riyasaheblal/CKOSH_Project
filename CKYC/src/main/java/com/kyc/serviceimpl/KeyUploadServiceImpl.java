package com.kyc.serviceimpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kyc.BankMasterentity.BankMaster;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;
import com.kyc.bankMasterRepository.BankMasterRepository;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.KeyResponse;
import com.kyc.model.KeysUploadRequest;
import com.kyc.model.MyProfileRequest;
import com.kyc.model.MyProfileResponse;
import com.kyc.service.KeyUploadService;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.util.LinkedMultiValueMap;

import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;

@Service
public class KeyUploadServiceImpl implements KeyUploadService {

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
	private UserLoginRepo userLoginRepo;
	@Value("${sftp.ip}")
	private String sftpIp;
	@Value("${destination.folder}")
	private String filePath;

	@Autowired
	private BankMasterRepository bankMasterRepository;

	@Override
	public ResponseBean keysUploadMethod(KeysUploadRequest request) {
		ResponseBean response = new ResponseBean();

		// String inCode = request.getInCode();
		String password = request.getPassword();
		String token = request.getToken();

		if (password != null && password.isEmpty()) {
			response.setMessage("Password not be null or empty");
			response.setErrorCode(errorcode.ERRORCODE);

			return response;
		}

		if (token != null && token.isEmpty()) {
			response.setMessage("Token not be null or empty");
			response.setErrorCode(errorcode.ERRORCODE);

			return response;
		}

		MultipartFile pfxFile = request.getPfxFile();

		if (tokenvalidation.validateToken(request.getToken())) {
			String userId = jwt.extractuserId(request.getToken());
			String bankCode = jwt.extractBankCode(request.getToken());

			String insCode = bankMasterRepository.findbybankshortname1(bankCode);

			UserMaster user = userRepo.findbyUserName(userId);

			if (user != null) {
				if (pfxFile != null && !pfxFile.isEmpty() && pfxFile.getOriginalFilename().endsWith(".pfx")) {
					try {

						String apiUrl = "http://" + sftpIp + ":8090/External/generateCertificate";

						// Create headers for the API request
						HttpHeaders headers = new HttpHeaders();
						headers.setContentType(MediaType.MULTIPART_FORM_DATA);

						// Create a MultiValueMap for the request body
						LinkedMultiValueMap<String, Object> requestBody = new LinkedMultiValueMap<>();

						ByteArrayResource fileResource = new ByteArrayResource(pfxFile.getBytes()) {
							@Override
							public String getFilename() {
								return pfxFile.getOriginalFilename();
							}
						};

						requestBody.add("pfxFile", fileResource);
						requestBody.add("password", password);
						requestBody.add("insCode", insCode);

						HttpEntity<LinkedMultiValueMap<String, Object>> httpEntity = new HttpEntity<>(requestBody,
								headers);

						RestTemplate restTemplate = new RestTemplate();
						ResponseEntity<String> apiResponse = restTemplate.postForEntity(apiUrl, httpEntity,
								String.class);

						// Get the response body as a JSON string
						String responseBody = apiResponse.getBody();

						// Parse the JSON response
						ObjectMapper objectMapper = new ObjectMapper();
						JsonNode rootNode = objectMapper.readTree(responseBody);

						// Extract individual fields
						String output = rootNode.path("output").asText();
						String publicKey = rootNode.path("publickey").asText();
						String alias = rootNode.path("alias").asText();

						if (output.equals("Password is incorrect")) {
							response.setMessage("Password is incorrect");
							response.setErrorCode(errorcode.ERRORCODE);
							return response;

						}

						byte[] decodedPublicKey = Base64.getDecoder().decode(publicKey);

						File directory = new File(filePath);
						if (!directory.exists()) {
							directory.mkdirs();
						}

						File cerFile = new File(directory, "publicKey.cer");

						if (cerFile.exists()) {
							boolean isDeleted = cerFile.delete(); // Delete the existing file
							if (isDeleted) {
								System.out.println("Existing publicKey.cer file deleted.");
							} else {
								System.out.println("Failed to delete the existing publicKey.cer file.");
								throw new IOException("Unable to delete existing file: " + cerFile.getAbsolutePath());
							}
						}

						try (FileOutputStream fos = new FileOutputStream(cerFile)) {
							fos.write(decodedPublicKey);
						}

						if (output.equals("new certificate generated") || output.equals("certificate already exists")) {
							int value = bankMasterRepository.updateAliasInBankMaster(alias, password, bankCode);

							if (value == 1) {
								System.out.println("Alias inserted successfully");
							} else {
								System.out.println("Failed to insert alias");
							}

						}

						response.setMessage("Certificate decoded successfully");
						response.setErrorCode(errorcode.SUCCESSCODE);

					} catch (IOException e) {
						response.setMessage("File upload failed due to an error.");
						response.setErrorCode(errorcode.ERRORCODE);
						e.printStackTrace();
					} catch (Exception e) {
						response.setMessage("Error occurred while calling external API.");
						response.setErrorCode(errorcode.ERRORCODE);
						e.printStackTrace();
					}
				} else {
					response.setMessage("File must not be empty and must end with .pfx.");
					response.setErrorCode(errorcode.ERRORCODE);
				}
			} else {
				response.setMessage("User not valid");
				response.setErrorCode(errorcode.ERRORCODE);
			}
		} else {
			System.out.println("Kindly ReLogin");
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}

		return response;
	}

}
