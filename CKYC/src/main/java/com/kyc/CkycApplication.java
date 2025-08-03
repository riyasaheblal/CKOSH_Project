package com.kyc;

import java.io.File;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.kyc.config.CustomLogger;


@SpringBootApplication
public class CkycApplication {

	public static void main(String[] args) {
		
		
		String propertiesFilePath = new File(CkycApplication.class.getProtectionDomain().getCodeSource().getLocation().getPath())
	              .getParent() + File.separator + "CKYC.properties";
	//	 String propertiesFilePath = new File(CkycApplication.class.getProtectionDomain().getCodeSource().getLocation().getPath()).getParent() + "\\CKYC.properties";
		CustomLogger.log("spring.config.location:: "+ propertiesFilePath, "I");
		CustomLogger.log(propertiesFilePath+"============================", "I");

		SpringApplication.run(CkycApplication.class, args);
		CustomLogger.log("check  ", "I");
	}
	
	
}
