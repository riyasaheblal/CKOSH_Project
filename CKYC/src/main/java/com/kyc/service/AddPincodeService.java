package com.kyc.service;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.CkycCityMasterRepository;
import com.kyc.Bankentity.CKYCCityMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.RecentlyAddedPincodesResponse;
import com.kyc.model.StateDto;
import com.kyc.model.pincodehandle;


@Service
public class AddPincodeService {

	@Autowired
	private CkycCityMasterRepository cityMasterRepository;
	@Autowired
	private errorcodeutility errorcode;

	//santosh s
	public ResponseBean getAddedPincodes(String userid) {
		ResponseBean response = new ResponseBean();

		List<CKYCCityMaster> list = new ArrayList<>();
		List<RecentlyAddedPincodesResponse> finalList = new ArrayList<>();
		try {
			list = cityMasterRepository.findByUpdatedBy(userid);
		} catch (Exception e) {
			response.setErrorCode(1);
			response.setMessage("Some Error occurred while getting recently added pincode list by user.");
			e.printStackTrace();
			return response;
		}

		if(list.size() > 0) {

			for(CKYCCityMaster pin : list) {
				RecentlyAddedPincodesResponse pincodeResponse = new RecentlyAddedPincodesResponse();
				pincodeResponse.setAddedAt(new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a").format(pin.getUpdatedOn()));
				pincodeResponse.setDistrict(pin.getDistrict());
				pincodeResponse.setPincode(pin.getPinCode());
				pincodeResponse.setStateCode(pin.getStateCode());
				pincodeResponse.setStateName(pin.getStateName());
				pincodeResponse.setAddedBy(pin.getUpdatedBy());
				finalList.add(pincodeResponse);
			}

			response.setErrorCode(errorcode.SUCCESSCODE);
			response.setMessage("Recently Added Pincodes Fetched Successfully");
			response.setResponse(finalList);
			return response;
		}

		response.setErrorCode(errorcode.ERRORCODE);
		response.setMessage("No recently added pincodes found by user.");
		return response;

	}



	public  ResponseBean addpincodeckyc(String pincode, String districtName, String stateCode, String token,String updatedBy,String stateName,String button) {
		ResponseBean response= new ResponseBean();

		String text = null;
		try {
			if(pincode.length()!=6 || pincode.isEmpty()){
				text="Please check pincode digit it must be 6 digit pincode";	
				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage(text);
				return response;
			}
			Map<String, Object> result = cityMasterRepository.checkPincode(pincode);
			System.out.println(result);
			if(result==null || result.isEmpty()) {
				Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
				if ( !districtName.isEmpty() &&  !stateCode.isEmpty() && !stateName.isEmpty()) {
					System.out.println(" pincode::"+pincode+"  districtName::"+districtName+"  stateName:: "+stateName+"  stateCode::"+stateCode+" updatedBy::"+updatedBy+"  currentTimestamp::"+currentTimestamp);
					int rowsInserted = cityMasterRepository.insertFileUploadData(pincode, districtName, stateName, stateCode, updatedBy, currentTimestamp);				
					if(rowsInserted>0) {
						text="Pincode added successfully";
						System.out.println(text);
						response.setErrorCode(errorcode.SUCCESSCODE);
						response.setMessage(text);
						return response;
					}
					else {
						System.out.println("Issue while inserting pincode");
						response.setErrorCode(errorcode.ERRORCODE);
						response.setMessage("Issue while inserting pincode");
						return response;
					}
				}
				else {
					text="Please fill all data";
					System.out.println(text);

					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage(text);
					return response;
				}

			}
			else {

				if ( districtName.isEmpty() ||  stateCode.isEmpty() || stateName.isEmpty()) {
					response.setErrorCode(errorcode.ERRORCODE);
					response.setMessage("Please fill alll data");
					return response;
				}
				if(button.isEmpty() || button==null) {
					//	String name="pincode:: "+ pincode+" districtName:: "+ districtName+" state:: "+stateName;
					response.setErrorCode(errorcode.Misc);
					pincodehandle pincodehandle=new pincodehandle();
					pincodehandle.setDistrictName(districtName);
					pincodehandle.setPinCode(pincode);
					pincodehandle.setState(stateName);
					response.setResponse(pincodehandle);
					response.setMessage("Already Exist ");
					return response;
				}
				if ("OK".equals(button) ) {
					Timestamp timestamp = new Timestamp(System.currentTimeMillis());
					// Ensure you are calling the updatePincode method correctly here
					int rowsUpdated = cityMasterRepository.updatePincode(pincode,stateCode, districtName, stateName, updatedBy, timestamp);
					if (rowsUpdated > 0) {
						response.setErrorCode(errorcode.SUCCESSCODE);
						response.setMessage("Pincode updated successfully");
						return response;
					} else {
						response.setErrorCode(errorcode.SUCCESSCODE);
						response.setMessage("No pincode found to update\", errorcode.ERRORCODE");
						return response;
					}
				}
				if ("Cancel".equals(button)) {
					//	text="The pincode already exists! The details of the existing pincode are shown below\nPincode:- " + pincode + " , District:- " + districtName + " , State:- " + stateName + "\nIf in case if you wish to update? Then Please press the OK button";
					text="Pincode Change Cancelled";
					response.setErrorCode(errorcode.SUCCESSCODE);
					response.setMessage(text);
					return response;
				}

				response.setErrorCode(errorcode.ERRORCODE);
				response.setMessage("Please check the button field");
				return response;

			} 
		} catch (Exception e) {
			e.printStackTrace();
			text="error, An error occurred while processing the request.";
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage(text);
			return response;		
		}


	}

	public ResponseBean insertpincodeckyc(String failedpincode, String districtName, String token,String userid) {
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		ResponseBean response= new ResponseBean();
		if(failedpincode.isEmpty() || districtName.isEmpty()) {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Please enter district name and failed pincode");
			return response;
		}
		int rowsUpdated = cityMasterRepository.updateFailedPincode(failedpincode, districtName, userid, timestamp);
		if (rowsUpdated > 0) {
			response.setErrorCode(errorcode.SUCCESSCODE);
			response.setMessage("Pincode updated successfully");
			return response;
		} else {
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("No pincode found to update\", errorcode.ERRORCODE");
			return response;
		}
	}

	public ResponseBean getstate() {
		ResponseBean response= new ResponseBean();

		List<Object[]> result = cityMasterRepository.getStateName();
		List<StateDto> stateDtos = new ArrayList<>();
		for (Object[] row : result) {
			String stateCode = (String) row[0];
			String stateName = (String) row[1];
			stateDtos.add(new StateDto(stateCode, stateName));
		}
		response.setResponse(stateDtos);
		response.setMessage("Getting state and statecode");
		response.setErrorCode(errorcode.SUCCESSCODE);		
		return response;

	}

	public ResponseBean getfailedpincode() {
		ResponseBean response= new ResponseBean();

		List<String> failedPincode = cityMasterRepository.getFailedPincode();
		response.setResponse(failedPincode);
		response.setMessage("Failed Pincode");
		response.setErrorCode(errorcode.SUCCESSCODE);
		return response;
	}
}
