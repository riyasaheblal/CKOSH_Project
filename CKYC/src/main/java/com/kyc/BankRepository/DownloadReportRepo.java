package com.kyc.BankRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DownloadReportRepo {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public List<String> getBranch_Id(String bank) {
		if (!bank.matches("[a-zA-Z0-9_]+")) {
			throw new IllegalArgumentException("Invalid bank name");
		}
        String query = "SELECT Branch_Master_CBS_Branch_Id FROM " + bank + ".Branch_Master";
        return jdbcTemplate.queryForList(query, String.class);
	}
}
