package com.kyc.model;

import java.util.List;

import org.apache.commons.csv.CSVRecord;

public class FileProcessingResult {
	
	private final List<CSVRecord> records;
    private final String[] headers;

    public FileProcessingResult(List<CSVRecord> records, String[] headers) {
        this.records = records;
        this.headers = headers;
    }

    public List<CSVRecord> getRecords() {
        return records;
    }

    public String[] getHeaders() {
        return headers;
    }

}
