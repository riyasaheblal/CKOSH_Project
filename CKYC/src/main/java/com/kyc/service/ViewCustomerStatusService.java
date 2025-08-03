package com.kyc.service;
import org.springframework.stereotype.Service;
import com.kyc.beans.ResponseBean;
import com.kyc.model.ViewCustomerDetailsRequest;
import com.kyc.model.ViewCustomerStatusRequest;
@Service
public interface ViewCustomerStatusService
{
	public ResponseBean get_CustomerStatusResponse(ViewCustomerStatusRequest request);

	public ResponseBean getCustomerDetails(ViewCustomerDetailsRequest request);
}