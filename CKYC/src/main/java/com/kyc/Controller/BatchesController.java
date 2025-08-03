package com.kyc.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.BatchRequest;
import com.kyc.model.BatchesDao;
import com.kyc.model.DownloadResponseOne;
import com.kyc.serviceimpl.BatchesServImple;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.io.IOException;
import io.jsonwebtoken.security.SignatureException;

@CrossOrigin
@RestController
@RequestMapping("/")
public class BatchesController {

	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;

	@Autowired
	private jwtutil jwt;
	@Autowired
	private BatchesServImple BatcheService;

	@PostMapping("/batches")
	public ResponseBean getBatches(@RequestBody Map<String, String> body) {

		ResponseBean response = new ResponseBean();
		try {
			response = BatcheService.getBatches(body);
			return response;
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (ExpiredJwtException e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (IOException e) {
			e.printStackTrace();
			response.setMessage("Internal Server Error");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		} catch (NullPointerException e) {
			e.printStackTrace();
			response.setMessage("Please Enter Valid Batch Id");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		} catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Please Enter Valid Batch Id");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		}
	}

	@PostMapping("/batchesNew")
	public ResponseBean getBatches1(@RequestBody BatchesDao body) {

		ResponseBean response = new ResponseBean();
		try {
			response = BatcheService.getBatches1(body);
			return response;
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (ExpiredJwtException e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (IOException e) {
			e.printStackTrace();
			response.setMessage("Internal Server Error");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		} catch (NullPointerException e) {
			e.printStackTrace();
			response.setMessage("Please Enter Valid Batch Id");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		} catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Please Enter Valid Batch Id");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		}
	}

	@PostMapping("/responseStage1Upload")
	public ResponseBean ResStage1Upload(@RequestParam("file") MultipartFile file, @RequestParam("token") String token,
			@RequestParam("type") String type) {

		ResponseBean response = new ResponseBean();
		try {
			response = BatcheService.uploadRes1(file, token, type);
			return response;
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (ExpiredJwtException e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (IOException e) {
			e.printStackTrace();
			response.setMessage("Internal Server Error");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		}

	}

	@PostMapping("downloadBatch")
	public ResponseBean downloadBatch(@RequestBody BatchRequest request)

	// (@RequestParam("token") String token,@RequestParam("batchId")String batchId)
	{

		ResponseBean response = new ResponseBean();
		try {
			response = BatcheService.downloadBatch(request.getToken(), request.getBatchId());
			return response;
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (ExpiredJwtException e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (IOException e) {
			e.printStackTrace();
			response.setMessage("Internal Server Error");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		}

	}
	
	
	
	@PostMapping("batchesDateUpdate")
	public ResponseBean batchesDateUpdate(@RequestBody BatchRequest request)

	// (@RequestParam("token") String token,@RequestParam("batchId")String batchId)
	{

		ResponseBean response = new ResponseBean();
		try {
			response = BatcheService.batchesDateUpdate(request.getToken(), request.getBatchId());
			return response;
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (ExpiredJwtException e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (IOException e) {
			e.printStackTrace();
			response.setMessage("Internal Server Error");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		}

	}

	@PostMapping("/downloadBatchFile")
	public ResponseBean downloadFile(@RequestBody DownloadResponseOne request) {
		ResponseBean response = new ResponseBean();
		try {
			response = BatcheService.downloadResponseOne(request);
			return response;
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (ExpiredJwtException e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.unAuthenticated);
			response.setMessage(errorcode.reLoginMsg);
			return response;
		} catch (IOException e) {
			e.printStackTrace();
			response.setMessage("Internal Server Error");
			response.setErrorCode(errorcode.ERRORCODE);
			return response;
		}
		
	}

}
