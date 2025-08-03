package com.kyc.service;
import org.springframework.stereotype.Service;
import com.kyc.beans.ResponseBean;
import com.kyc.model.FailedRecordsRequest;
import com.kyc.model.PendingFormRequest;

@Service
public interface FailedRecords
{
    public ResponseBean getFailed_Records(FailedRecordsRequest request);
    public ResponseBean updateFailedRecords(FailedRecordsRequest request);
}