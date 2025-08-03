package com.kyc.service;
import org.springframework.stereotype.Service;
import com.kyc.beans.ResponseBean;
import com.kyc.model.DeleteCustomerRequest;
import com.kyc.model.FormUpload;
import com.kyc.model.PendingFormRequest;
import com.kyc.model.PendingRecordsRequest;
@Service
public interface PendingRecords
{
    public ResponseBean getpendingRecords(PendingRecordsRequest request);
    public ResponseBean getpendingform(PendingFormRequest request);
    public ResponseBean getpendingform1(PendingFormRequest request);

    public ResponseBean formUpload(FormUpload request) ;
	public ResponseBean sendToChecker(PendingFormRequest request);
	public ResponseBean deleteCustomer(DeleteCustomerRequest request);
}
