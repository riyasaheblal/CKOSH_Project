package com.kyc.service;
import org.springframework.stereotype.Service;
import com.kyc.beans.ResponseBean;
import com.kyc.model.ProbableMatchRequest;
@Service
public interface ProbableMatch
{
	public ResponseBean get_ProbableMatch_Records(ProbableMatchRequest request);
	
	public ResponseBean get_leProbableMatch_Records (ProbableMatchRequest request);
}