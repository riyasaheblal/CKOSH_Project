//package com.kyc.constant;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//import javax.sql.DataSource;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.jdbc.DataSourceBuilder;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.env.Environment;
//
//import com.kyc.BankMasterentity.BankMaster;
//import com.kyc.bankMasterRepository.BankMasterRepository;
//import com.kyc.model.bankMaster;
//
//@Configuration
//public class TargetDataSources {
//	@Autowired
//	private Environment environment;
//	//	@Autowired
//	//	private BankMasterRepository bankrepository;
//	public Map<Object,Object> targetDataSources(String bankdbip){
//		if(bankdbip==null) {
//			throw new IllegalStateException("Invalid or missing banddpid values");
//		}
//
//		Map<Object, Object> targetDataSources = new HashMap<>();
//
//		if(bankdbip.contains("10.47.8.12")) {
//			targetDataSources.put("APGVB", createDataSource("APGVB"));
//			targetDataSources.put("KRCB", createDataSource("KRCB"));
//			targetDataSources.put("SRGB", createDataSource("SRGB"));
//			targetDataSources.put("UTGB", createDataSource("UTGB"));
//			targetDataSources.put("BLWB", createDataSource("BLWB"));
//			targetDataSources.put("COGB", createDataSource("COGB"));
//			targetDataSources.put("KVGB", createDataSource("KVGB"));
//			targetDataSources.put("HGWB", createDataSource("HGWB"));
//			targetDataSources.put("HWWB", createDataSource("HWWB"));
//			targetDataSources.put("JLWB", createDataSource("JLWB"));
//			targetDataSources.put("KHCB", createDataSource("KHCB"));
//			targetDataSources.put("KONB", createDataSource("KONB"));
//			targetDataSources.put("MGRB", createDataSource("MGRB"));
//			targetDataSources.put("NCNB", createDataSource("NCNB"));
//			targetDataSources.put("KVGB1", createDataSource("KVGB1"));
//			targetDataSources.put("XYZ", createDataSource("XYZ"));
//			targetDataSources.put("GBNB", createDataSource("GBNB"));
//			targetDataSources.put("SSNB", createDataSource("SSNB"));
//			targetDataSources.put("GSNB", createDataSource("GSNB"));
//
//
//
//
//		}
//		if(bankdbip.contains("10.43.62.9")) {
//			targetDataSources.put("APGVB", createDataSource("APGVB"));
//			targetDataSources.put("ARGB", createDataSource("ARGB"));
//			targetDataSources.put("SRGB", createDataSource("SRGB"));
//			targetDataSources.put("UTGB", createDataSource("UTGB"));
//			targetDataSources.put("BLWB", createDataSource("BLWB"));
//			targetDataSources.put("COGB", createDataSource("COGB"));
//			targetDataSources.put("DKWB", createDataSource("DKWB"));
//			targetDataSources.put("HGWB", createDataSource("HGWB"));
//			targetDataSources.put("HWWB", createDataSource("HWWB"));
//			targetDataSources.put("JLWB", createDataSource("JLWB"));
//			targetDataSources.put("KHCB", createDataSource("KHCB"));
//			targetDataSources.put("KONB", createDataSource("KONB"));
//			targetDataSources.put("MGRB", createDataSource("MGRB"));
//			targetDataSources.put("NCNB", createDataSource("NCNB"));
//		}
//		if(bankdbip.contains("10.46.88.10")) {
//			targetDataSources.put("XYZ", createDataSource("XYZ"));
//			targetDataSources.put("ABC", createDataSource("ABC"));
//			targetDataSources.put("KVGB", createDataSource("KVGB"));
//			targetDataSources.put("ARGB", createDataSource("ARGB"));
//			
//			
//		}
//		if(bankdbip.contains("10.53.90.10")) {
//			targetDataSources.put("AHNB", createDataSource("AHNB"));
//			targetDataSources.put("ABC", createDataSource("ABC"));
//
//			
//		}	if(bankdbip.contains("10.42.90.14")) {
//			targetDataSources.put("GBNB", createDataSource("GBNB"));
//			targetDataSources.put("KBNB", createDataSource("KBNB"));
//
//			
//		}
//	
//		
//		if(bankdbip.contains("10.42.90.10")) {
//			targetDataSources.put("GBNB", createDataSource("GBNB"));
//			targetDataSources.put("KBNB", createDataSource("KBNB"));
//
//			
//		}
//		//		 List<BankMaster> bankmaster = bankrepository.findAll();
//		//		 for(BankMaster bank:bankmaster ) {
//		//			 targetDataSources.put(bank.getBankMasterShortName(), createDataSource(bank.getBankMasterShortName()));
//		//			 
//		//		 }
//		return targetDataSources;
//	}
//
//	public DataSource createDataSource(String schema) {
//
//		DataSourceBuilder<?> dataSourceBuilder = DataSourceBuilder.create();
//		String dburl = environment.getProperty("spring.datasource.url");
//		
//	//	System.out.println(dburl+ " schema dburl");
//		dburl= dburl.replace("BankMaster", schema);
//		System.out.println(dburl+ " schema dburl  2");
//		return dataSourceBuilder.url(dburl).username(environment.getProperty("spring.datasource.username")).password(environment.getProperty("spring.datasource.password"))
//				.driverClassName(environment.getProperty("spring.datasource.driver-class-name")).build();
//	}
//}

