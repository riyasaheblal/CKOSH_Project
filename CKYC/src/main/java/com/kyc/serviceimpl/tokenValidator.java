package com.kyc.serviceimpl;

import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankConfig.SchemaContextHolder;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.BankRepository.getToken;
import com.kyc.Bankentity.outh_master;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;

@Service
public class tokenValidator {
	@Autowired
	private getToken tokens;

	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired 
	private errorcodeutility errorcode;
	@Autowired
	private TokenBlacklistService tokenBlacklistService;

	public boolean validateToken(String token) {
	    try {
	        if (tokenBlacklistService.isBlacklisted(token)) {
	            System.out.println("Token is blacklisted.");
	            return false;
	        }

	        String bankcode = jwt.extractBankCode(token);
	        SchemaContextHolder.setSchemaType(bankcode);
	        String userid = jwt.extractuserId(token);

	        outh_master outh = tokens.findbyusername(userid);
	        String tokenfromdb = outh.getToken();

	        Timestamp current = Timestamp.from(Instant.now());
	        Timestamp fromDB = outh.getLastHit();
	        
	        Duration duration = Duration.between(fromDB.toInstant(), current.toInstant());
	        boolean within20Mins = Math.abs(duration.toMinutes()) <= 20;
	        
	        if(!within20Mins) {
	        	
	        	tokenBlacklistService.addToBlacklist(token);
	        	//update last login time of user
	        	return false;
	        }else {
	        	outh.setLastHit(current);
	        	tokens.save(outh);
	        }
	        return tokenfromdb.equals(token);
	    } catch (Exception e) {
	        e.printStackTrace();  // Use this for debugging instead of `System.out.println`
	        return false;
	    }
	}

	
//	public boolean validateToken (String token) {
//
//		try {
//			String bankcode = jwt.extractBankCode(token);
//			SchemaContextHolder.setSchemaType(bankcode);
//			String userid = jwt.extractuserId(token);
//
//			ResponseBean response = new ResponseBean(); 
//			outh_master outh = tokens.findbyusername(userid);
//			String tokenfromdb =outh.getToken();
//
//			if(tokenfromdb.equals(token)) {
//
//				return true;
//			}
//			return false;
//		}catch (Exception e) {
//			System.out.println(e.getStackTrace());
//			return false;
//
//		}}
	
	
	
	
	//Santosh Rakh
//	

}
