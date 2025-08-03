package com.kyc.serviceimpl;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.AttachmentDetailRepository;
import com.kyc.BankRepository.AttachmentMinorCustRepository;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.FIReconResponseRepo;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.FIReconResponse;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DownloadReconRequest;
import com.kyc.model.FIReconRequest;
import com.kyc.model.FIReconResponseData;
import com.kyc.model.FIReconResponseDataCount;
import com.kyc.model.PendingCkycAssignedRecordsCount;
import com.kyc.service.FIReconResponseService;
import com.kyc.utility.ExcelUtility;
import com.kyc.utility.ageCalculator;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.File;
import java.io.IOException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Service
public class FIReconResponseServiceImpl implements FIReconResponseService {

	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private FIReconResponseRepo fIReconRepo;

	@SuppressWarnings("unused")
	@Override
	public ResponseBean getFIReconDetails(FIReconRequest request) {
		int start = request.getStart();
		int length = request.getLength();
		String type = request.getType();

		//if (type.equals("2")) {
		//	LocalDate startDate = LocalDate.parse(request.getFromDate());
		//	LocalDate endDate = LocalDate.parse(request.getToDate());

		//}
		Pageable pageable = PageRequest.of(start, length);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

		ResponseBean response = new ResponseBean();
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			System.out.println("userid : " + userid);
			UserMaster user = userRepo.findbyUserName(userid);

			if (user != null) {
				// String type = request.getType();
				List<FIReconResponse> allFiReconResponse;
				int count;

				if (type.equals("1")) {
					count = fIReconRepo.countOfReconDetails();

					allFiReconResponse = fIReconRepo.findFIReconDetails(start, length, pageable);
				} else if (type.equals("2")) {
					LocalDate startDate = LocalDate.parse(request.getFromDate());
					LocalDate endDate = LocalDate.parse(request.getToDate());
					count = fIReconRepo.countOfReconDetailsDateWise(startDate, endDate);
					allFiReconResponse = fIReconRepo.findFIReconDetailsDateWise(startDate, endDate, pageable);
				} else {
					response.setMessage("Invalid Type");
					response.setErrorCode(errorcode.ERRORCODE);
					return response;
				}

				List<FIReconResponseData> allData = processReconData(allFiReconResponse, formatter);

				FIReconResponseDataCount fRecon = new FIReconResponseDataCount();
				if (allFiReconResponse.isEmpty()) {
					response.setMessage("No data found");
					response.setErrorCode(errorcode.ERRORCODE);
				} else {
					fRecon.setTotalCount(count);
					fRecon.setData(allData);
					response.setResponse(fRecon);
				}
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
		}
		return response;
	}

	private List<FIReconResponseData> processReconData(List<FIReconResponse> allFiReconResponse,
			DateTimeFormatter formatter) {
		List<FIReconResponseData> allData = new ArrayList<>();
		for (FIReconResponse f : allFiReconResponse) {
			FIReconResponseData data = new FIReconResponseData();
			data.setId(f.getId());
			data.setInstitution_Code(f.getInstitutionCode());
			data.setFI_Recon_Response_File_Path(f.getFilePath());
			data.setFI_Recon_Response_File_Name(f.getFileName());
			data.setFI_Recon_Response_Date(f.getResponseDate().format(formatter));
			data.setResponse_Upload_Date(f.getUploadDate().format(formatter));
			allData.add(data);
		}
		return allData;
	}

	@Override
	public ResponseEntity<?> downloadReconFile(DownloadReconRequest request) {
		ResponseBean response = new ResponseBean();

		if (tokenvalidation.validateToken(request.getToken())) {
			String userId = jwt.extractuserId(request.getToken());
			System.out.println("User ID: " + userId);

			UserMaster user = userRepo.findbyUserName(userId);

			if (user != null) {
				try {
					// Fetch file path and name from database using the request ID
					FIReconResponse detailsById = fIReconRepo.findFIReconDetailsById(request.getId());
					String filePath = detailsById.getFilePath();
					String fileName = detailsById.getFileName();

					Path pathWithTxt = Paths.get(filePath + fileName);
					Path pathWithoutTxt = Paths.get(filePath + fileName.replace(".txt", ""));
					String filePathWithFileName = null;

					if (Files.exists(pathWithTxt)) {
						filePathWithFileName = filePath + fileName;

					} else if (Files.exists(pathWithoutTxt)) {
						filePathWithFileName = filePath + fileName.replace(".txt", "");

					} else {
						System.out.println("File does NOT exist in the specified path.");
					}

					
					
					if(filePathWithFileName==null || filePathWithFileName.isEmpty()) {
						response.setMessage("File is not present");
						response.setErrorCode(errorcode.ERRORCODE);
						return ResponseEntity.status(HttpStatus.OK).body(response);
					}
					Path path = Path.of(filePathWithFileName);
					File file = path.toFile();

					if (!file.exists() || !file.isFile()) {
						response.setMessage("File not found at: " + filePathWithFileName);
						response.setErrorCode(errorcode.ERRORCODE);
						return ResponseEntity.status(HttpStatus.OK).body(response);
					}

					byte[] fileContent = Files.readAllBytes(path);

					HttpHeaders headers = new HttpHeaders();
					headers.add(HttpHeaders.CONTENT_TYPE, "application/octet-stream");
					headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"");
                    System.out.println("code execute successfully");
					return ResponseEntity.ok().headers(headers).body(fileContent);

				} catch (IOException e) {
					e.printStackTrace(); // Log the error for debugging
					response.setMessage("Error reading the file: " + e.getMessage());
					response.setErrorCode(errorcode.ERRORCODE);
					return ResponseEntity.status(HttpStatus.OK).body(response);
				}
			} else {
				response.setMessage("User is not valid");
				response.setErrorCode(errorcode.ERRORCODE);
				return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
			}
		} else {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		}
	}

}
