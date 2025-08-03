package com.kyc.serviceimpl;

import java.util.concurrent.*;
import java.util.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kyc.BankRepository.AddCkycNoFileLogRepository;
import com.kyc.BankRepository.CkycCustomerRepositoryCustom;
import com.kyc.BankRepository.CkycDataRelatedCustomerRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.SUCFAILRES;

@Service
public class FileUploadService {

	@Autowired
	private Ckyc_customerRepository ckyc_customerRepository;
	@Autowired
	private CkycDataRelatedCustomerRepository ckycDataRelatedCustomerRepository;
	@Autowired
	private AddCkycNoFileLogRepository addCkycNoFileLogRepository;
	@Autowired
	private CKYCNoUpdateDaoImpl ckycNoUpdateDao;
	@Autowired
	private jwtutil jwt;
	@Autowired
	private Environment environment;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private CkycCustomerRepositoryCustom ckycdata;

//		ExecutorService executorService = Executors.newFixedThreadPool(10); // Create a thread pool
	
	// Method to process the uploaded file
	public ResponseBean processFileUpload(MultipartFile file, String token) {
		ResponseBean response = new ResponseBean();
		List<String> listUpdate = new ArrayList<>();
		List<String> noUpdate = new ArrayList<>();
		String bankCode = jwt.extractBankCode(token);
		System.out.println("BankCode::   "+bankCode);
		if(tokenvalidation.validateToken(token)) {
		try {

			String bankShortName =jwt.extractBankCode(token);
			System.out.println("FileUploadService.processFileUpload() :: "+ bankShortName);
			String fileName = file.getOriginalFilename();
			String fileExtension = getFileExtension(fileName);
			String fileNameWithTimestamp = getFileNameWithTimestamp(fileName, fileExtension);
			System.out.println("fileNameWithTimestamp:: "+fileNameWithTimestamp);
			int limit = getCkycBulkLimit(bankShortName);
			System.out.println("limit:: "+limit);
			int validationResult = checkFileEntries(file, limit);
			System.out.println("validationResult:: "+validationResult);
			if (validationResult == -1 || validationResult > 1000) {
				response.setMessage("Invalid file data");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			}

			// Save file to disk
			saveFileToDisk(file, bankShortName, fileNameWithTimestamp);
			int insert = 0;
			Timestamp timestamp = new Timestamp(System.currentTimeMillis());
			insert = addCkycNoFileLogRepository.insertFileUploadData(fileNameWithTimestamp, timestamp);
			//	insert = ckycNoUpdateDao.insertFileUploadData(bankShortName, fileNameWithTimestamp);
			// Process file content (assuming it's a text file)
//			List<String> lines = readFileContent(file);
//			for (String line : lines) {
//				String[] parts = line.split("\\|");
//				String customerId = parts[0];
//				String ckycNumber = parts[1];
//				System.out.println("   customerId::"+customerId +"       ckycNumber::"+ ckycNumber);
//				if (ckycNumber.length() == 14 && !ckycNumber.contains("|")) {
//					int updateResult =	ckyc_customerRepository.updateCKYCNoCustomerId(ckycNumber, customerId);
//					//	int updateResult = 	ckycNoUpdateDao.updateCKYCNoCustomerId(customerId, ckycNumber,bankShortName);
//					System.out.println("updateResult for 14:: "+updateResult);
//					if (updateResult == 0) {
//						updateResult=	ckycDataRelatedCustomerRepository.updateCKYCNoLegalCustomerId(ckycNumber, customerId);
//						//	updateResult = ckycNoUpdateDao.updateCKYCNoLegalCustomerId(customerId, ckycNumber,bankShortName);
//						System.out.println("updateResult ==0 :: "+updateResult);
//
//					}
//					if (updateResult > 0) {
//						listUpdate.add(customerId);
//					} else {
//						noUpdate.add(customerId);
//					}
//				}
//			}
			
			
			ExecutorService executorService = Executors.newFixedThreadPool(10); // Create a thread pool 
			List<Future<?>> futures = new ArrayList<>();

			List<String> lines = readFileContent(file);
			for (String line : lines) {
			    futures.add(executorService.submit(() -> {
			        String[] parts = line.split("\\|");
			        String customerId = parts[0];
			        String ckycNumber = parts[1];

			        if (ckycNumber.length() == 14 && !ckycNumber.contains("|")) {
			            int updateResult = ckycdata.updateCKYCNoCustomerId(bankCode, ckycNumber, customerId);
			            if (updateResult == 0) {
			                updateResult = ckycdata.updateCKYCNoLegalCustomerId(bankCode, ckycNumber, customerId);
			            }
			            if (updateResult > 0) {
			                synchronized (listUpdate) { // Ensure thread safety
			                    listUpdate.add(customerId);
			                }
			            } else {
			                synchronized (noUpdate) { // Ensure thread safety
			                    noUpdate.add(customerId);
			                }
			            }
			        }
			    }));
			}

			// Wait for all tasks to finish before shutdown
			for (Future<?> future : futures) {
			    try {
			        future.get(); // Ensures task completion
			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			}

			executorService.shutdown();
			try {
			    if (!executorService.awaitTermination(10, TimeUnit.SECONDS)) {
			        executorService.shutdownNow();
			    }
			} catch (InterruptedException e) {
			    executorService.shutdownNow();
			}

	
			// Save update count to database
			int dataNotUpdated = lines.size() - listUpdate.size();
			System.out.println("dataNotUpdated:: "+dataNotUpdated);
			int updateAgain = 0;
			int total1 = lines.size();
			System.out.println("total1:: "+total1);
			int pass1 = listUpdate.size();
			System.out.println("pass1:: "+pass1 +"..........................."+ String.valueOf(pass1));
			int fail1 = dataNotUpdated;
			System.out.println("fail1:: "+fail1);
			System.out.println("fileName:: "+fileName);
			updateAgain = addCkycNoFileLogRepository.updateFileUploadDataCountDetails(String.valueOf(pass1), String.valueOf(fail1), String.valueOf(total1),fileNameWithTimestamp);
			//updateAgain = ckycNoUpdateDao.updateFileUploadDataCountDetails(fileNameWithTimestamp, String.valueOf(pass1), String.valueOf(fail1), String.valueOf(total1),bankShortName);
			System.out.println("updateAgain::: "+updateAgain);
			response.setMessage("File uploaded and processed successfully");
			response.setErrorCode(errorcode.SUCCESSCODE);
			SUCFAILRES sucre=new SUCFAILRES();
			sucre.setSuccess(pass1);
			sucre.setFailed(fail1);
			sucre.setTotal(total1);
			sucre.setFailedCIF(noUpdate);
			response.setResponse(sucre);
		} catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occurred during file processing: " + e.getMessage());
			response.setErrorCode(errorcode.ERRORCODE);
		}

		}	 else {
				System.out.println("Token validation failed. User not authenticated.");
				response.setMessage(errorcode.reLoginMsg);
				response.setErrorCode(errorcode.unAuthenticated);


			}
		return response;
	}

