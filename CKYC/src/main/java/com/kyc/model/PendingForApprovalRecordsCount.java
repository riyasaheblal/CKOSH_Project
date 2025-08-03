package com.kyc.model;

import java.util.List;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Configuration
public class PendingForApprovalRecordsCount {

	private int totalCount;
    public String error;
    private List <PendingForApprovalResponse> data;
    public int getTotalCount()
    {
        return totalCount;
    }
    public void setTotalCount (int totalCount)
    {
        this.totalCount = totalCount;
    }
    public String getError()
    {
        return error;
    }
    public void setError (String error)
    {
        this.error = error;
    }
    public List <PendingForApprovalResponse> getData()
    {
        return data;
    }
    public void setData (List <PendingForApprovalResponse> data)
    {
        this.data = data;
    }
}
