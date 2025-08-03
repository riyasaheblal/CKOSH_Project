package com.kyc.serviceimpl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.kyc.BankMasterentity.BankMaster;
import com.kyc.bankMasterRepository.BankMasterRepository;
import com.kyc.bankMasterRepository.RecentModificationRepo;
import com.kyc.bankMasterRepository.SFTP_Manager;
import com.kyc.beans.ResponseBean;
import com.kyc.config.CommonConstants;
import com.kyc.config.PropertyReader;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.BankMaster1;
import com.kyc.model.BankUserFlag;
import com.kyc.model.bankMaster;
import com.kyc.service.BankManager;

import jakarta.servlet.http.HttpServletRequest;
@Service
public class bankManagerserviceimpl implements BankManager{

	@Autowired
	private SFTP_Manager sftp_Manager;
	//	@Autowired
	//	private BankMasterRepository bankrepository;
	@Autowired
	private errorcodeutility errodcode;
//	@Autowired
//	private RecentModificationRepo recentModRepo;
    static String version = PropertyReader.getProperty(CommonConstants.Project_Version);

	
	@Override
	public ResponseBean getbankdetails(String bankcode) {
		ResponseBean responsebean = new ResponseBean();
		try {
			//changes 12/03/2025 Riya
			bankMaster bankmaster =sftp_Manager.rootingQuery(bankcode);
			bankmaster.getRecordInBatches();
			BankMaster1 bank=new BankMaster1();
		
			System.out.println(bankmaster +"   :: BankMAster");
			if(bankmaster==null) {
				responsebean.setErrorCode(errodcode.ERRORCODE);
				responsebean.setMessage("Bank doesn't exist please check bank is exist or not");
				return responsebean ;
			}
			//	bankMaster bankmaster = bankrepository.rootingQuery(bankcode);
			//bankMaster bankdetails=	new bankMaster(bankmaster.getBankMasterName(),bankmaster.getBankMasterShortName(),bankmaster.getBankMasterInstitution(),bankmaster.getBankLogo());

			System.out.println("check");

			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
		//	System.out.println(inputFormat.parse(sftp_Manager.getRecentModDate()));
		//	System.out.println(inputFormat.parse(recentModRepo.getRecentModDate()));
			Date date =	sftp_Manager.getRecentModDate();
			System.out.println(date+ "Date i am getting as null ");
			System.out.println(date==null);
		
				
		//	Date date = inputFormat.parse(recentModRepo.getRecentModDate());
			Calendar calendar = Calendar.getInstance();

			if(date!=null) {
			calendar.setTime(date);
			calendar.add(Calendar.DATE, 3);
			}
			Date threeDaysLater = calendar.getTime();


			Date currentDate = new Date();

			String recentModification="N";

			
			if(date!=null) {
			if((currentDate.equals(date) || currentDate.equals(threeDaysLater)) ||
					(!currentDate.before(date) && !currentDate.after(threeDaysLater)))  {
				recentModification="Y";
			}
			}
//			String batchButtonFlag="N";
//
//			if(bankmaster.getRecordInBatches()==100) {
//				batchButtonFlag="Y";
//			}
			
			String validationType = bankmaster.getLoginValidation().equals("Y") 
                    ? "O" 
                    : "C";

            //System.out.println(validationType);


			System.out.println(recentModification);
//			System.out.println(bankmaster.getBatchCreationFlag()  +" indi");
//			System.out.println(bankmaster.getLegalBatchCreationFlag() + " legal");
			
			String getbulklimit = sftp_Manager.getbulklimit(bankcode);
			bank.setBankLogo(bankmaster.getBankLogo());
			bank.setBankMasterInstitution(bankmaster.getBankMasterInstitution());
			bank.setBankMasterName(bankmaster.getBankMasterName());
			bank.setBankMasterShortName(bankmaster.getBankMasterShortName());
			bank.setRecentModification(recentModification);
			bank.setProjectVersion(version);
			Integer recordInBatches = bankmaster.getRecordInBatches();
			BankUserFlag b=new BankUserFlag(recordInBatches, validationType, getbulklimit,bankmaster.getIndiCkycFlag(),bankmaster.getLegalCkycFlag(),bankmaster.getBatchCreationFlag(),bankmaster.getLegalBatchCreationFlag());
			bank.setFlag(b);
			
			
//			bankmaster.setBulkDeleteLimit(getbulklimit);
//			bankmaster.setRecentModification(recentModification);
	//		bankmaster.setBatchButtonFlag(batchButtonFlag);
	//		bankmaster.setLoginValidation(validationType);
	//		bankmaster.setBatchCreationFlag(bankmaster.getBatchCreationFlag());
		//	bankmaster.setLegalBatchCreationFlag(bankmaster.getLegalBatchCreationFlag());
			responsebean.setResponse(bank);
			responsebean.setErrorCode(errodcode.SUCCESSCODE);
			responsebean.setMessage("Bank Details Received Succesfully");
		}
		catch(NullPointerException ex) {
			responsebean.setErrorCode(errodcode.ERRORCODE);
			responsebean.setMessage("Bank doesn't exist");
		}
		return responsebean;
	}

}
