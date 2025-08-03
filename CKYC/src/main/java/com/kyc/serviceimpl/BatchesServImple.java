package com.kyc.serviceimpl;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import java.nio.file.Path;
import java.nio.file.FileSystems;
import java.nio.file.Files;

import com.kyc.BankMasterentity.ResponseStage0Logs;
import com.kyc.BankRepository.Batch_Details_Repo;
import com.kyc.BankRepository.ResStage1LogsRepo;
import com.kyc.BankRepository.ResponseUploadlogsRepo;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.BatchDetails;
import com.kyc.Bankentity.ResponseStage1Logs;
import com.kyc.Bankentity.ResponseUploadlogs;
import com.kyc.Bankentity.UserMaster;
import com.kyc.bankMasterRepository.BankMasterRepository;
import com.kyc.bankMasterRepository.ResponseStage0LogsRepo;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.BatchCount;
import com.kyc.model.BatchCount1;
import com.kyc.model.BatchesDao;
import com.kyc.model.DateUpdateResponse;
import com.kyc.model.DownloadResponseOne;
import com.kyc.model.GetBatchesRes;
import com.kyc.model.GetBatchesRes1;
import com.kyc.utility.jsonExtractor;
import org.springframework.http.*;

@Service
public class BatchesServImple {
	@Autowired
	private Environment environment;
	@Autowired
	private tokenValidator tokenValid;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private jwtutil jwtutil;
	@Autowired
	private ResStage1LogsRepo response1Repo;
	@Autowired
	private Batch_Details_Repo BatcheRepo;
	@Autowired
	private ResponseUploadlogsRepo res1logs;
	@Autowired
	private BankMasterRepository bankMasterRepository;
	@Autowired
	private UserLoginRepo repo;

	private final ResponseStage0LogsRepo responseStage0LogsRepo;

	public BatchesServImple(ResponseStage0LogsRepo responseStage0LogsRepo) {
		super();
		this.responseStage0LogsRepo = responseStage0LogsRepo;
	}

	public ResponseBean getBatches(Map<String, String> body) {

		ResponseBean response = new ResponseBean();
		if (!tokenValid.validateToken(body.get("token"))) {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return response;
		}
		if (body.get("type").equals("1")) {
			return getBatchesById(body);
		}
		String bankName = jwtutil.extractBankCode(body.get("token"));
		System.out.println(environment.getProperty("storage.path") + bankName);
		String RES1_File_Path = environment.getProperty("storage.path") + bankName + "/Response_stage1/" + "success/";
		String Periodic_path = environment.getProperty("storage.path") + bankName + "/Periodic_reponse/";

		List<List<String>> finallist = new ArrayList<>();
		String[] file_List_Array = checkRES1FileExistence(RES1_File_Path);
		List<String> list_Succes_File;
		List<String> periodic_list_Succes_File;
		if (file_List_Array != null) {
			list_Succes_File = Arrays.asList(file_List_Array);
		} else {
			System.out.println("Directory does not exist or is not accessible.");
			list_Succes_File = new ArrayList<>();
		}

		String[] periodicFileList = checkRES1FileExistence(Periodic_path);
		if (periodicFileList != null) {
			periodic_list_Succes_File = Arrays.asList(periodicFileList);
		} else {
			System.out.println("Directory does not exist or is not accessible.");
			periodic_list_Succes_File = new ArrayList<>();
		}

		List DB_Entries_Res1 = Arrays.asList(response1Repo.findAllResponseFileNames());

		System.out.println(DB_Entries_Res1 + ">>>" + list_Succes_File);

		// List DB_Entries_perodic =
		// Arrays.asList(response1Repo.findAllResponseFileNames()); make changes once
		// table is ready
		Pageable pageable = PageRequest.of(Integer.parseInt(body.get("start")), Integer.parseInt(body.get("length")));
		Page<BatchDetails> batchDetailsList = BatcheRepo.getDetailsInDesc(pageable);
		long count = BatcheRepo.count();
		List<GetBatchesRes> getBatchesResList = new ArrayList<>();
		batchDetailsList.stream().forEach(batchDetails -> {

			GetBatchesRes getBatchesRes = new GetBatchesRes();

			String id = batchDetails.getId().toString();
			String Batch_id = batchDetails.getBatchId();
			String Zip_File_Name = batchDetails.getZipFileName();

			getBatchesRes.setZipFiles(Zip_File_Name.substring(Zip_File_Name.lastIndexOf("/") + 1));
			getBatchesRes.setBatch(Batch_id);
			getBatchesRes.setCreatedOn(batchDetails.getCreatedAt());
			getBatchesRes.setUpdatedBy(batchDetails.getCreatedBy());

			if (list_Succes_File.stream().anyMatch(filename -> filename.contains(Batch_id))
					&& DB_Entries_Res1.stream().anyMatch(entry -> entry.toString().contains(Batch_id))) {
				getBatchesRes.setResponseProcessed("true");
				getBatchesRes.setResponseUploaded("true");
			}

			else if (!list_Succes_File.stream().anyMatch(filename -> filename.contains(Batch_id))
					&& DB_Entries_Res1.stream().anyMatch(entry -> entry.toString().contains(Batch_id))) {
				getBatchesRes.setResponseProcessed("false");
				getBatchesRes.setResponseUploaded("true");
			} else if (list_Succes_File.stream().anyMatch(filename -> filename.contains(Batch_id))
					&& !DB_Entries_Res1.stream().anyMatch(entry -> entry.toString().contains(Batch_id))) {
				getBatchesRes.setResponseProcessed("true");
				getBatchesRes.setResponseUploaded("false");
			} else if (!list_Succes_File.stream().anyMatch(filename -> filename.contains(Batch_id))
					&& !DB_Entries_Res1.stream().anyMatch(entry -> entry.toString().contains(Batch_id))) {
				getBatchesRes.setResponseProcessed("false");
				getBatchesRes.setResponseUploaded("false");
			}
			getBatchesResList.add(getBatchesRes);
		});

		BatchCount batchCount = new BatchCount(getBatchesResList, count);

		response.setResponse(batchCount);

		return response;
	}

