package com.kyc.model;

public class DashboardCountsDTOLapsed {

	private Long legallapsedRecord;
	private Long legalprobableMatch;
	private Long legalfailedRecord;
	private Long legaldeletedRecord;

	

	public Long getLegaldeletedRecord() {
		return legaldeletedRecord;
	}

	public DashboardCountsDTOLapsed(Long legallapsedRecord, Long legalprobableMatch, Long legalfailedRecord,
			Long legaldeletedRecord) {
		super();
		this.legallapsedRecord = legallapsedRecord;
		this.legalprobableMatch = legalprobableMatch;
		this.legalfailedRecord = legalfailedRecord;
		this.legaldeletedRecord = legaldeletedRecord;
	}

	
	
	public void setLegaldeletedRecord(Long legaldeletedRecord) {
		this.legaldeletedRecord = legaldeletedRecord;
	}

	public Long getLegallapsedRecord() {
		return legallapsedRecord;
	}

	public void setLegallapsedRecord(Long legallapsedRecord) {
		this.legallapsedRecord = legallapsedRecord;
	}

	public Long getLegalprobableMatch() {
		return legalprobableMatch;
	}

	public void setLegalprobableMatch(Long legalprobableMatch) {
		this.legalprobableMatch = legalprobableMatch;
	}

	public Long getLegalfailedRecord() {
		return legalfailedRecord;
	}

	public void setLegalfailedRecord(Long legalfailedRecord) {
		this.legalfailedRecord = legalfailedRecord;
	}

}
