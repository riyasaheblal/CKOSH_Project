package com.kyc.service;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.model.DashboardRequest;
import com.kyc.model.DashboardResponse;
import com.kyc.model.Login;
import com.kyc.model.LoginResponse;
import com.kyc.model.PasswordReset;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public interface LoginService {

	//public   UserMaster  getuserdetails(String logindi , String Password, String bankcode);
	
	public String passwordExpiryDate(Date passworddate);
	public ResponseBean loginuser(Login login);
	public ResponseBean uservalidation(Login login);
	public DashboardResponse getDashboard (DashboardRequest request);
	public ResponseBean resetpassword(PasswordReset login);
}
