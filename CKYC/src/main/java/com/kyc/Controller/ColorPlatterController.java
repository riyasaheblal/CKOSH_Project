package com.kyc.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.ColorCombination;
import com.kyc.model.DataString;
import com.kyc.model.ThemeConfig;
import com.kyc.serviceimpl.jwtutil;
import com.kyc.serviceimpl.tokenValidator;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin
@RestController
@RequestMapping("/")
public class ColorPlatterController {

	private static final Logger logger = LoggerFactory.getLogger(ColorPlatterController.class);
	private static final String DEFAULT_THEME = "L";

	@Autowired
	private jwtutil jwtUtil;

	@Autowired
	private tokenValidator tokenValidator;

	@Autowired
	private errorcodeutility errorCodeUtility;

	@Autowired
	private UserLoginRepo userRepo;

	@PostMapping("/themeSettings")
	public ResponseEntity<ResponseBean> handleColorConfig(@RequestBody ThemeConfig request) {
		ResponseBean response = new ResponseBean();

		String token = request.getToken();
		logger.info("Received token: {}", token);

		if (!tokenValidator.validateToken(token)) {
			logger.warn("Token validation failed. User not authenticated.");
			System.out.println("Token validation failed. User not authenticated.");
			response.setMessage(errorCodeUtility.colorPlattererr);
			response.setErrorCode(errorCodeUtility.unAuthenticated);
			return ResponseEntity.ok(response);
		}

		// Defensive initialization of nested fields if missing
		if (request.getColorCombination() == null) {
			request.setColorCombination(new ColorCombination());
		}
		if (request.getDataString() == null) {
			request.setDataString(new DataString());
		}

		String userId = jwtUtil.extractuserId(token);
		logger.info("Extracted userId: {}", userId);

		String colorConfigJson = userRepo.getSetting(userId);
		logger.debug("Color config JSON from DB: {}", colorConfigJson);

		ThemeConfig existingConfig = parseConfigOrDefault(colorConfigJson);

		logger.debug("Existing config before update: {}", existingConfig);

		// Update existing config with incoming request data
		updateThemeConfig(request, existingConfig);

		// Persist updated config to DB
		int updateCount = userRepo.updateSetting(userId, existingConfig.getTheme(), existingConfig.isShowDateFlag(),
				existingConfig.getColorCombination().getPrimary(), existingConfig.getColorCombination().getSecondary(),
				existingConfig.getColorCombination().getTertiary(),
				existingConfig.getColorCombination().getQuaternary(),
				existingConfig.getDataString().getPendingNewRecord());

		logger.info("DB update count: {}", updateCount);

		response.setResponse(existingConfig);
		response.setErrorCode(0);

		return ResponseEntity.ok(response);
	}

	public ThemeConfig parseConfigOrDefault(String json) {

		ObjectMapper objectMapper = new ObjectMapper();
		if (json == null || json.trim().isEmpty()) {
			return defaultThemeConfig();
		}
		try {
			ThemeConfig config = objectMapper.readValue(json, ThemeConfig.class);
			if (config.getTheme() == null || config.getTheme().trim().isEmpty()) {
				config.setTheme(DEFAULT_THEME);
			}
			if (config.getColorCombination() == null) {
				config.setColorCombination(new ColorCombination());
			}
			if (config.getDataString() == null) {
				config.setDataString(new DataString());
			}
			return config;
		} catch (Exception e) {
			logger.error("Failed to parse JSON config: {}", e.getMessage());
			return defaultThemeConfig();
		}
	}

	private ThemeConfig defaultThemeConfig() {
		ThemeConfig config = new ThemeConfig();
		config.setTheme(DEFAULT_THEME);
		config.setColorCombination(new ColorCombination());
		config.setDataString(new DataString());
		return config;
	}

	private void updateThemeConfig(ThemeConfig request, ThemeConfig existingConfig) {
		// Theme
		if (request.getTheme() != null && !request.getTheme().trim().isEmpty()) {
			existingConfig.setTheme(request.getTheme());
		} else if (existingConfig.getTheme() == null || existingConfig.getTheme().trim().isEmpty()) {
			existingConfig.setTheme(DEFAULT_THEME);
		}

		if (request.isShowDateFlag()) {
			existingConfig.setTheme(request.getTheme());
		}

		// ColorCombination
		ColorCombination reqColors = request.getColorCombination();
		if (reqColors != null) {
			ColorCombination existingColors = existingConfig.getColorCombination();
			if (existingColors == null) {
				existingColors = new ColorCombination();
				existingConfig.setColorCombination(existingColors);
			}
			if (reqColors.getPrimary() != null && !reqColors.getPrimary().trim().isEmpty()) {
				existingColors.setPrimary(reqColors.getPrimary());
			}
			if (reqColors.getSecondary() != null && !reqColors.getSecondary().trim().isEmpty()) {
				existingColors.setSecondary(reqColors.getSecondary());
			}
			if (reqColors.getTertiary() != null && !reqColors.getTertiary().trim().isEmpty()) {
				existingColors.setTertiary(reqColors.getTertiary());
			}
			if (reqColors.getQuaternary() != null && !reqColors.getQuaternary().trim().isEmpty()) {
				existingColors.setQuaternary(reqColors.getQuaternary());
			}
		}

		// DataString
		DataString reqData = request.getDataString();
		if (reqData != null) {
			DataString existingData = existingConfig.getDataString();
			if (existingData == null) {
				existingData = new DataString();
				existingConfig.setDataString(existingData);
			}
			if (reqData.getPendingNewRecord() != 0) {
				existingData.setPendingNewRecord(reqData.getPendingNewRecord());
			}
		}
	}
}