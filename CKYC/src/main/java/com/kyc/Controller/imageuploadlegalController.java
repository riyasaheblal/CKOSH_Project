package com.kyc.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.PendingFormRequest;
import com.kyc.model.imageUploadRequest;
import com.kyc.serviceimpl.imageUploadLegalService;
import com.kyc.serviceimpl.imageUploadService;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.io.IOException;
import io.jsonwebtoken.security.SignatureException;
@CrossOrigin
@RestController
@RequestMapping("/")
public class imageuploadlegalController {
	@Autowired
	private errorcodeutility errodcode;
	@Autowired
	private imageUploadLegalService imageservice;

	@PostMapping("/leGetImageDetails")
	public ResponseEntity<?> imageupload(@RequestBody PendingFormRequest Request) {

		ResponseBean response = new ResponseBean();
		try
		{	

			response=imageservice.getimagedetails(Request);
			return ResponseEntity.ok(response);
		} 
		catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		catch (IOException e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error occurred while uploading images");
		}



	}
	
	
	@PostMapping("/leUploadImage")
	public ResponseBean imageupload(@RequestBody imageUploadRequest Request) throws IllegalStateException, java.io.IOException{

		


		ResponseBean response = new ResponseBean();
		if (Request.getImages().size() == 0) {
			response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("At least one image file is required");
			return response;
		}

		try
		{	
			response=	imageservice.uploadimages(Request);
			return response;
		} 
		catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return response;
		}
		catch( ExpiredJwtException e) {
			e.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return response;
		}
		catch (IOException e) {
			e.printStackTrace();
			response.setErrorCode(errodcode.ERRORCODE);
			response.setMessage("Error occurred while uploading images");
			return response;
		}

	}



	@PostMapping("/leViewImage")
	public ResponseEntity<?> viewImage(@RequestBody PendingFormRequest Request) {

		ResponseBean response = new ResponseBean();
		try
		{	

			response=imageservice.viewImage(Request);
			return ResponseEntity.ok(response);
		} 
		catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		catch (IOException e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error occurred while uploading images");
		}



	}
}
