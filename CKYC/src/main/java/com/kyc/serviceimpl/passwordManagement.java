package com.kyc.serviceimpl;

import org.springframework.stereotype.Service;

@Service
public class passwordManagement {
	 public static String validatePassword(String password) {
	        // Check minimum and maximum length
	        if (password.length() < 8 || password.length() > 14) {
	            return "Password must be between 8 and 14 characters.";
	        }

	        // Check for at least one lowercase letter
	        if (!password.matches(".*[a-z].*")) {
	            return "Password must contain at least one lowercase letter.";
	        }

	        // Check for at least one uppercase letter
	        if (!password.matches(".*[A-Z].*")) {
	            return "Password must contain at least one uppercase letter.";
	        }

	        // Check for at least one digit
	        if (!password.matches(".*\\d.*")) {
	            return "Password must contain at least one numerical digit.";
	        }

	        // Check for at least one special character
	        if (!password.matches(".*[@#$%^&+=!].*")) {
	            return "Password must contain at least one special character (e.g., @, #, $, %, etc.).";
	        }

	        // Check for no whitespace
	        if (password.matches(".*\\s.*")) {
	            return "Password must not contain any whitespace.";
	        }

	        return "Password is valid.";
	    }
}
