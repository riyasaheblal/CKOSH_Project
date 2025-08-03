package com.kyc.constant;

import org.springframework.context.annotation.Configuration;

@Configuration
public class errorcodeutility {
public int SUCCESSCODE = 0;
public int ERRORCODE =1;
public int unAuthenticated = 2;
public int passwordExpired=3;
public int fileNotFound=4;
public int Misc=5;
public String colorPlattererr="Error fetching theme";
public String fileMissMatchErr="Invalid file type please use .xlsx filetype";
public String reLoginMsg="Kindly Re-login";
public String tokenMisMatch="JWT signature does not match";
}
