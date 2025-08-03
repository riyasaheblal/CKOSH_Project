package com.kyc.service;
import org.springframework.stereotype.Service;
import com.kyc.beans.ResponseBean;
import com.kyc.model.RecentFixesRequest;
@Service
public interface RecentFixes
{
	public ResponseBean get_Recent_Fixes(RecentFixesRequest request);
}