	public ResponseBean getBatchesById(Map<String, String> body) {

		ResponseBean response = new ResponseBean();

		String bankName = jwtutil.extractBankCode(body.get("token"));
		System.out.println(environment.getProperty("storage.path") + bankName);
		String RES1_File_Path = environment.getProperty("storage.path") + bankName + "/Response_stage1/" + "success/";
		String Periodic_path = environment.getProperty("storage.path") + bankName + "/Periodic_reponse/";

		List<List<String>> finallist = new ArrayList<>();
		System.out.println(RES1_File_Path+" :RES1_File_Path");
		String[] file_List_Array = checkRES1FileExistence(RES1_File_Path);
		List<String> list_Succes_File;
		List<String> periodic_list_Succes_File;
		if (file_List_Array != null) {
			list_Succes_File = Arrays.asList(file_List_Array);
		} else {
			System.out.println("Directory does not exist or is not accessible.");
			list_Succes_File = new ArrayList<>();
		}

		String[] periodicFileList = checkRES1FileExistence(Periodic_path);
		if (periodicFileList != null) {
			periodic_list_Succes_File = Arrays.asList(periodicFileList);
		} else {
			System.out.println("Directory does not exist or is not accessible.");
			periodic_list_Succes_File = new ArrayList<>();
		}

		List DB_Entries_Res1 = Arrays.asList(response1Repo.findAllResponseFileNames());

		System.out.println(DB_Entries_Res1 + ">>>" + list_Succes_File);

		// List DB_Entries_perodic =
		// Arrays.asList(response1Repo.findAllResponseFileNames()); make changes once
		// table is ready
//		       Pageable pageable = PageRequest.of( Integer.parseInt( body.get("start")) ,Integer.parseInt( body.get("length")));
//		       Page<BatchDetails> batchDetailsList =     BatcheRepo.findAll(pageable);
		String BatchId = body.get("batchId");
		BatchDetails batchDetails = null;
		if (BatchId.length() == 5) {
			batchDetails = BatcheRepo.getBatchdetails(body.get("batchId"));
		} else {
			batchDetails = BatcheRepo.getBatchProcessingDate(body.get("batchId"));
		}

		List<GetBatchesRes> getBatchesResList = new ArrayList<>();

		GetBatchesRes getBatchesRes = new GetBatchesRes();

		String id = batchDetails.getId().toString();
		String Batch_id = batchDetails.getBatchId();
		String Zip_File_Name = batchDetails.getZipFileName();

		getBatchesRes.setZipFiles(Zip_File_Name.substring(Zip_File_Name.lastIndexOf("/") + 1));
		getBatchesRes.setBatch(Batch_id);
		getBatchesRes.setCreatedOn(batchDetails.getCreatedAt());
		getBatchesRes.setUpdatedBy(batchDetails.getCreatedBy());

		if (list_Succes_File.stream().anyMatch(filename -> filename.contains(Batch_id))
				&& DB_Entries_Res1.stream().anyMatch(entry -> entry.toString().contains(Batch_id))) {
			getBatchesRes.setResponseProcessed("true");
			getBatchesRes.setResponseUploaded("true");
		}

		else if (!list_Succes_File.stream().anyMatch(filename -> filename.contains(Batch_id))
				&& DB_Entries_Res1.stream().anyMatch(entry -> entry.toString().contains(Batch_id))) {
			System.out.println(list_Succes_File+ "list_Succes_File");
			
			getBatchesRes.setResponseProcessed("false");
			getBatchesRes.setResponseUploaded("true");
		} else if (list_Succes_File.stream().anyMatch(filename -> filename.contains(Batch_id))
				&& !DB_Entries_Res1.stream().anyMatch(entry -> entry.toString().contains(Batch_id))) {
			getBatchesRes.setResponseProcessed("true");
			getBatchesRes.setResponseUploaded("false");
		} else if (!list_Succes_File.stream().anyMatch(filename -> filename.contains(Batch_id))
				&& !DB_Entries_Res1.stream().anyMatch(entry -> entry.toString().contains(Batch_id))) {
			getBatchesRes.setResponseProcessed("false");
			getBatchesRes.setResponseUploaded("false");
		}
		getBatchesResList.add(getBatchesRes);

		BatchCount batchCount = new BatchCount(getBatchesResList, 1);

		response.setResponse(batchCount);
		return response;

	}

