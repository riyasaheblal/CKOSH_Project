package com.kyc.service;

import org.springframework.stereotype.Service;

import com.kyc.beans.ResponseBean;
import com.kyc.model.MyProfileRequest;
import com.kyc.model.ProfileRequest;

@Service
public interface MyProfileService {

	ResponseBean updateProfileDetails(MyProfileRequest request);

	ResponseBean getProfileDetails(ProfileRequest request);

}
