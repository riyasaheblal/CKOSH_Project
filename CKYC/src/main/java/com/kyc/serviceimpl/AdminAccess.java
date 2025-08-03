package com.kyc.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;


@Service
public class AdminAccess {

	
	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo repo;
	public  boolean Adminrole(String token) {
		
		//pass token
		String extractuserId = jwt.extractuserId(token);
		UserMaster findbyUserName = repo.findbyUserName(extractuserId);
		Integer role = findbyUserName.getRole();
		if(role==1) {
			return true;
		}else {
			return false;
		}
		
	}
}