	public static String[] checkRES1FileExistence(String directoryPath) {
		System.out.println(directoryPath+" directoryPath");
		File directory = new File(directoryPath);
		if (directory.exists() && directory.isDirectory()) {
			File[] files = directory.listFiles();
			List<String> fileList = new ArrayList<>();
			for (File file : files) {
				fileList.add(file.getName());
			}
			return fileList.toArray(new String[0]);
		} else {
			return null;
		}
	}

	public ResponseBean uploadRes1(MultipartFile file, String token, String type) {
		ResponseBean response = new ResponseBean();

		if (tokenValid.validateToken(token)) {
			String fileName = file.getOriginalFilename();
			String username = jwtutil.extractuserId(token);
			String bankName = jwtutil.extractBankCode(token);
			String ext = fileName.substring((fileName.lastIndexOf('.') + 1));
			if (ext.equals("txt")) {
				if (res1logs.getExistingFile(fileName) != null) {
					response.setMessage("This File Already Exists!");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {

					Date d = new Date();
					Timestamp t = new Timestamp(d.getTime());
					ResponseUploadlogs resupload = new ResponseUploadlogs(fileName, t, username);
					res1logs.save(resupload);

					String uploadFolder = "";
					if (type.equals("1")) {
						uploadFolder = environment.getProperty("storage.path") + bankName + "/Response_stage1/";
					} else if (type.equals("2")) {
						uploadFolder = environment.getProperty("storage.path") + bankName + "/Periodic_reponse/";
					}

					File uploadFolderFile = new File(uploadFolder);
					if (!uploadFolderFile.exists())
						uploadFolderFile.mkdir();

					String filePath = uploadFolder + fileName;
					File destinationFile = new File(filePath);

					try {
						// Save the file content to the destination file
						file.transferTo(destinationFile);
						response.setMessage("File uploaded successfully");
					} catch (IOException e) {
						e.printStackTrace();
						response.setMessage("File upload failed due to server error.");
						response.setErrorCode(errorcode.ERRORCODE);
					}
				}
			} else {
				response.setMessage("This file type is not allowed");
				response.setErrorCode(errorcode.ERRORCODE);
			}

		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	public ResponseBean downloadBatch(String token, String batchId) {
		ResponseBean response = new ResponseBean();

		if (tokenValid.validateToken(token)) {
			System.out.println(batchId);
			BatchDetails batchDetails = BatcheRepo.getBatchdetails(batchId);

			String[] fname = new String[10];
			String filePathDb = "";

			String file_name = batchDetails.getZipFileName();
			filePathDb = file_name;
			fname = file_name.split("\\/");
			String fileName = fname[fname.length - 1];
			File zipFile = new File(filePathDb);

			if (!zipFile.exists()) {
//                	 response.setResponse( ResponseEntity.status(HttpStatus.NOT_FOUND)
//                        );
				response.setMessage("File not found");
				response.setErrorCode(errorcode.fileNotFound);
//                	 return response;
			} else {
				try (FileInputStream fis = new FileInputStream(zipFile)) {
					byte[] fileContent = fis.readAllBytes();

					HttpHeaders headers = new HttpHeaders();
					headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + zipFile.getName() + "\"");
					headers.add(HttpHeaders.CONTENT_TYPE, "application/zip");
					response.setResponse(ResponseEntity.ok().headers(headers).body(fileContent));

				} catch (IOException e) {
					e.printStackTrace();
					response.setResponse(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							.body(("Error while processing file: " + e.getMessage()).getBytes()));

					response.setErrorCode(errorcode.ERRORCODE);
				}
			}
			System.out.println(filePathDb + "...." + fileName);

		} else {

			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	public ResponseBean getBatches1(BatchesDao body) {
		ResponseBean response = new ResponseBean();

		// Pageable pageable = PageRequest.of(Integer.parseInt(body.getStart()),
		// Integer.parseInt(body.getLength()));

		List<GetBatchesRes1> batchList = new ArrayList<>();

		if (!tokenValid.validateToken(body.getToken())) {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return response;
		}

		String bankName = jwtutil.extractBankCode(body.getToken());

		if (body.getType().equals("2")) { // fetch all data
			Pageable pageable = PageRequest.of(Integer.parseInt(body.getStart()), Integer.parseInt(body.getLength()));

			Page<BatchDetails> batchDetailsList = BatcheRepo.getDetailsInDesc(pageable);

			long count = batchDetailsList.getTotalElements();

			for (BatchDetails b : batchDetailsList) {

				String batchId = b.getBatchId();
				String insId = b.getInstitutionId();

				// get record in batches
				String recordInBatches = responseStage0LogsRepo.getRecordInBatches(bankName);

				String res = responseStage0LogsRepo.getResponseStage0Details(bankName, batchId, insId);
				String res1 = responseStage0LogsRepo.getResponseStage1Details(bankName, batchId, insId);

				String Response_Stage_1_File_Name = responseStage0LogsRepo.getResponseStage1FileName(bankName, batchId,
						insId);

				GetBatchesRes1 batchResponse = new GetBatchesRes1();
				batchResponse.setBatch(b.getBatchId());
				String zipFileName = b.getZipFileName();
				batchResponse.setZipFileName(zipFileName.substring(zipFileName.lastIndexOf("/") + 1));
				batchResponse.setCreatedOn(b.getCreatedAt());
				batchResponse.setUpdatedBy(b.getCreatedBy());
				batchResponse.setResponse0Content(res);
				batchResponse.setResponse1Content(res1);
				batchResponse.setTextFileName(Response_Stage_1_File_Name);
				if (recordInBatches.equals("100")) {
					batchResponse.setRecordInBatchesFlag("Y");
				} else {
					batchResponse.setRecordInBatchesFlag("N");
				}

				batchList.add(batchResponse);
			}

			BatchCount1 batchCount = new BatchCount1();
			batchCount.setCount(count);
			batchCount.setData(batchList);
			response.setResponse(batchCount); // Assuming ResponseBean supports lists
			response.setErrorCode(errorcode.SUCCESSCODE);
		} else if (body.getType().equals("1")) {
			BatchDetails batchDetailsList = BatcheRepo.getBatchdetails(body.getBatchNo());

			String batchId = batchDetailsList.getBatchId();
			String insId = batchDetailsList.getInstitutionId();

			String res = responseStage0LogsRepo.getResponseStage0Details(bankName, batchId, insId);
			// String response0Content = res.getResponseStage0FileContent();

			String res1 = responseStage0LogsRepo.getResponseStage1Details(bankName, batchId, insId);

			GetBatchesRes1 batchResponse = new GetBatchesRes1();
			batchResponse.setBatch(batchDetailsList.getBatchId());
			String zipFileName = batchDetailsList.getZipFileName();
			batchResponse.setZipFileName(zipFileName.substring(zipFileName.lastIndexOf("/") + 1));
			batchResponse.setCreatedOn(batchDetailsList.getCreatedAt());
			batchResponse.setUpdatedBy(batchDetailsList.getCreatedBy());
			batchResponse.setResponse0Content(res);
			batchResponse.setResponse1Content(res1);

			batchList.add(batchResponse);

			BatchCount1 batchCount = new BatchCount1();
			batchCount.setCount(1);
			batchCount.setData(batchList);
			response.setResponse(batchCount); // Assuming ResponseBean supports lists
			response.setErrorCode(errorcode.SUCCESSCODE);

		} else {
			response.setMessage("Invalid Type");
			response.setErrorCode(errorcode.ERRORCODE);
		}

		return response;
	}

	public ResponseBean downloadResponseOne(DownloadResponseOne request) {
		String batch_Id = request.getBatchId();
		// int id = request.getId();

		ResponseBean response = new ResponseBean();

		if (tokenValid.validateToken(request.getToken())) {
			String userId = jwtutil.extractuserId(request.getToken());
			String bankName = jwtutil.extractBankCode(request.getToken());
			System.out.println("User ID: " + userId);

			UserMaster user = repo.findbyUserName(userId);

			if (user != null) {
				try {

					BatchDetails batchDetailsList = BatcheRepo.getBatchdetails(batch_Id);

					if (batchDetailsList == null) {
						response.setMessage("Invalid batch id");
						response.setErrorCode(errorcode.ERRORCODE);

						//return ResponseEntity.status(HttpStatus.OK).body(response);
						return response;
					}

					String batchId = batchDetailsList.getBatchId();
					String insId = batchDetailsList.getInstitutionId();
					// Fetch file path and name from database using the request ID
					String Response_Stage_1_File_Path = responseStage0LogsRepo.getResponseStage1FilePath(bankName,
							batchId, insId);
					String Response_Stage_1_File_Name = responseStage0LogsRepo.getResponseStage1FileName(bankName,
							batchId, insId);

					if (Response_Stage_1_File_Path == null && Response_Stage_1_File_Name == null) {
						response.setMessage("File is not present");
						response.setErrorCode(errorcode.ERRORCODE);
						//return ResponseEntity.status(HttpStatus.OK).body(response);
						return response;
					}

					Path pathWithTxt = Paths.get(Response_Stage_1_File_Path + Response_Stage_1_File_Name);
					Path pathWithoutTxt = Paths
							.get(Response_Stage_1_File_Path + Response_Stage_1_File_Name.replace(".txt", ""));
					String filePathWithFileName = null;

					if (Files.exists(pathWithTxt)) {
						filePathWithFileName = Response_Stage_1_File_Path + Response_Stage_1_File_Name;

					} else if (Files.exists(pathWithoutTxt)) {
						filePathWithFileName = Response_Stage_1_File_Path
								+ Response_Stage_1_File_Name.replace(".txt", "");

					} else {
						System.out.println("File does NOT exist in the specified path.");
					}

					if (filePathWithFileName == null || filePathWithFileName.isEmpty()) {
						response.setMessage("File is not present");
						response.setErrorCode(errorcode.ERRORCODE);
						//return ResponseEntity.status(HttpStatus.OK).body(response);
						return response;
					}
					Path path = Path.of(filePathWithFileName);
					File file = path.toFile();

					if (!file.exists() || !file.isFile()) {
						response.setMessage("File not found at: " + filePathWithFileName);
						response.setErrorCode(errorcode.ERRORCODE);
						//return ResponseEntity.status(HttpStatus.OK).body(response);
						return response;
					}

//					byte[] fileContent = Files.readAllBytes(path);
//
//					HttpHeaders headers = new HttpHeaders();
//					headers.add(HttpHeaders.CONTENT_TYPE, "application/octet-stream");
//					headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"");
//					System.out.println("code execute successfully");
//					return ResponseEntity.ok().headers(headers).body(fileContent);
					
					
					
					byte[] fileContent = Files.readAllBytes(path);

					HttpHeaders headers = new HttpHeaders();
					headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"");
					headers.add(HttpHeaders.CONTENT_TYPE, "application/text");
					response.setResponse(ResponseEntity.ok().headers(headers).body(fileContent));
			//		return ResponseEntity.ok().headers(headers).body(fileContent);

				} catch (IOException e) {
					e.printStackTrace(); // Log the error for debugging
					response.setMessage("Error reading the file: " + e.getMessage());
					response.setErrorCode(errorcode.ERRORCODE);
					//return ResponseEntity.status(HttpStatus.OK).body(response);
					return response;
				}
			} else {
				response.setMessage("User is not valid");
				response.setErrorCode(errorcode.ERRORCODE);
				//return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
				return response;
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			//return ResponseEntity.status(HttpStatus.OK).body(response);
			return response;
		}
		return response;
		
	}

	public ResponseBean batchesDateUpdate(String token, String batchId) {
		// String batch_Id = request.getBatchId();

		ResponseBean response = new ResponseBean();

		if (tokenValid.validateToken(token)) {
			String userId = jwtutil.extractuserId(token);
			String bankName = jwtutil.extractBankCode(token);
			System.out.println("User ID: " + userId);

			UserMaster user = repo.findbyUserName(userId);

			if (user != null) {

				BatchDetails batchDetailsList = BatcheRepo.getBatchdetails(batchId);

				String zipFilePath = batchDetailsList.getZipFileName();

				boolean zipExists = checkZipFileExistence(zipFilePath);

				// String fileName = zipFilePath.substring(zipFilePath.lastIndexOf("/") + 1);
				if (zipExists == true) {
					BatchDetails b = renameZip(token, batchId);
					
					DateUpdateResponse d = new DateUpdateResponse();
					String updatedZipFileName = b.getZipFileName();
					
					System.out.println("updatedZipFileName ==> "+updatedZipFileName);
					
					String u = updatedZipFileName.substring(updatedZipFileName.lastIndexOf("\\") + 1);

					//d.setUpdatedZipFileName(b.getZipFileName());
					renameTRGFile(zipFilePath.replace(".zip", ".trg"));

					response.setResponse(u);
					response.setMessage("Date update sucessfully");
					response.setErrorCode(0);
					return response;

				} else {
					response.setMessage("Batch File Not Found");
					response.setErrorCode(errorcode.ERRORCODE);
					return response;
				}

			} else {
				response.setMessage("User is not valid");
				response.setErrorCode(errorcode.ERRORCODE);
				return response;
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return response;
		}
	}

	public static boolean checkZipFileExistence(String filePath) {
		File file = new File(filePath);
		return file.exists();
	}

	private static String replaceDatePart(String entryName, String currentDate) {
		String[] parts = entryName.split("_");
		for (int i = 0; i < parts.length; i++) {
			if (parts[i].matches("\\d{2}\\d{2}\\d{4}.*")) {
				parts[i] = currentDate + parts[i].substring(8);
			}
		}
		StringBuilder newEntryName = new StringBuilder();
		for (int i = 0; i < parts.length; i++) {
			if (i > 0) {
				newEntryName.append("_");
			}
			newEntryName.append(parts[i]);
		}
		return newEntryName.toString();
	}

	public BatchDetails renameZip(String token, String batchId) {

		BatchDetails b = new BatchDetails();

		try {

			BatchDetails batchDetailsList = BatcheRepo.getBatchdetails(batchId);

			String zipFilePath = batchDetailsList.getZipFileName();

			System.out.println("zipFilePath ==> " + zipFilePath);

			File inputFile = new File(zipFilePath);
			File tempFile = new File(zipFilePath + ".temp");
			ZipOutputStream zos;
			String newZipFilePath;
			try (ZipFile zipFile = new ZipFile(inputFile)) {
				zos = new ZipOutputStream(new FileOutputStream(tempFile));
				SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");
				SimpleDateFormat dateFormatInTXT = new SimpleDateFormat("dd-MM-yyyy");
				String currentDateZIP = dateFormat.format(new Date());
				String currentDateInTXT = dateFormatInTXT.format(new Date());
				Enumeration<? extends ZipEntry> entries = zipFile.entries();
				newZipFilePath = replaceDatePart(zipFilePath, currentDateZIP);
				while (entries.hasMoreElements()) {
					ZipEntry entry = entries.nextElement();
					String entryName = entry.getName();
					String newEntryName = replaceDatePart(entryName, currentDateZIP);
					zos.putNextEntry(new ZipEntry(newEntryName));
					if (entryName.endsWith(".txt")) {
						InputStream entryInputStream = zipFile.getInputStream(entry);
						BufferedReader reader = new BufferedReader(new InputStreamReader(entryInputStream));
						StringBuilder updatedContent = new StringBuilder();
						String line;
						int lineCount = 0;
						while ((line = reader.readLine()) != null) {
							if (lineCount == 0) {
								line = line.replaceAll("\\d{2}-\\d{2}-\\d{4}", currentDateInTXT);
							}
							updatedContent.append(line).append("\n");
							lineCount++;
						}
						zos.write(updatedContent.toString().getBytes());
					} else {
						InputStream entryInputStream = zipFile.getInputStream(entry);
						byte[] buffer = new byte[1024];
						int len;
						while ((len = entryInputStream.read(buffer)) > 0) {
							zos.write(buffer, 0, len);
						}
					}
					zos.closeEntry();
				}
			}
			zos.close();
			inputFile.delete();
			Files.move(tempFile.toPath(), Paths.get(newZipFilePath));
			if (Files.exists(Paths.get(newZipFilePath))) {
				System.out.println("ZIP file updated successfully." + newZipFilePath);

				int Update = BatcheRepo.ZIP_File_Database_EntryCheck_Update(batchId, newZipFilePath);
				if (Update == 1) {
					// BatchDetails BD = new BatchDetails();
					b.setZipFileName(newZipFilePath);
//	                    BD.setTimestamp(new Timestamp((new Date()).getTime()));
//	                    BD.setBatch_ID(Batch_ID);
//	                    insertBatchUpdate_Details(Bank_Short_Name, BD);
				}
			}
		} catch (IOException e) {
			// Logger.getLogger(BatchesDao.class.getName()).log(Level.SEVERE, (String)null,
			// e);
		}
		return b;

	}

	public static void renameTRGFile(String trgFileName) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");
		String currentDate = dateFormat.format(new Date());
		Pattern pattern = Pattern.compile("\\d{8}");
		Matcher matcher = pattern.matcher(trgFileName);
		if (matcher.find()) {
			String datePart = matcher.group();
			String updatedDatePart = currentDate + datePart.substring(8);
			String updatedFileName = trgFileName.replaceFirst("\\d{8}", updatedDatePart);
			Path oldPath = FileSystems.getDefault().getPath(trgFileName);
			Path newPath = FileSystems.getDefault().getPath(updatedFileName);
			try {
				Files.move(oldPath, newPath);
				System.out.println("TRG file renamed successfully: " + updatedFileName);
			} catch (Exception e) {
				System.out.println("Error renaming TRG file.");
				// Logger.getLogger(BatchesDao.class.getName()).log(Level.SEVERE, (String)null,
				// e);
			}
		} else {
			System.out.println("Invalid TRG file name format.");
		}
	}

}
