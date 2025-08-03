package com.kyc.service;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.kyc.BankRepository.BranchMasterRepository;
import com.kyc.Bankentity.Branch_Master;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.Branch_MasterDTO;


@Service
public class BranchManagementService {


	@Autowired
	private BranchMasterRepository branchMasterRepository;
	@Autowired
	private errorcodeutility errorcode;

	public ResponseBean addbranch(String branchId, String branchName, String cersaiId) {
		ResponseBean response=new ResponseBean();
		if(branchId.isEmpty() ||  cersaiId.isEmpty() ||
				branchId==null ||  cersaiId==null	) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("branchid , cersaiid cannot be null");
			return response;
		}
		List<String> checkBranchId = branchMasterRepository.checkbranchId(branchId);
		if (checkBranchId != null && !checkBranchId.isEmpty()) {
		    response.setErrorCode(errorcode.ERRORCODE);
		    response.setMessage("BranchId already exists");
		    return response;
		}

		List<String> flag1 = branchMasterRepository.checkCersaiId(cersaiId);
		if (flag1 != null && !flag1.isEmpty()) {
		    response.setErrorCode(errorcode.ERRORCODE);
		    response.setMessage("CersaiId already exists");
		    return response;
		}


		else {
			try {
				if(branchName.isEmpty() || branchName==null){
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("branchname cannot be null");
					return response;
				}
				Timestamp timestamp = new Timestamp(System.currentTimeMillis());

				int flag = branchMasterRepository.AddBranch(branchName,branchId ,cersaiId,timestamp);
				if (flag>0) {
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage("Branch addded sucessfully");
					return response;	
				}
			}catch (Exception e) {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Branch already exist");
				return response;
			}
		}

		return response;
	}

	public ResponseBean updatebranch(String branchId, String cersaiId, String existbranchid) {
		ResponseBean response=new ResponseBean();
		try {

			Timestamp timestamp = new Timestamp(System.currentTimeMillis());
			int flag = branchMasterRepository.UpdateBranch(branchId,cersaiId,timestamp,existbranchid);
			System.out.println(flag);
			if (flag>0) {
				response.setErrorCode(errorcode.SUCCESSCODE);
				response.setMessage("Branch updated sucessfully");
				Branch_MasterDTO branch = branchMasterRepository.getBranch(branchId);
				response.setResponse(branch);	
			}else {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("no data present for update");
			}
		}catch (Exception e) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Duplicate Entry please check");
		}
		return response;

	}

	public ResponseBean getbranch(String branchId) {
		ResponseBean response=new ResponseBean();
		try {

			Branch_MasterDTO branch = branchMasterRepository.getBranch(branchId);
			System.out.println(branch+"+++++++++");
			if (branch!=null) {
				response.setErrorCode(errorcode.SUCCESSCODE);
				response.setMessage("Get Branch Data");
				response.setResponse(branch);	
			}else {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("No data present for this branch id ");
				response.setResponse(branch);
			}
		}catch (Exception e) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("getting an error please chcek "+" "+e.getMessage()+" ");}
		return response;

	}

	public ResponseBean deleteBranch(String branchid) {
		ResponseBean response=new ResponseBean();
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());

		try {
			int deletebranch = branchMasterRepository.deletebranch(branchid,timestamp);
			System.out.println(deletebranch);
			if(deletebranch>0) {
				response.setErrorCode(errorcode.SUCCESSCODE);
				response.setMessage("Branch deleted sucessfully");
			}else {
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("No data is present for delete  ");
			}
		}catch (Exception e) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Error occurred while deleting branch: " + e.getMessage());
		}
		return response;

	}

	public ResponseBean getdeletedBranches() {
		ResponseBean response=new ResponseBean();
		List<Branch_Master> deletedBranch = branchMasterRepository.getdeletedBranch();
		response.setErrorCode(errorcode.SUCCESSCODE);
		response.setMessage("Deleted Branches Records");
		response.setResponse(deletedBranch);
		return response;
	}

	public ResponseBean getAllbranch() {
		ResponseBean response=new ResponseBean();

		List<Branch_Master> branches_in_db = branchMasterRepository.findbranches();
		List<Map<String, String>> adminBranches = new ArrayList<>();
		for (Branch_Master branch : branches_in_db) {
			
			Map<String, String> branches = new HashMap<>();
			branches.put("bankId", branch.getBranch_id());
			branches.put("bankName", branch.getBranch_name());
			branches.put("cersaiID", branch.getCersaiId());
			adminBranches.add(branches);
		}
		response.setErrorCode(errorcode.SUCCESSCODE);
		response.setMessage("List of branch");
		response.setResponse(adminBranches);
		return response;
	}

	public ResponseBean updateDeletebr(String branchId) {
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		ResponseBean response=new ResponseBean();

		int updatedeletebranch = branchMasterRepository.updatedeletebranch(branchId, timestamp);
		if(updatedeletebranch>0) {
		response.setErrorCode(errorcode.SUCCESSCODE);	
		response.setMessage("Please check Your bank is Active Now");
		Branch_MasterDTO branch = branchMasterRepository.getBranch(branchId);
		response.setResponse(branch);
		}else {
			response.setErrorCode(errorcode.ERRORCODE);	
			response.setMessage("Please Check weather this branchID exist or not");
		
		}
		return response;
	}
	

}
