package com.kyc.utility;

import java.text.SimpleDateFormat;

import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.context.annotation.Configuration;

@Configuration
public class jsonExtractor {


	public String getCity(String detailsinJson) {
		try {  JSONObject jsonObject = new JSONObject(detailsinJson);
		System.out.println(detailsinJson);
		String city = jsonObject.getString("city_town_village");

		return city;}
		catch(JSONException w) {
			return "";
		}

	}


	public String getLegalEntityName(String legalentityname) {
		try { 	JSONObject jsonObject = new JSONObject(legalentityname);
		String legalName = jsonObject.getString("legalentityname");
		return legalName;

		}
		catch(JSONException w) {
			return "";
		}
	}


	public String getremarks(String detailsinJson) {
		try {    JSONObject jsonObject = new JSONObject(detailsinJson);

		String remarks = jsonObject.getString("remarks");

		return remarks;
		}
		catch(JSONException w) {
			return "";
		}
	}

	public String getfaxNo(String detailsinJson) {
		try {     JSONObject jsonObject = new JSONObject(detailsinJson);

		String faxNo = jsonObject.getString("faxNo");

		return faxNo;
		}
		catch(JSONException w) {
			return "";
		}
	}

	public String getofficePhoneNo(String detailsinJson) {
		try {     JSONObject jsonObject = new JSONObject(detailsinJson);

		String officePhoneNo = jsonObject.getString("officePhoneNo");

		return officePhoneNo;
		}
		catch(JSONException w) {
			return "";
		}
	}

	public String gethomePhoneNo(String detailsinJson) {
		try {     JSONObject jsonObject = new JSONObject(detailsinJson);

		String homePhone = jsonObject.getString("homePhoneNo");

		return homePhone;
		}
		catch(JSONException w) {
			return "";
		}
	}


}
