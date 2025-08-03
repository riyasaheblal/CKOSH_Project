package com.kyc.service;
import org.springframework.stereotype.Service;
import com.kyc.beans.ResponseBean;
import com.kyc.model.DeleteCustomerRequest;
import com.kyc.model.FormUpload;
import com.kyc.model.FormUploadLegal;
import com.kyc.model.PendingFormRequest;
import com.kyc.model.PendingRecordsRequest;
import com.kyc.model.RelatedCustomerReq;
import com.kyc.model.ReleatedResponse;
@Service
public interface LEPendingRecords
{
    public ResponseBean getpendingRecords(PendingRecordsRequest request);
    public ResponseBean getpendingform(PendingFormRequest request);
    public ResponseBean formUpload(FormUploadLegal request) ;
	public ResponseBean sendToChecker(PendingFormRequest request);
	public ResponseBean deleteCustomer(DeleteCustomerRequest request);
}
