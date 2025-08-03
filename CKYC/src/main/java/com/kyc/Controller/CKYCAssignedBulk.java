package com.kyc.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CkycBulkAssigned;
import com.kyc.model.ExcelRequestStructure;
import com.kyc.model.ReadyForBatchRequest;
import com.kyc.serviceimpl.CkycBulk;
import com.kyc.serviceimpl.ReadyForBatchServiceImpl;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.SignatureException;
import io.swagger.v3.oas.annotations.Operation;



import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.*;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
@RestController
@CrossOrigin
@RequestMapping("/")
public class CKYCAssignedBulk {

//	private static final String BASE_PATH = "D:/Data/CKOSHBULK/XYZ/CKYCAssignemenReport/";

		@Autowired
		private errorcodeutility errodcode;
		@Autowired
		private CkycBulk serviceimple;
		@Autowired
		private tokenValidator tokenvalidation;
		@Autowired
		private errorcodeutility errorcode;
		@Autowired
		private jwtutil jwt;
		
		 @Value("${app.basePath}")
		    private String basePath;
		
		
		@Operation(summary = "get data in table",
				description = "Request required: role,branchCode,start,length,token")
		@PostMapping("/ckycAssignAdmin")
		public ResponseEntity<?> AssignedCKYCBulk (@RequestBody CkycBulkAssigned Request){

			ResponseBean response = new ResponseBean();
			String token=Request.getToken();

			if (!tokenvalidation.validateToken(token)) {
				System.out.println("Token validation failed. User not authenticated.");
				response.setMessage(errorcode.reLoginMsg);
				response.setErrorCode(errorcode.unAuthenticated);
				return ResponseEntity.ok(response); 
			}	
			try {
				String bankCode = jwt.extractBankCode(token);
				String userId = jwt.extractuserId(token);
				response= serviceimple.saveData(Request,bankCode,userId);    		
			} catch (Exception e) {

				e.printStackTrace();
				response.setErrorCode(errorcode.unAuthenticated);
				response.setMessage(errorcode.reLoginMsg);
				return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}

			return ResponseEntity.ok(response);

		}
		
		
		

		@PostMapping("/downloadCkycAssigned")
	    public ResponseEntity<?> downloadFolder(@RequestBody ExcelRequestStructure Request) {
			ResponseBean response = new ResponseBean();
			String token=Request.getToken();

			if (!tokenvalidation.validateToken(token)) {
				System.out.println("Token validation failed. User not authenticated.");
				response.setMessage(errorcode.reLoginMsg);
				response.setErrorCode(errorcode.unAuthenticated);
				return ResponseEntity.ok(response); 
			}
			
			String bankCode = jwt.extractBankCode(token);
			//String BASE_PATH = "D:/Data/CKOSHBULK/"+bankCode+"/CKYCAssignemenReport/";
            String BASE_PATH = basePath.replace("{bankCode}", bankCode);
            System.out.println(BASE_PATH);
	        try {
	            // Get today's date in format ddMMyyyy
	            String todayFolderName = new SimpleDateFormat("ddMMyyyy").format(new Date());
	            String folderPath = BASE_PATH + todayFolderName;

	            File folder = new File(folderPath);
	            if (!folder.exists() || !folder.isDirectory()) {
	                return new ResponseEntity<>("Folder not found: " + todayFolderName, HttpStatus.NOT_FOUND);
	            }

	            // Define ZIP file path in the user's default Downloads directory
	            String zipFilePath = System.getProperty("user.home") + "/Downloads/" + todayFolderName + ".zip";

	            // Compress the folder into ZIP
	            zipFolder(Paths.get(folderPath), Paths.get(zipFilePath));

	            // Prepare file for download
	            File zipFile = new File(zipFilePath);
	            InputStreamResource resource = new InputStreamResource(new FileInputStream(zipFile));

	            return ResponseEntity.ok()
	                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + zipFile.getName())
	                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
	                    .body(resource);

	        } catch (Exception e) {
	            return new ResponseEntity<>("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
	        }
	    }

	    private void zipFolder(Path sourceFolder, Path zipFilePath) throws IOException {
	        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath.toFile()))) {
	            Files.walk(sourceFolder).filter(path -> !Files.isDirectory(path)).forEach(file -> {
	                try {
	                    ZipEntry zipEntry = new ZipEntry(sourceFolder.relativize(file).toString());
	                    zos.putNextEntry(zipEntry);
	                    Files.copy(file, zos);
	                    zos.closeEntry();
	                } catch (IOException e) {
	                    throw new RuntimeException("Error compressing folder: " + e.getMessage());
	                }
	            });
	        }
	    }

}