	// Method to get file extension
	private String getFileExtension(String fileName) {
		int lastIndex = fileName.lastIndexOf(".");
		return fileName.substring(lastIndex);
	}

	// Method to generate file name with timestamp
	private String getFileNameWithTimestamp(String fileName, String extension) {
		String timeStamp = String.valueOf(System.currentTimeMillis());
		String fileNameWithoutExtension = fileName.substring(0, fileName.lastIndexOf("."));
		return fileNameWithoutExtension + "_" + timeStamp + extension;
	}

	// Method to save file to disk
	private void saveFileToDisk(MultipartFile file, String bankShortName, String fileName) throws IOException {
		String uploadFolder =  environment.getProperty("storage.path") + bankShortName + "/bulk_add_ckyc_number/";
		System.out.println("uploadFolder :: "+uploadFolder);
		File targetFile = new File(uploadFolder);
		if (!targetFile.exists()) {
			targetFile.mkdirs();
			System.out.println("Created dir at "+ uploadFolder);
		}

		FileOutputStream outStream = new FileOutputStream(uploadFolder + "/" + fileName);
		outStream.write(file.getBytes());
		outStream.close();
	}

	// Method to read file content
	private List<String> readFileContent(MultipartFile file) throws IOException {
		List<String> lines = new ArrayList<>();
		BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));
		String line;
		while ((line = reader.readLine()) != null) {
			lines.add(line);
		}
		return lines;
	}

	// Method to check file entries (you can implement more detailed validation here)
	private int checkFileEntries(MultipartFile file, int limit) {
		int returnInt = 0;
		BufferedReader reader = null;
		InputStream fileContent = null;
		try {
			fileContent = file.getInputStream();
			reader = new BufferedReader(new InputStreamReader(fileContent));

			String line;
			List<String> listOfStrings = new ArrayList<>();

			// Read file line by line
			while ((line = reader.readLine()) != null) {
				listOfStrings.add(line);
			}

			// Check the number of entries in the file
			int length = listOfStrings.size();

			// If file has more entries than allowed by the bulk limit, return the size
			if (length > limit) {
				returnInt = length; // Exceeds the allowed limit
				System.out.println("returnInt:: "+returnInt);
			} else {
				boolean valid = true; // Flag to check if the file is valid
				String[] array = listOfStrings.toArray(new String[0]);
				for (String str : array) {
					String[] tempList = str.split("\\|");
					String customerId = tempList[0];
					String ckycNumber = tempList[1];

					// Validation for CKYC number and Customer ID
					if (ckycNumber.length() != 14 || ckycNumber.contains("|") || customerId.contains("|")) {
						valid = false; // Invalid data found
						returnInt = -1; // Return -1 to indicate invalid file format
						break;
					}
				}

				if (valid) {
					returnInt = 0; // Return 0 to indicate the file is valid
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			returnInt = -1; // Return -1 in case of error or invalid data
		} finally {
			try {
				if (reader != null) reader.close();
				if (fileContent != null) fileContent.close();
			} catch (IOException e) {				
				e.printStackTrace();
			}
		}

		return returnInt;
	}


	// Method to get the bulk limit (could be from database or config)
	private int getCkycBulkLimit(String bankShortName) {
		int limit = 0;
		try {
			limit = ckycNoUpdateDao.getCkyc_bulk_limit(bankShortName); // Fetch the bulk limit from the DB
		} catch (Exception e) {
			e.printStackTrace();
		}
		return limit;
	}

}

