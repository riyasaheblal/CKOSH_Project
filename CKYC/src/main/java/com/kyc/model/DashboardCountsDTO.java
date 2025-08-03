package com.kyc.model;

public class DashboardCountsDTO {
	private Long lapsedRecord;
	private Long probableMatch;
	private Long failedRecord;
	private Long batches;
	private Long deletedRecord;

	public DashboardCountsDTO(Long lapsedRecord, Long probableMatch, Long failedRecord, Long batches,
			Long deletedRecord) {
		super();
		this.lapsedRecord = lapsedRecord;
		this.probableMatch = probableMatch;
		this.failedRecord = failedRecord;
		this.batches = batches;
		this.deletedRecord = deletedRecord;
	}

	public Long getDeletedRecord() {
		return deletedRecord;
	}

	public void setDeletedRecord(Long deletedRecord) {
		this.deletedRecord = deletedRecord;
	}

	public Long getLapsedRecord() {
		return lapsedRecord;
	}

	public void setLapsedRecord(Long lapsedRecord) {
		this.lapsedRecord = lapsedRecord;
	}

	public Long getProbableMatch() {
		return probableMatch;
	}

	public void setProbableMatch(Long probableMatch) {
		this.probableMatch = probableMatch;
	}

	public Long getFailedRecord() {
		return failedRecord;
	}

	public void setFailedRecord(Long failedRecord) {
		this.failedRecord = failedRecord;
	}

	public Long getBatches() {
		return batches;
	}

	public void setBatches(Long batches) {
		this.batches = batches;
	}

}
