package com.kyc.ExceptionHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.kyc.beans.ResponseBean;
import com.kyc.config.CustomLogger;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseBean> handleGenericException(Exception ex) {
        ex.printStackTrace(); // Log this properly in real apps
        CustomLogger.log("Unhandled Exception in API: " + ex, "E");

        ResponseBean response = new ResponseBean();
        response.setErrorCode(500); // Or use your custom error code
        response.setMessage("Something went wrong. Please try again later.");

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}



