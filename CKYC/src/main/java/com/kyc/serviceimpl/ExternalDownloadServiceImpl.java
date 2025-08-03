package com.kyc.serviceimpl;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import com.google.gson.Gson;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.*;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.*;
import javax.imageio.ImageIO;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import org.xml.sax.InputSource;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kyc.BankConfig.JdbcTemplateAcess;
import com.kyc.BankMasterentity.BankMaster;
import com.kyc.BankRepository.ExternalDownloadLogsRepo;
import com.kyc.Bankentity.ExternalDownloadLogs;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DownloadReportResponse;
import com.kyc.model.ExternalApiReq;
import com.kyc.model.ExternalDownloadPojo;
import com.kyc.model.ExternalDownloadRequest;
import com.kyc.model.ExternalPojo;
import com.kyc.model.OtpRequest;
import com.kyc.model.SendOtpreq;
import com.kyc.service.ExternalDownloadService;
import com.kyc.model.ExternalPojo;

@Service
public class ExternalDownloadServiceImpl implements ExternalDownloadService {

	@Autowired
	private Environment environment;
	@Autowired
	private ExternalServiceImpl serachService;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Value("${sftp.ip}")
	private String sftpIp;

	@Autowired
	private jwtutil jwt;
	@Autowired
	private ExternalDownloadLogsRepo downloadRepo;

