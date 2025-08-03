package com.kyc.serviceimpl;
import java.security.SecureRandom;

import org.springframework.stereotype.Service;


@Service
public class PasswordGenerator {
    private static final String[] OBJECT_NAMES = {"Laptop", "Tablet", "Phone", "Keyboard", "Monitor", "Mouse", "Speaker", "Router", "Camera", "Charger"};
    private static final String SPECIAL_CHARACTERS = "@#%*()-_=+<>?";
    private static final String NUMERIC_DIGITS = "123456789";
    private static final SecureRandom random = new SecureRandom();

    public static String getRandomObjectName() {
        return OBJECT_NAMES[random.nextInt(OBJECT_NAMES.length)];
    }

    public  String generatePassword() {
        String objectName = getRandomObjectName();

        // Ensure object name has at least one capital letter
        if (!objectName.matches(".*[A-Z].*")) {
            objectName = Character.toUpperCase(objectName.charAt(0)) + objectName.substring(1);
        }

        // Generate at least one special character and one numeric digit
        StringBuilder specialChars = new StringBuilder();
        StringBuilder numericDigits = new StringBuilder();

        int specialCharCount = 1 + random.nextInt(2); // At least 1, can be more
        int numericCount = 1 + random.nextInt(2); // At least 1, can be more

        for (int i = 0; i < specialCharCount; i++) {
            specialChars.append(SPECIAL_CHARACTERS.charAt(random.nextInt(SPECIAL_CHARACTERS.length())));
        }

        for (int i = 0; i < numericCount; i++) {
            numericDigits.append(NUMERIC_DIGITS.charAt(random.nextInt(NUMERIC_DIGITS.length())));
        }

        // Construct password as ObjectName + SpecialChars + NumericDigits
        String password = objectName + specialChars + numericDigits;

        // Ensure password length is between 8 and 12 characters
        if (password.length() < 8) {
            password += "XYZ"; // Padding if too short
        } else if (password.length() > 12) {
            password = password.substring(0, 12); // Truncate if too long
        }

        return password;
    }

//    public static void main(String[] args) {
//        System.out.println("Generated Password: " + generatePassword());
//    }
}

