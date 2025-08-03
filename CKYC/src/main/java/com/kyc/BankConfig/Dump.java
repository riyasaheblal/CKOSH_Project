package com.kyc.BankConfig;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Dump {
    public static void main(String[] args) {
        // Input date string
        String inputDate = "Jan 22, 2021 12:00:00 AM";

        // Define the input and output date formats
        SimpleDateFormat inputFormat = new SimpleDateFormat("MMM dd, yyyy hh:mm:ss a");
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy");

        try {
            // Parse the input date string into a Date object
            Date date = inputFormat.parse(inputDate);

            // Format the Date object into the desired format
            String formattedDate = outputFormat.format(date);

            // Print the formatted date
            System.out.println("Formatted Date: " + formattedDate);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Invalid date format!");
        }
    }
}