	public DownloadReportResponse validateOtp(SendOtpreq request) {

		DownloadReportResponse response = new DownloadReportResponse();

		if (!tokenvalidation.validateToken(request.getToken())) {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return response;
		}
		// String url = "http://"+sftpIp+":8090/External/otpVersion3";

		// url to be used after otp ext live
		String url = "http://" + sftpIp + ":8090/External/sendOtp";

		BankMaster bank = serachService.findByBankMasterInstitution(request.getInsCode());

		OtpRequest jsonData = new OtpRequest(request.getOtp(), request.getRequestid(), request.getInsCode(),
				"ckycsearch.jks", "CersaiSignPublicKey.cer", bank.getAlias(), "password", bank.getKey_Password(),
				bank.getPhysicalWebIP());

		try {

			RestTemplate restTemplate = new RestTemplate();

			HttpHeaders headers = new HttpHeaders();
			headers.set("Content-Type", "application/json");

			// uncomment this after otp ext live
			headers.set("Authorization", serachService.getAuthorizationHeader());

			ObjectMapper objectMapper = new ObjectMapper();
			String jsonString = objectMapper.writeValueAsString(jsonData);
			System.out.println(jsonString + ".......");

			HttpEntity<String> requestEntity = new HttpEntity<>(jsonString, headers);

			ResponseEntity<String> responseFromApi = restTemplate.exchange(url, HttpMethod.POST, requestEntity,
					String.class);

			System.out.println("Response: " + responseFromApi.getBody());

			Map<String, String> dataResponse = readDownloadResponse1(responseFromApi.getBody());
			String status = "success";
			String userid = jwt.extractuserId(request.getToken());
			Timestamp timestamp = new Timestamp((new Date()).getTime());

//              if ("fail".equals(dataResponse.get("result"))) {
			if (responseFromApi.getBody().contains("fail")) {

				// response.setMessage(new Gson().toJson(dataResponse.get("result")));
				response.setMessage(responseFromApi.getBody());
				response.setErrorCode(errorcode.ERRORCODE);
				status = "fail";

				ExternalDownloadLogs downloadLogs = new ExternalDownloadLogs(request.getCkycNo(), timestamp, status,
						userid);
				downloadRepo.save(downloadLogs);

				return response;

			}

			JSONObject outerJson = new JSONObject(responseFromApi.getBody());
			String nestedOutputString = outerJson.getString("output"); // This is still a string

//              // Step 2: Parse the second-level JSON
//              JSONObject innerJson = new JSONObject(nestedOutputString);
//              String finalOutput = innerJson.getString("output");

			ExternalDownloadLogs downloadLogs = new ExternalDownloadLogs(request.getCkycNo(), timestamp, status,
					userid);
			downloadRepo.save(downloadLogs);

			// java.io.ByteArrayOutputStream baos =
			// createZipByteArray(request.getBankCode(), finalOutput, request.getCkycNo());
			// use the below line and commnet top line when otp based ext ser calls is live
			java.io.ByteArrayOutputStream baos = createZipByteArray(request.getBankCode(), dataResponse.get("output"),
					request.getCkycNo());
			byte[] byteArray = baos.toByteArray();
			response.setFileContent(byteArray);
			response.setFileName(extractCKYC_Number(dataResponse.get("output"))+".zip");
			System.out.println(" CKYC NUMBER =================================>"+extractCKYC_Number(dataResponse.get("output")));
			response.setMessage(responseFromApi.getBody());
			response.setErrorCode(errorcode.SUCCESSCODE);

		} catch (HttpServerErrorException e) {

			System.err.println("Error: Service Unavailable. Details: " + e.getResponseBodyAsString());

			String errorMessage = e.getResponseBodyAsString();

			JSONObject jsonObject = new JSONObject(errorMessage);

			String errorDetail = jsonObject.getString("Error");
			response.setMessage(errorDetail);
			response.setErrorCode(errorcode.ERRORCODE);

		} catch (RestClientException e) {
			// Handle other RestTemplate-related exceptions
			System.err.println("RestClientException occurred: " + e.getMessage());
			// Log or rethrow as needed

			response.setErrorCode(errorcode.ERRORCODE);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return response;

	}

	public Map<String, String> readDownloadResponse1(String jsonResponse) {
		Gson gson = new Gson();
		// Parse JSON into a Map object
		Map<String, String> responseMap = gson.fromJson(jsonResponse, Map.class);
		return responseMap;
	}

	public ByteArrayOutputStream createZipByteArray(String bankShortName, String response, String KYC_no)
			throws ParserConfigurationException {
		ByteArrayOutputStream baos = null;

		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			dbf.setValidating(false);

			// Generating file storage path dynamically
			String fileTempPath = environment.getProperty("storage.path") + bankShortName + "/External_download/"
					+ LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyyhhmmss")) + "/" + KYC_no;
			File storeLocation = new File(fileTempPath);
			if (!storeLocation.exists()) {
				storeLocation.mkdirs(); // Create directory if not exists
			}

			// Parsing the XML response
			Document doc = convertStringToXMLDocument(response);
			NodeList entries = doc.getElementsByTagName("*");

			StringBuilder nodeString = new StringBuilder();
			StringBuilder dataString = new StringBuilder();
			int imgcounter = 1;
			int pdfcounter = 1;

			// Processing each XML element
			for (int i = 0; i < entries.getLength(); i++) {
				Element element = (Element) entries.item(i);
				if (i != 0 && i != 1 && !element.getNodeName().equalsIgnoreCase("IMAGE")
						&& !element.getNodeName().equalsIgnoreCase("SEQUENCE_NO")
						&& !element.getNodeName().equalsIgnoreCase("IMAGE_TYPE")
						&& !element.getNodeName().equalsIgnoreCase("IMAGE_CODE")
						&& !element.getNodeName().equalsIgnoreCase("IMAGE_DATA")
						&& !element.getNodeName().equalsIgnoreCase("IMAGE_DETAILS")) {
					nodeString.append(element.getNodeName()).append(",");
					dataString.append(element.getTextContent()).append(",");
				} else if (element.getNodeName().equalsIgnoreCase("IMAGE")) {
					// Handling image or PDF data
					NodeList ImageNodeList = element.getChildNodes();
					Element ExtensionElement = (Element) ImageNodeList.item(1);
					Element ImageElement = (Element) ImageNodeList.item(5);

					if (ExtensionElement.getTextContent().equalsIgnoreCase("jpg")) {
						// Handling image processing
						byte[] imageByte = Base64.getDecoder().decode(ImageElement.getTextContent());
						ByteArrayInputStream bis = new ByteArrayInputStream(imageByte);
						BufferedImage image = ImageIO.read(bis);
						bis.close();
						File outputfile = new File(
								fileTempPath + "/Image_" + imgcounter + "." + ExtensionElement.getTextContent());
						ImageIO.write(image, ExtensionElement.getTextContent(), outputfile);
						imgcounter++;
					} else if (ExtensionElement.getTextContent().equalsIgnoreCase("pdf")) {
						// Handling PDF processing
						byte[] decodedBytes = Base64.getDecoder().decode(ImageElement.getTextContent());
						File file = new File(fileTempPath + "/PDF_" + pdfcounter + ".pdf");
						try (FileOutputStream fop = new FileOutputStream(file)) {
							fop.write(decodedBytes);
						}
						pdfcounter++;
					}
				}
			}

			// Writing customer data to CSV file in the desired format
			try (FileWriter writer = new FileWriter(fileTempPath + "/CustomerData.csv")) {
				// Write data in the format "nodeName - value"
				for (int i = 0; i < nodeString.toString().split(",").length; i++) {
					String nodeName = nodeString.toString().split(",")[i].trim();
					String dataValue = dataString.toString().split(",")[i].trim();
					writer.append(nodeName).append(" - ").append(dataValue).append("\n");
				}
			}

			// Creating ZIP file with all stored files
			baos = new ByteArrayOutputStream();
			try (ZipOutputStream zos = new ZipOutputStream(baos)) {
				for (File fileEntry : storeLocation.listFiles()) {
					try (FileInputStream fis = new FileInputStream(fileEntry);
							BufferedInputStream bis = new BufferedInputStream(fis)) {

						byte[] bytes = new byte[2048];
						zos.putNextEntry(new ZipEntry(fileEntry.getName()));
						int bytesRead;
						while ((bytesRead = bis.read(bytes)) != -1) {
							zos.write(bytes, 0, bytesRead);
						}
						zos.closeEntry();
					}
				}
			}

			// Cleanup: Delete all temporary files after zipping them
			Files.walk(Paths.get(storeLocation.getParent())).sorted(Comparator.reverseOrder()).map(Path::toFile)
					.forEach(File::delete);

		} catch (IOException ex) {
			// Logger.getLogger(ReadXML.class.getName()).log(Level.SEVERE, null, ex);
		}

		return baos;
	}

