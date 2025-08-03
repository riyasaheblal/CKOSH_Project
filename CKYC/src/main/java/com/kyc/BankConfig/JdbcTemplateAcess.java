package com.kyc.BankConfig;

import java.lang.reflect.InvocationTargetException;
import java.sql.Driver;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;
import org.springframework.stereotype.Service;
import org.springframework.util.ClassUtils;


//created by riya 05/12/2024
@Service
public class JdbcTemplateAcess {

	@Autowired
	private Environment environment;
	
	public JdbcTemplate jdbcTemplate(String driverClassName, String jdbcUrl, String username, String password)
			throws IllegalAccessException, InvocationTargetException, InstantiationException {
		final Class<?> driverClass = ClassUtils.resolveClassName(driverClassName, this.getClass().getClassLoader());
		final Driver driver = (Driver) ClassUtils.getConstructorIfAvailable(driverClass).newInstance();
		final DataSource dataSource = new SimpleDriverDataSource(driver, jdbcUrl, username, password);
		return new JdbcTemplate(dataSource);
	}


	public JdbcTemplate Connect2BankDB(String BankCode, String ConType) {

		String dburl = environment.getProperty("spring.datasource.url");
		String pwd=environment.getProperty("spring.datasource.password");
		String username=environment.getProperty("spring.datasource.username");
		String driver=environment.getProperty("spring.datasource.driver-class-name");
		if (ConType.equals("2")) {
			dburl= dburl.replace("BankMaster", BankCode);
		} 
//		if (ConType.equals("3")) {
//			dburl= dburl.replace("BankMaster", BankCode);
//		} 
		System.out.println("CKYCNoUpdateDaoImpl.Connect2BankDB():: "+ dburl+" "+pwd+" "+username+" "+driver);
		JdbcTemplate JDT = null;
		try {
			JDT = jdbcTemplate(driver, dburl, username,pwd);
			System.out.println("done");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return JDT;
	}

}
