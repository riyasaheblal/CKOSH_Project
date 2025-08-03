package com.kyc.serviceimpl;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.FIReconReportsRepo;
import com.kyc.BankRepository.FIReconResponseRepo;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.FIReconReports;
import com.kyc.Bankentity.FIReconResponse;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DownloadReconReportRequest;
import com.kyc.model.DownloadReconRequest;
import com.kyc.model.FIReconReportData;
import com.kyc.model.FIReconReportRequest;
import com.kyc.model.FIReconReportResponseDataCount;
import com.kyc.model.FIReconRequest;
import com.kyc.model.FIReconResponseData;
import com.kyc.model.FIReconResponseDataCount;
import com.kyc.service.FIReconReportsService;

@Service
public class FIReconReportsServiceImpl implements FIReconReportsService {

	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private FIReconReportsRepo fIReconReportRepo;

	@Override
	public ResponseBean getFIReconReportsDetails(FIReconReportRequest request) {
		int start = request.getStart();
		int length = request.getLength();
		String type = request.getType();
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

		Date startDate = null, endDate = null;
		try {
			startDate = dateFormat.parse(request.getFromDate());
			endDate = dateFormat.parse(request.getToDate());
		} catch (ParseException e) {
			e.printStackTrace();
		}

		Pageable pageable = PageRequest.of(start, length);
		ResponseBean response = new ResponseBean();

		if (!tokenvalidation.validateToken(request.getToken())) {
			response.setMessage(errorcode.reLoginMsg);
			response.setErrorCode(errorcode.unAuthenticated);
			return response;
		}

		String userid = jwt.extractuserId(request.getToken());
		UserMaster user = userRepo.findbyUserName(userid);
		if (user == null)
			return response;

		List<FIReconReports> allFiReconReports;
		int count;

		if (type.equals("1")) {
			count = fIReconReportRepo.countOfReconReportsDetails();
			allFiReconReports = fIReconReportRepo.findFIReconReportsDetails(start, length, pageable);
		} else if (type.equals("2")) {
			count = fIReconReportRepo.countOfReconReportsDetailsDateWise(startDate, endDate);
			allFiReconReports = fIReconReportRepo.findFIReconReportsDetailsDateWise(startDate, endDate, pageable);
		} else {
			response.setMessage("Invalid Type");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		}

		List<FIReconReportData> allData = processReconReportsData(allFiReconReports, dateFormat);

		FIReconReportResponseDataCount fRecon = new FIReconReportResponseDataCount();
		if (allFiReconReports.isEmpty()) {
			response.setMessage("No data found");
			response.setErrorCode(errorcode.ERRORCODE);
		} else {
			fRecon.setTotalCount(count);
			fRecon.setData(allData);
			response.setResponse(fRecon);
		}

		return response;
	}

	private List<FIReconReportData> processReconReportsData(List<FIReconReports> allFiReconReports,
			SimpleDateFormat dateFormat) {
		List<FIReconReportData> allData = new ArrayList<>();

		for (FIReconReports f : allFiReconReports) {
			FIReconReportData data = new FIReconReportData();
			data.setId(f.getId());
			data.setInstitution_Code(f.getInstitutionCode());
			data.setFI_Recon_Reports_File_Path(f.getFilePath());
			data.setFI_Recon_Reports_File_Name(f.getFileName());
			data.setFI_Recon_Reports_Date(dateFormat.format(f.getReconDate()));
			data.setReports_Upload_Date(dateFormat.format(f.getUploadDate()));
			allData.add(data);
		}

		return allData;
	}

	@Override
	public ResponseEntity<?> downloadReconReportFile(DownloadReconReportRequest request) {
		ResponseBean response = new ResponseBean();

		if (tokenvalidation.validateToken(request.getToken())) {
			String userId = jwt.extractuserId(request.getToken());
			System.out.println("User ID: " + userId);

			UserMaster user = userRepo.findbyUserName(userId);

			if (user != null) {
				try {
					// Fetch file path and name from database using the request ID
					FIReconReports detailsById = fIReconReportRepo.findFIReconReportsDetailsById(request.getId());
					if (detailsById == null) {
						response.setMessage("Id not found");
						response.setErrorCode(errorcode.ERRORCODE);
						return ResponseEntity.status(HttpStatus.OK).body(response);

					}
					String filePath = detailsById.getFilePath();
					String fileName = detailsById.getFileName();

					Path pathWithCSV = Paths.get(filePath + fileName);
					Path pathWithoutCSV = Paths.get(filePath + fileName.replace(".csv", ""));
					String filePathWithFileName = null;

					if (Files.exists(pathWithCSV)) {
						filePathWithFileName = filePath + fileName;

					} else if (Files.exists(pathWithoutCSV)) {
						filePathWithFileName = filePath + fileName.replace(".csv", "");

					} else {
						System.out.println("File does NOT exist in the specified path.");
					}

					if (filePathWithFileName == null || filePathWithFileName.isEmpty()) {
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
