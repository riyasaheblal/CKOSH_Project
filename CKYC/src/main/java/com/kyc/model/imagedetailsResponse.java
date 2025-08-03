package com.kyc.model;

import java.util.List;
import java.util.Map;

public class imagedetailsResponse {

	private String poaType;
	private String poaDocType;
	private String poiType;
	private String poiDocType;
	private String guardianPoaAndPoiType;
	private String guardianPoaAndPoiDocType;
	private String guardianPoa;
	private List<Map<String,String>> currentAddress;
	
	public imagedetailsResponse(String poaType, String poaDocType, String poiType, String poiDocType,
			String guardianPoaAndPoiType, String guardianPoaAndPoiDocType, String guardianPoa) {
		super();
		this.poaType = poaType;
		this.poaDocType = poaDocType;
		this.poiType = poiType;
		this.poiDocType = poiDocType;
		this.guardianPoaAndPoiType = guardianPoaAndPoiType;
		this.guardianPoaAndPoiDocType = guardianPoaAndPoiDocType;
		this.guardianPoa = guardianPoa;
	}
	
	public List<Map<String, String>> getCurrentAddress() {
		return currentAddress;
	}

	public void setCurrentAddress(List<Map<String, String>> currentAddress) {
		this.currentAddress = currentAddress;
	}

	public imagedetailsResponse(String poaType, String poaDocType, String poiType, String poiDocType,
			String guardianPoaAndPoiType, String guardianPoaAndPoiDocType, String guardianPoa,
			List<Map<String, String>> currentAddress) {
		super();
		this.poaType = poaType;
		this.poaDocType = poaDocType;
		this.poiType = poiType;
		this.poiDocType = poiDocType;
		this.guardianPoaAndPoiType = guardianPoaAndPoiType;
		this.guardianPoaAndPoiDocType = guardianPoaAndPoiDocType;
		this.guardianPoa = guardianPoa;
		this.currentAddress = currentAddress;
	}

	public String getPoaDocType() {
		return poaDocType;
	}
	public void setPoaDocType(String poaDocType) {
		this.poaDocType = poaDocType;
	}
	public String getPoiDocType() {
		return poiDocType;
	}
	public void setPoiDocType(String poiDocType) {
		this.poiDocType = poiDocType;
	}
	public String getGuardianPoaAndPoiDocType() {
		return guardianPoaAndPoiDocType;
	}
	public void setGuardianPoaAndPoiDocType(String guardianPoaAndPoiDocType) {
		this.guardianPoaAndPoiDocType = guardianPoaAndPoiDocType;
	}
	public String getPoaType() {
		return poaType;
	}
	public void setPoaType(String poaType) {
		this.poaType = poaType;
	}
	public String getPoiType() {
		return poiType;
	}
	public void setPoiType(String poiType) {
		this.poiType = poiType;
	}
	public imagedetailsResponse(String poaType, String poiType) {
		super();
		this.poaType = poaType;
		this.poiType = poiType;
	}
	public String getGuardianPoaAndPoiType() {
		return guardianPoaAndPoiType;
	}
	public void setGuardianPoaAndPoiType(String guardianPoaAndPoiType) {
		this.guardianPoaAndPoiType = guardianPoaAndPoiType;
	}
	public String getGuardianPoa() {
		return guardianPoa;
	}
	public void setGuardianPoa(String guardianPoa) {
		this.guardianPoa = guardianPoa;
	}
	
	
	public imagedetailsResponse(String poaType, String poaDocType, String poiType, String poiDocType,
			String guardianPoaAndPoiType, String guardianPoaAndPoiDocType) {
		super();
		this.poaType = poaType;
		this.poaDocType = poaDocType;
		this.poiType = poiType;
		this.poiDocType = poiDocType;
		this.guardianPoaAndPoiType = guardianPoaAndPoiType;
		this.guardianPoaAndPoiDocType = guardianPoaAndPoiDocType;
	}
	public imagedetailsResponse(String poaType, String poiType, String guardianPoaAndPoiType) {
		super();
		this.poaType = poaType;
		this.poiType = poiType;
		this.guardianPoaAndPoiType = guardianPoaAndPoiType;
	}
	public imagedetailsResponse(String poaType, String poaDocType, String poiType, String poiDocType) {
		super();
		this.poaType = poaType;
		this.poaDocType = poaDocType;
		this.poiType = poiType;
		this.poiDocType = poiDocType;
	}
	
	
	
	
	
	
}
