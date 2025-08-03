package com.kyc.service;
import org.springframework.stereotype.Service;
import com.kyc.beans.ResponseBean;
import com.kyc.model.LEFailedRecordsRequest;
/**
 *
 * @author shubham.k
 */
@Service
public interface LEFailedRecords
{
    public ResponseBean getLE_Failed_Records(LEFailedRecordsRequest request);
    public ResponseBean leUpdateFailedRecords(LEFailedRecordsRequest request);
}