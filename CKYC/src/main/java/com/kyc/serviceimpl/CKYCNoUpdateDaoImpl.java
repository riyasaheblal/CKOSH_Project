package com.kyc.serviceimpl;


import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import com.kyc.BankConfig.JdbcTemplateAcess;

//created by riya 05/12/2024

@Component
public class CKYCNoUpdateDaoImpl {

	@Autowired
	private JdbcTemplateAcess jbdcAcess;




	// Get CKYC bulk limit for a bank
	public int getCkyc_bulk_limit(String bankShortName) {
		String query = "SELECT ckyc_bulk_update_limit FROM Bank_Master WHERE Bank_Master_Short_Name = ?";

		try {
			return jbdcAcess.Connect2BankDB(bankShortName, "1").queryForObject(query, new Object[] { bankShortName }, Integer.class);
		} catch (DataAccessException e) {
			return -1;  // Return -1 in case of an exception
		}
	}


	
}

