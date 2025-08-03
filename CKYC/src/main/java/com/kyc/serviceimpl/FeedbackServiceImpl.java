package com.kyc.serviceimpl;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.kyc.BankRepository.FeedbackRepository;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.Feedback;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.service.FeedbackService;

@Service
public class FeedbackServiceImpl implements FeedbackService {

	@Autowired
	private FeedbackRepository feedbackRepository;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private UserLoginRepo repo;
	@Autowired
	private Environment environment;

	@Override
	@Transactional
	public ResponseBean storeUserFeedback(String user, String userId, String remarks, String feedbackType,
			String userRole, String bankName, MultipartFile file, String userConsent) {

		ResponseBean response = new ResponseBean();
		String storagePath = environment.getProperty("storage.path1");
		String filePath = null;
		try {
//			UserMaster dbUser = repo.findbyUserName(userId);
//			if (!dbUser.getRole().equals(1)) {
//				response.setErrorCode(errorcode.ERRORCODE);
//				response.setMessage("Unauthorized User...Only admin can submit feedback");
//				return response;
//			}
			Feedback feedbackDbUser = feedbackRepository.findByUserId(userId);
			if (feedbackDbUser != null) {
				LocalDate today = feedbackDbUser.getTimestamp().toInstant().atZone(ZoneId.systemDefault())
						.toLocalDate();
				if (today.equals(LocalDate.now())) {
					response.setErrorCode(1);
					response.setMessage("User can submit feedback only once a day");
					return response;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Something went wrong while getting user details...Try again later");
			return response;
		}

		try {

			String isFilePresent = "N";
			if (file != null) {
				if (file.getSize() < 10 * 2024 * 2024 && (file.getOriginalFilename().endsWith(".txt")
						|| file.getOriginalFilename().endsWith(".zip"))) {
					
					if(!new File(storagePath).exists()) {
						response.setErrorCode(errorcode.ERRORCODE);
						response.setMessage("Something went wrong while uploading the file. If possible, please proceed without file until the issue is resolved.");
						return response;
					}
					filePath = storagePath + File.separator + bankName + File.separator + "ApplicationFeedback" + File.separator + userId;
					if(!new File(filePath).exists()) {
						new File(filePath).mkdirs();
					}
					filePath += File.separator + file.getOriginalFilename();
					isFilePresent = "Y";
					file.transferTo(new File(filePath));

				} else {
					response.setMessage("Only .zip or .txt file formats are allowed, size limit less than 10MB.");
					response.setErrorCode(errorcode.ERRORCODE);
					return response;
				}
			}

			Timestamp stamp = Timestamp.from(Instant.now());
			feedbackRepository.updateBankMasterFeedbackFlag(bankName);
			feedbackRepository.storeUserFeedback(userId, remarks, feedbackType, userRole, bankName, user, isFilePresent,stamp,userConsent);
			response.setErrorCode(errorcode.SUCCESSCODE);
			response.setMessage("Feedback Submitted Successfully..!");
			return response;
		} catch (Exception e) {
			e.printStackTrace();
			if(filePath != null) {
				try {
					Files.delete(Paths.get(filePath));
					Files.delete(Paths.get(filePath).getParent());
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			}
			response.setErrorCode(errorcode.ERRORCODE);
			response.setMessage("Something went wrong while submitting feedback.");
			return response;
		}

	}

}
