package com.kyc.Controller;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DownloadReportResponse;
import com.kyc.model.ExternalDownloadPojo;
import com.kyc.model.ExternalPojo;
import com.kyc.model.SendOtpreq;
import com.kyc.service.ExternalDownloadService;
import com.kyc.service.ExternalService;

import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpServletResponse;

@CrossOrigin
@RestController
@RequestMapping("/")
public class ExternalController {

	@Autowired
	private ExternalService service;
	@Autowired
	private ExternalDownloadService downloadService;
	@Autowired
	private errorcodeutility errodcode;

	@PostMapping("/externalSearch")
	public ResponseEntity<?> externalSearch(@RequestBody ExternalPojo request) {
		ResponseBean response = new ResponseBean();
		try {
			response = service.search(request);

		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);

	}

	@PostMapping("/validateOtp")
	public ResponseEntity<?> externalDownload(@RequestBody SendOtpreq request, HttpServletResponse response)
			throws IOException {
		DownloadReportResponse responsebean = new DownloadReportResponse();
		try {
			responsebean = downloadService.validateOtp(request);

			if (responsebean.getMessage().contains("fail")) {

				Map<String, String> error = downloadService.readDownloadResponse1(responsebean.getMessage());
				System.out.println("CHECK" + "   " + responsebean.getMessage());

				return ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(MediaType.APPLICATION_JSON)
						.body(error);
			}

			if (responsebean.getErrorCode() == errodcode.unAuthenticated) {

				responsebean.setErrorCode(errodcode.unAuthenticated);
				responsebean.setMessage(errodcode.reLoginMsg);
				return ResponseEntity.ok(responsebean);
				// return new ResponseEntity<>(responsebean, HttpStatus.INTERNAL_SERVER_ERROR);
			} else if (responsebean.getErrorCode() == errodcode.ERRORCODE) {
				return ResponseEntity.ok(responsebean);
				// return new ResponseEntity<>(responsebean, HttpStatus.INTERNAL_SERVER_ERROR);
			}
			String fileName = responsebean.getFileName();
			System.out.println(" External File Name ::::::::::::::::::::::::::::::::: " + fileName);
			byte[] fileContent = responsebean.getFileContent();

//        	response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
//        	response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName);
//			response.setContentLength(fileContent.length);
//			response.getOutputStream().write(fileContent);
//			response.getOutputStream().flush();
//		    return new ResponseEntity<>(HttpStatus.OK);
			HttpHeaders headers = new HttpHeaders();
			headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName+"\"");
			headers.add("Access-Control-Expose-Headers", "Content-Disposition");
			headers.add(HttpHeaders.CONTENT_TYPE, "application/zip");

			return ResponseEntity.ok().headers(headers).contentLength(fileContent.length)
					.contentType(MediaType.APPLICATION_OCTET_STREAM)
					.body(new InputStreamResource(new ByteArrayInputStream(fileContent)));
		} catch (SignatureException ex) {
			ex.printStackTrace();
			responsebean.setErrorCode(errodcode.unAuthenticated);
			responsebean.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<>(responsebean, HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@PostMapping("/externalDownload")
	public ResponseEntity<?> externalDownload(@RequestBody ExternalDownloadPojo request) {
		ResponseBean response = new ResponseBean();
		try {
			System.out.println(" CKYC NO ============================================== " + request.getCkycNo());
			response = downloadService.download(request);

		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);

	}
}
