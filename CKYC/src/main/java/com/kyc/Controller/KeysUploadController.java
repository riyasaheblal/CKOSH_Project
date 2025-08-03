package com.kyc.Controller;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.nio.file.Path;
import org.springframework.core.io.ByteArrayResource;
import java.nio.file.Files;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.KeysUploadRequest;
import com.kyc.model.ProfileRequest;
import com.kyc.service.KeyUploadService;
import com.kyc.service.MyProfileService;
import com.kyc.serviceimpl.jwtutil;
import org.springframework.core.io.Resource;

import io.jsonwebtoken.security.SignatureException;

@CrossOrigin
@RestController
@RequestMapping("/")
public class KeysUploadController {
    
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private KeyUploadService keyUploadService;
	@Value("${destination.folder}")
	private String filePath;

	@PostMapping("/keysUpload")
	public ResponseEntity<?> keysUpload(@ModelAttribute KeysUploadRequest request) throws IOException {
		ResponseBean response = keyUploadService.keysUploadMethod(request);

		if (response.getErrorCode() == errorcode.SUCCESSCODE) {

			String filePath1 = filePath + "/publicKey.cer";

			File file = new File(filePath1);
			System.out.println("File Name ==> " + file.getName());

			if (!file.exists()) {
				return ResponseEntity.status(HttpStatus.OK).body("File Not found");
			}

			Path path = file.toPath();
			ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(path));

			HttpHeaders headers = new HttpHeaders();
			headers.add("Content-Disposition", "attachment; filename=" + file.getName());
			headers.add("Content-Type", "application/x-pem-file");

			return ResponseEntity.ok().headers(headers).contentLength(file.length())
					.contentType(MediaType.APPLICATION_OCTET_STREAM).body(resource);
		} else if (response.getErrorCode() == 2) {
			return ResponseEntity.ok(response);
		} else if (response.getErrorCode() == errorcode.ERRORCODE) {
			return ResponseEntity.ok(response);
		} else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}

	}
}
