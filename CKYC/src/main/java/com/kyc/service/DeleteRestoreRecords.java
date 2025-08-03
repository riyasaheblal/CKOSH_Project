package com.kyc.service;
import org.springframework.stereotype.Service;
import com.kyc.beans.ResponseBean;
import com.kyc.model.DeleteRestoreRecordsBulkRequest;
import com.kyc.model.DeleteRestoreRecordsRequest;
@Service
public interface DeleteRestoreRecords
{
    public ResponseBean getRecords(DeleteRestoreRecordsRequest request ,  DeleteRestoreRecordsBulkRequest bulkRequest);
}