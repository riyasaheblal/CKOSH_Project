package com.kyc.model;


import java.util.List;
import java.util.Map;

public class imagedetailsLegalResponse {

	private String poaType;
	private String poaDocType;
	private String poiType;
	private String poiDocType;
	
	
	public imagedetailsLegalResponse(String poaType, String poaDocType, String poiType, String poiDocType) {
		super();
		this.poaType = poaType;
		this.poaDocType = poaDocType;
		this.poiType = poiType;
		this.poiDocType = poiDocType;
		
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

	
	
	
	
	
	
}