	public static Document convertStringToXMLDocument(String xmlString) {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		Document doc = null;
		try {
			xmlString = xmlString.trim();
			if (xmlString.startsWith("\uFEFF")) {
				xmlString = xmlString.substring(1); // Remove BOM if present
			}
			DocumentBuilder builder = factory.newDocumentBuilder();
			doc = builder.parse(new InputSource(new StringReader(xmlString)));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return doc;
	}

	public ResponseBean download(ExternalDownloadPojo request) {
		ResponseBean response = new ResponseBean();

		if (!tokenvalidation.validateToken(request.getToken())) {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return response;
		}

//		String url = "http://" + sftpIp + ":8090/External/downloadVersion3";

		// url to be used after otp ext live
		 String url = "http://"+sftpIp+":8090/External/externaldownload";
		BankMaster bank = serachService.findByBankMasterInstitution(request.getInsCode());
		ExternalDownloadRequest jsonData = new ExternalDownloadRequest(request.getCkycNo(), request.getAuthFactorType(),
				request.getAuthFactor(), request.getInsCode(), "ckycsearch.jks", "CersaiSignPublicKey.cer",
				bank.getAlias(), "password", bank.getKey_Password(), bank.getPhysicalWebIP());
		try {

			RestTemplate restTemplate = new RestTemplate();

			HttpHeaders headers = new HttpHeaders();
			headers.set("Content-Type", "application/json");

			// uncomment this after otp ext live
			 headers.set("Authorization",serachService.getAuthorizationHeader());

			ObjectMapper objectMapper = new ObjectMapper();
			String jsonString = objectMapper.writeValueAsString(jsonData);
			System.out.println(jsonString + ".......");

			HttpEntity<String> requestEntity = new HttpEntity<>(jsonString, headers);

			ResponseEntity<String> responseFromApi = restTemplate.exchange(url, HttpMethod.POST, requestEntity,
					String.class);

			String responseFromAPI = responseFromApi.getBody();
			System.out.println(responseFromAPI);
			if (responseFromAPI.contains("OTP has been sent to the registered mobile number")) {

				response.setResponse(responseFromAPI);
				response.setErrorCode(errorcode.SUCCESSCODE);
				return response;

			} else {
				response.setResponse(responseFromAPI);
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			}

		}

		catch (HttpServerErrorException e) {

			System.err.println("Error: Service Unavailable. Details: " + e.getResponseBodyAsString());

			String errorMessage = e.getResponseBodyAsString();

			JSONObject jsonObject = new JSONObject(errorMessage);

			String errorDetail = jsonObject.getString("Error");
			response.setResponse(errorDetail);
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		} catch (RestClientException e) {
			// Handle other RestTemplate-related exceptions
			System.err.println("RestClientException occurred: " + e.getMessage());
			// Log or rethrow as needed

			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;

	}
	
	
	
	  public static String extractCKYC_Number(String response) {
	        String ckycNo = "";
	        try {
	            // Your XML string
	            String xmlString = response;

	            // Convert String to InputStream
	            ByteArrayInputStream input = new ByteArrayInputStream(xmlString.getBytes("UTF-8"));

	            // Parse the XML string
	            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	            DocumentBuilder builder = factory.newDocumentBuilder();
	            Document doc = builder.parse(input);
	            doc.getDocumentElement().normalize();

	            // Get the CKYC_NO value
	             ckycNo = doc.getElementsByTagName("CKYC_NO").item(0).getTextContent();

	            // Print the CKYC_NO
	            System.out.println("CKYC_NO: " + ckycNo);
	          

	        } catch (Exception e) {
	            e.printStackTrace();
	        }  
	        return ckycNo;
	        
	    }

}
