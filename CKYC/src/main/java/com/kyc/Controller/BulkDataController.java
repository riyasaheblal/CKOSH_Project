package com.kyc.Controller;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.ExcelRequestStructure;
import com.kyc.model.PendingCkycAssignedRequest;
import com.kyc.service.ExcelService;
import com.kyc.service.PendingCkycService;
import com.kyc.serviceimpl.jwtutil;

import io.jsonwebtoken.security.SignatureException;

@CrossOrigin
@RestController
@RequestMapping("/")
public class BulkDataController {

	@Autowired
	private jwtutil jwt;
	@Autowired
	private errorcodeutility errodcode;

	@Autowired
	private ExcelService excelService;

	@PostMapping("/generateExcel")
	public ResponseEntity<?> generateExcelReport(@RequestBody ExcelRequestStructure request) {
		String branchId = request.getBranchId();
		ResponseBean response = new ResponseBean();

		try {
			response = excelService.generateExcel(request);

			String reportType = request.getType();

			LocalDateTime now = LocalDateTime.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy_HH.mm");
			String formattedDateTime = now.format(formatter);

			String baseName = null; // Default base name for reports and ZIPs

			if ("A".equals(reportType)) {
				baseName = "User_List";
			} else if ("B".equals(reportType)) {
				baseName = "Probable_Match";
			} else if ("C".equals(reportType)) {
				baseName = "Lapsed_Report";
			} else if ("D".equals(reportType)) {
				baseName = "PendingCkyc_Report";
			}else if ("E".equals(reportType)) {
				baseName = "CkycAssigned_Report";
			}else if ("F".equals(reportType)) {
				baseName = "LegalCkycAssigned_Report";
			}
			else {
				response.setErrorCode(1);
				response.setMessage("Invalid Type");
				return new ResponseEntity<>(response, HttpStatus.OK);
			}

			if (response.getMessage() == "Only admin user can download the report") {
				response.setErrorCode(1);
				response.setMessage("Only admin user can download the report");
				return new ResponseEntity<>(response, HttpStatus.OK);
			}
			
			if (response.getErrorCode()== 2) {
				response.setErrorCode(2);
				response.setMessage("Kindly Relogin");
				return new ResponseEntity<>(response, HttpStatus.OK);
			}

			if (response.getResponse() == null) {
				response.setErrorCode(1);
				response.setMessage("The Excel sheet contains no records.");
				return new ResponseEntity<>(response, HttpStatus.OK); // Consider a different status code
			}
			

			String  reportName = baseName + "_" + formattedDateTime + ".xlsx";
			String	 zipName = baseName + "_" + formattedDateTime + ".zip";
			
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			try (ZipOutputStream zipOut = new ZipOutputStream(baos)) {
				ZipEntry zipEntry = new ZipEntry(reportName);
				zipOut.putNextEntry(zipEntry);

				// Assuming the response body contains the Excel file as byte array
				byte[] excelBytes = (byte[]) response.getResponse();
				zipOut.write(excelBytes);
				zipOut.closeEntry();
			}

			return ResponseEntity.ok().header("Content-Type", "application/zip")
					.header("Content-Disposition", "attachment; filename=\"" + zipName + "\"").body(baos.toByteArray());

		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (IOException e) {
			e.printStackTrace();
			response.setErrorCode(500); // Internal server error
			response.setMessage("Error generating ZIP file");
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
	}

}
