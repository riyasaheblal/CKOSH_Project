package com.kyc.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;
import com.kyc.bankMasterRepository.SFTP_Manager;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.BranchInfo;
import com.kyc.model.CKYC_Branch;
import com.kyc.model.CkycBulkAssigned;

@Service
public class CkycBulk {
	@Autowired
	private errorcodeutility errorCode;
	@Autowired
	private SFTP_Manager bank_master;
	@Autowired
	private UserLoginRepo userrepo;
	@Autowired
	private Ckyc_customerRepository ckycdata;
	@Autowired
	private Ckyc_customer_legal_Repository ckycdatarelated;
	
	
	public ResponseBean saveData(CkycBulkAssigned request, String bankCode, String userId) {
		ResponseBean response = new ResponseBean();
		try {
			UserMaster user = userrepo.findbyUserName(userId);
			Integer role = user.getRole();
			String userBranch = user.getBranch();

			List<BranchInfo> branchList = request.getBranchId();
			String fromDate = request.getFromDate();
			String toDate = request.getToDate();
			String entity = request.getEntity();
			String all = request.getAll();

			if (entity == null || entity.isEmpty()) {
				return buildErrorResponse("Please select which report you want: Legal/Individual");
			}

			if (branchList == null || branchList.isEmpty()) {
				return buildErrorResponse("please select atleast one branch IDs.");

			//	return buildErrorResponse("You must provide between 1 and 5 branch IDs.");
			}
			

			if (role == 40 || role == 50 && all.equals("N")) {
				return handleMakerChecker(role, branchList, userBranch, fromDate, toDate, entity, userId);
			}

			if (role == 1) {
				return handleAdmin(role, branchList, fromDate, toDate, entity, all, bankCode, userId);
			}

			return buildErrorResponse("Invalid role or unhandled role logic.");
		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorCode.ERRORCODE);
			response.setMessage("An unexpected error occurred.");
			return response;
		}
	}




	private ResponseBean handleAdmin(int role, List<BranchInfo> branchList, String fromDate, String toDate, 
			String entity, String all, String bankCode, String userId) {
		ResponseBean response = new ResponseBean();
	
		if (!checkFlag(bankCode)) {
			return buildErrorResponse("You can click on this button only once in a day");
		}

		LocalDateTime now = LocalDateTime.now();
		LocalDateTime startDate = now.minusMonths(1);

		String branchIdsCsv;

		if ("Y".equals(all)) {
			List<CKYC_Branch> dataList = "L".equals(entity)
					? ckycdatarelated.getAlldataInd(startDate, now)
							: ckycdata.getAlldataInd(startDate, now);
			branchIdsCsv = dataList.stream()
			        .map(branch -> String.valueOf(branch.getBranch_id())) // Convert Integer to String
			        .collect(Collectors.joining(","));


		} else {
//			if (branchList.size() < 1 || branchList.size() > 5) {
//				return buildErrorResponse("You can select a maximum of 5 Branch IDs.");
//			}
			branchIdsCsv = branchList.stream()
					.map(BranchInfo::getBranchId)
					.collect(Collectors.joining(","));
		}

		int updateFlag = bank_master.insertflag(bankCode, now);
		System.out.println("branch_id length: " + branchIdsCsv.length());
		System.out.println("branch_id value: " + branchIdsCsv);

		int insertFlag = userrepo.insertflag(now, fromDate, toDate, branchIdsCsv, entity, userId);

		if (insertFlag == 1 && updateFlag == 1) {
			response.setErrorCode(errorCode.SUCCESSCODE);
			response.setMessage("CKYC data assigned successfully. You will receive the report tomorrow.");
		} else {
			response.setErrorCode(errorCode.ERRORCODE);
			response.setMessage("CKYC assignment failed.");
		}

		response.setResponse(branchIdsCsv);
		return response;
	}


	private ResponseBean handleMakerChecker(int role, List<BranchInfo> branchList, String userBranch, 
			String fromDate, String toDate, String entity, String userId) {
		ResponseBean response = new ResponseBean();

		if (branchList.size() != 1) {
			return buildErrorResponse("For Maker/Checker, only one Branch ID must be selected.");
		}

		String selectedBranch = branchList.get(0).getBranchId();
		if (!selectedBranch.equals(userBranch)) {
			return buildErrorResponse("Selected branch does not match your assigned branch.");
		}

		LocalDateTime now = LocalDateTime.now();
		int insertFlag = userrepo.insertflag(now, fromDate, toDate, selectedBranch, entity, userId);

		if (insertFlag == 1) {
			response.setErrorCode(errorCode.SUCCESSCODE);
			response.setMessage("CKYC ASSIGNED BULK PROCESSED SUCCESSFULLY FOR MAKER/CHECKER.");
		} else {
			response.setErrorCode(errorCode.ERRORCODE);
			response.setMessage("CKYC BULK ASSIGNMENT FAILED FOR MAKER/CHECKER.");
		}

		return response;
	}


	private boolean checkFlag(String bankCode) {
		String flag = bank_master.checkflag(bankCode);
		System.out.println(flag+ "   "+"Y".equals(flag));
		if ("Y".equals(flag)) {
			int checkTime = bank_master.checktime(bankCode);
			System.out.println(checkTime != 1);
			return checkTime != 1;
		}
		return true;
	}
	
	private ResponseBean buildErrorResponse(String message) {
	    ResponseBean response = new ResponseBean();
	    response.setErrorCode(errorCode.ERRORCODE);
	    response.setMessage(message);
	    return response;
	}



}
