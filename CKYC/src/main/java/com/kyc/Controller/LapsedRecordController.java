package com.kyc.Controller;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.LapsedRecordRequest;
import com.kyc.model.LapsedReportRequest;
import com.kyc.model.PendingCkycAssignedRequest;
import com.kyc.model.ReprocessLapsedRecordRequest;
import com.kyc.model.ReprocessLapsedRecordResponse;
import com.kyc.service.LapsedRecordService;
import com.kyc.service.PendingCkycService;
import com.kyc.serviceimpl.jwtutil;

import io.jsonwebtoken.security.SignatureException;

@CrossOrigin
@RestController
@RequestMapping("/")
public class LapsedRecordController {
	
	@Autowired
	private jwtutil jwt;
	
	@Autowired
	private errorcodeutility errodcode;
	
	@Autowired
	private LapsedRecordRequest request;

	@Autowired
	private LapsedRecordService lapsedRecordService;
	
	
	@PostMapping("/lapsedRecords")
	public ResponseEntity<?> getLapsedRecords(@RequestBody LapsedRecordRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			response = lapsedRecordService.getLapsedRecords(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/leLapsedRecords")
	public ResponseEntity<?> getleLapsedRecords(@RequestBody LapsedRecordRequest request)
	{
		ResponseBean response = new ResponseBean();
		try {
			response = lapsedRecordService.getleLapsedRecords(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/reprocessedLapsed")
	public ResponseEntity<?> reprocessLapsedRecord(@RequestBody ReprocessLapsedRecordRequest request){
		ResponseBean response = new ResponseBean();
		try {
			response = lapsedRecordService.reprocessLapsedRecord(request);
		} catch (SignatureException ex) {
			ex.printStackTrace();
			response.setErrorCode(errodcode.unAuthenticated);
			response.setMessage(errodcode.reLoginMsg);
			return new ResponseEntity<ResponseBean>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return ResponseEntity.ok(response);
		
	}
	
	@PostMapping("/lapsedReport")
	public ResponseEntity<byte[]> sendReportData(@RequestBody LapsedReportRequest request){
		try {
			return lapsedRecordService.exportToExcel(request);
		}catch (SignatureException ex) {
			ex.printStackTrace();
			
			HttpHeaders headers = new HttpHeaders();

            headers.add("Content-Type", "application/json");
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("message", "Kindly Re-login");
            jsonObject.put("errorCode", errodcode.unAuthenticated);
           
 

            String errorMessage =  jsonObject.toString();

            return ResponseEntity.status(500).headers(headers).body(errorMessage.getBytes());
		}catch(Exception ex) {
	ex.printStackTrace();
			
			HttpHeaders headers = new HttpHeaders();

            headers.add("Content-Type", "application/json");
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("message", "Internal Server Error");
            jsonObject.put("errorCode", errodcode.ERRORCODE);
           
 

            String errorMessage =  jsonObject.toString();

            return ResponseEntity.status(500).headers(headers).body(errorMessage.getBytes());
		}
		
		
	}

}
