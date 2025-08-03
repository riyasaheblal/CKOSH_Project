package com.kyc;

import java.io.File;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

import com.kyc.config.CommonConstants;

public class ServletInitializer extends SpringBootServletInitializer {
	
	
    private static final String CONFIG_FILE_NAME = CommonConstants.CONFIG_FILE;

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		
		
		String fullPath = new File(CkycApplication.class.getProtectionDomain().getCodeSource().getLocation().getPath()).getParent();
        File webappsDir = new File(fullPath).getParentFile().getParentFile();
        String configDir = webappsDir.getAbsolutePath();
        System.out.println("-------------- War file path : " + configDir);

        if (configDir != null && !configDir.trim().isEmpty()) {
            //  Constructing the full path to the properties file
            String filePath = configDir + File.separator + "Config" + File.separator + CONFIG_FILE_NAME;
            File configFile = new File(filePath);

            if (configFile.exists()) {
                // Setting the spring.config.location system property
                System.setProperty("spring.config.location", configFile.toURI().toString());
                System.out.println("-------------- Property file loaded from: " + configFile.toURI().toString());
            } else {
                System.out.println("----------------- External properties file not found at: " + filePath);
                System.setProperty("spring.config.location", "classpath:/application.properties");
                System.out.println("-------------- Loaded default properties from classpath.");
            }
        } else {
            System.out.println("----------------- System property or environment variable 'spring.config.location' not set. Loading default properties from classpath.");
            System.setProperty("spring.config.location", "classpath:/application.properties");
        }
		
		
		return application.sources(CkycApplication.class);
	}

}
