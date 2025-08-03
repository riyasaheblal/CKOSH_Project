package com.kyc.Controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.beans.ResponseBean;
import com.kyc.serviceimpl.tokenValidator;

import jakarta.servlet.http.HttpServletResponse;

@CrossOrigin
@RestController
@RequestMapping("/")
public class HelpSectionController {

	@Autowired
	private tokenValidator tokenvalidation;

	@PostMapping("/helpSectionFileDownload")
	public ResponseEntity<?> getFiles(@RequestBody Map<String, String> body, HttpServletResponse responseFile) {
		
		System.out.println(body);

		ResponseBean response = new ResponseBean();

		if (!tokenvalidation.validateToken(body.get("token"))) {
			response.setErrorCode(2);
			response.setMessage("Kindly Re-login");
			return ResponseEntity.ok(response);
		}
		
		int type = 0;
		try {
			type = Integer.parseInt(body.get("type"));
			if (type != 1 && type != 2)
				throw new Exception();
		} catch (Exception e) {
			e.printStackTrace();
			return errorResponse(response, "Invalid type", 1);
		}

		String name = "";
		name = (type == 1) ? "CKYC_India_User_Manual_1.12.2" : "CKYC_User_Manual";

		try {
			Resource resource = new ClassPathResource("manuals/" + name + ".pdf");

			if (!resource.exists()) {
				return errorResponse(response, "File not Found", 1);
			}

			HttpHeaders headers = new HttpHeaders();
			headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + name + ".pdf");
			responseFile.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + name + ".pdf");
			responseFile.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
			responseFile.setContentLength((int)resource.contentLength());
			responseFile.getOutputStream().write(resource.getContentAsByteArray());
			responseFile.getOutputStream().flush();
			

			return new ResponseEntity<>(HttpStatus.OK);

		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return errorResponse(response, "File Not Found: ", 1);
		} catch (IOException e) {
			return errorResponse(response, "Error reading file: ", 1);
		}
	}

	private ResponseEntity<ResponseBean> errorResponse(ResponseBean response, String message, int code) {
		response.setMessage(message);
		response.setErrorCode(code);
		return ResponseEntity.ok(response);
	}
}
