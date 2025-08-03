package com.kyc.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DataString {
    private int pendingNewRecord  = 3;

    public int getPendingNewRecord() {
        return pendingNewRecord;
    }

    public void setPendingNewRecord(int pendingNewRecord) {
        this.pendingNewRecord = pendingNewRecord;
    }
    
    @Override
    public String toString() {
        return String.format("{\"pendingNewRecord\": %d}", pendingNewRecord);
    }

}
