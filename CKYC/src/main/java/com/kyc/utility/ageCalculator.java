package com.kyc.utility;

import org.springframework.context.annotation.Configuration;

import java.text.ParseException;
import java.text.SimpleDateFormat;import org.json.JSONObject;
import java.time.LocalDate;
import java.util.Date;
import java.time.Month;
import java.time.Period;
import java.time.ZoneId;
@Configuration
public class ageCalculator {

	public int agecalcluatefromjson(String detailsinJson) {
		
		    JSONObject jsonObject = new JSONObject(detailsinJson);

		    if (!jsonObject.has("dob") || jsonObject.isNull("dob") || jsonObject.getString("dob").isEmpty()) {
	            return 0; // Return 0 if no valid dob found
	        }

		    String dateofbirth = jsonObject.getString("dob");
		    
		    SimpleDateFormat formatter = new SimpleDateFormat("MMM d, yyyy hh:mm:ss a");

		Date year = null;
		try {
			year = formatter.parse(dateofbirth);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			
			e.printStackTrace(); 
			return 0;
		}
        LocalDate dob = year.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate today = LocalDate.now();
        
        if (dob != null && today != null) {
            return Period.between(dob, today).getYears(); }
          return 0;
	}
	
}
