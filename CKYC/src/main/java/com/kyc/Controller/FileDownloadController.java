package com.kyc.Controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.model.DownloadReport;
import com.kyc.model.DownloadReportResponse;
import com.kyc.model.FileDownloadResponse;
import com.kyc.service.FileDownloadService;
import jakarta.servlet.http.HttpServletResponse;

@CrossOrigin
@RestController
@RequestMapping("/")
public class FileDownloadController {

	@Autowired
	private FileDownloadService fileDownloadService;

	@PostMapping("/zipDownload")
	public ResponseEntity<?> downloadFile(@RequestBody DownloadReport request, HttpServletResponse response) {
		DownloadReportResponse responseBean = fileDownloadService.fileDownload(request);

		if (responseBean.getErrorCode() == 0 && responseBean.getFileContent() == null
				&& responseBean.getMessage() == null && responseBean.getFileName() == null) {
			responseBean.setErrorCode(1);
			responseBean.setMessage("Invalid Type");
			return new ResponseEntity<>(responseBean, HttpStatus.OK);

		}

		if (responseBean.getErrorCode() == 0) {
			try {
				String fileName = responseBean.getFileName();
				System.out.println("fileName ==> " + fileName);
				byte[] fileContent = responseBean.getFileContent();
				response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
				response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName);
				response.setContentLength(fileContent.length);
				response.getOutputStream().write(fileContent);
				response.getOutputStream().flush();
				return new ResponseEntity<>(HttpStatus.OK);
			} catch (IOException ex) {
				responseBean.setErrorCode(1);
				responseBean.setMessage("Error writing file to response.");
				return new ResponseEntity<>(responseBean, HttpStatus.OK);
			}
		} else if (responseBean.getErrorCode() == 1) {
			FileDownloadResponse f = new FileDownloadResponse();

			f.setErrorCode(responseBean.getErrorCode());
			f.setMessage(responseBean.getMessage());
			return new ResponseEntity<>(f, HttpStatus.OK);
		} else if (responseBean.getErrorCode() == 2) {
			responseBean.setErrorCode(2);
			responseBean.setMessage("Kindly Relogin");
			return new ResponseEntity<>(responseBean, HttpStatus.OK);
		}

		else {
			return new ResponseEntity<>(responseBean, HttpStatus.OK);
		}
	}

}
