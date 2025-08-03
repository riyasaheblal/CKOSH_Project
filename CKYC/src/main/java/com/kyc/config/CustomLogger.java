//package com.kyc.config;
//
//import java.io.BufferedWriter;
//import java.io.File;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.logging.ConsoleHandler;
//import java.util.logging.Level;
//import java.util.logging.Logger;
//
//import org.springframework.stereotype.Component;
//
//@Component
//public class CustomLogger {
//	static String logdir = PropertyReader.getProperty(CommonConstants.LOGGER_LOCATION);
//	private static final String LOG_DIR = logdir + "/Logs/";
//	private static String currentLogFilePath = "";
//	private static BufferedWriter writer;
//	private static final Logger logger = Logger.getLogger(CustomLogger.class.getName());
//
//	// ConsoleHandler can be optionally added if you want the logs to be printed on console
//	static {
//		ConsoleHandler consoleHandler = new ConsoleHandler();
//		consoleHandler.setLevel(Level.ALL);  // Adjust log level to your preference
//		logger.addHandler(consoleHandler);
//	}
//
//	public synchronized static void log(String message, String level) {
//		String logFilePath = getLogFilePath();
//		updateLogWriterIfNeeded(logFilePath);
//		logToFile(message, level);
//		logToConsole(message, level);  // Log to console as well
//	}
//
//	private static String getLogFilePath() {
//		// Create a directory path based on the year and month
//		String yearMonth = new SimpleDateFormat("yyyy-MM").format(new Date());
//		String date = new SimpleDateFormat("dd-MMM-yyyy").format(new Date());
//		return LOG_DIR + yearMonth + "/CKYC-" + date + ".log";
//	}
//
//	private static void updateLogWriterIfNeeded(String logFilePath) {
//		if (!logFilePath.equals(currentLogFilePath)) {
//			closeWriter();  // Close previous writer if log file path has changed
//			createLogDirectory(logFilePath);
//			setupWriter(logFilePath);
//		}
//	}
//
//	private static void closeWriter() {
//		if (writer != null) {
//			try {
//				writer.close();  // Close writer to flush contents
//			} catch (IOException e) {
//				logger.log(Level.SEVERE, "Error closing log writer: " + e.getMessage(), e);
//			}
//			writer = null;  // Clear writer reference
//		}
//	}
//
//	private static void createLogDirectory(String logFilePath) {
//		try {
//			// Create directories for year and month
//			File logFile = new File(logFilePath);
//			File parentDir = logFile.getParentFile();
//			if (parentDir != null && !parentDir.exists()) {
//				parentDir.mkdirs();
//			}
//		} catch (Exception e) {
//			logger.log(Level.SEVERE, "Error creating log directory: " + e.getMessage(), e);
//		}
//	}
//
//	private static void setupWriter(String logFilePath) {
//		try {
//			FileWriter fileWriter = new FileWriter(logFilePath, true);  // Open file in append mode
//			writer = new BufferedWriter(fileWriter);
//			currentLogFilePath = logFilePath;
//		} catch (IOException e) {
//			logger.log(Level.SEVERE, "Error setting up log writer: " + e.getMessage(), e);
//		}
//	}
//
//	private static void logToFile(String message, String level) {
//		try {
//			if (writer != null) {
//				// Construct the log message without color for file output
//				String logMessage = String.format("%s [%s]: %s", 
//						new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss").format(new Date()), 
//						level, message);
//				writer.write(logMessage);
//				writer.newLine();  // Add a new line after each log message
//				writer.flush();  // Ensure it's written to the file immediately
//			}
//		} catch (IOException e) {
//			logger.log(Level.SEVERE, "Error writing to log file: " + e.getMessage(), e);
//		}
//	}
//
//	private static void logToConsole(String message, String level) {
//		// Construct the log message for the console without any color
//		String logMessage = String.format("%s [%s]: %s", 
//				new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss").format(new Date()), 
//				level, message);
//		System.out.println(logMessage);
//
//	}
//
//	private static Level mapLogLevel(String level) {
//		switch (level.toUpperCase()) {
//		case "S":
//			return Level.SEVERE;
//		case "W":
//			return Level.WARNING;
//		case "I":
//			return Level.INFO;
//		case "C":
//			return Level.CONFIG;
//		case "F":
//			return Level.FINE;
//		case "F+":
//			return Level.FINER;
//		case "F++":
//			return Level.FINEST;
//		default:
//			return Level.WARNING;
//		}
//	}
//}




package com.kyc.config;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.stereotype.Component;

@Component
public class CustomLogger {
    static String logdir = PropertyReader.getProperty(CommonConstants.LOGGER_LOCATION);
    private static final String LOG_DIR = logdir + "/Logs/";
    private static String currentLogFilePath = "";
    private static BufferedWriter writer;
    private static final Logger logger = Logger.getLogger(CustomLogger.class.getName());
    
    // Ensures cleanup occurs only once per day
    private static String lastCleanupDate = "";

    // Optionally add a ConsoleHandler so logs are also printed to console
    static {
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.ALL);  // Adjust level as needed
        logger.addHandler(consoleHandler);
    }

    public synchronized static void log(String message, String level) {
        // Run cleanup for the log file from exactly one month ago (once daily)
        cleanupOldLogFileOnce();

        String logFilePath = getLogFilePath();
        updateLogWriterIfNeeded(logFilePath);
        logToFile(message, level);
        logToConsole(message, level);  // Also print to console
    }

    private static String getLogFilePath() {
        // Create a directory path using the current year and month
        String yearMonth = new SimpleDateFormat("yyyy-MM").format(new Date());
        String date = new SimpleDateFormat("dd-MMM-yyyy").format(new Date());
        return LOG_DIR + yearMonth + "/CKYC-" + date + ".log";
    }

    private static void updateLogWriterIfNeeded(String logFilePath) {
        if (!logFilePath.equals(currentLogFilePath)) {
            closeWriter();  // Close the previous writer if the log file path has changed
            createLogDirectory(logFilePath);
            setupWriter(logFilePath);
        }
    }

    private static void closeWriter() {
        if (writer != null) {
            try {
                writer.close();  // Close writer to flush contents
            } catch (IOException e) {
                logger.log(Level.SEVERE, "Error closing log writer: " + e.getMessage(), e);
            }
            writer = null;  // Clear writer reference
        }
    }

    private static void createLogDirectory(String logFilePath) {
        try {
            // Create directories for the year and month if they don't exist
            File logFile = new File(logFilePath);
            File parentDir = logFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error creating log directory: " + e.getMessage(), e);
        }
    }

    private static void setupWriter(String logFilePath) {
        try {
            FileWriter fileWriter = new FileWriter(logFilePath, true);  // Open in append mode
            writer = new BufferedWriter(fileWriter);
            currentLogFilePath = logFilePath;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error setting up log writer: " + e.getMessage(), e);
        }
    }

    private static void logToFile(String message, String level) {
        try {
            if (writer != null) {
                String logMessage = String.format("%s [%s]: %s", 
                        new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss").format(new Date()), level, message);
                writer.write(logMessage);
                writer.newLine();  // New line after each log message
                writer.flush();     // Flush immediately
            }
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error writing to log file: " + e.getMessage(), e);
        }
    }

    private static void logToConsole(String message, String level) {
        String logMessage = String.format("%s [%s]: %s", 
                new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss").format(new Date()), level, message);
        System.out.println(logMessage);
    }

    private static Level mapLogLevel(String level) {
        switch (level.toUpperCase()) {
            case "S": return Level.SEVERE;
            case "W": return Level.WARNING;
            case "I": return Level.INFO;
            case "C": return Level.CONFIG;
            case "F": return Level.FINE;
            case "F+": return Level.FINER;
            case "F++": return Level.FINEST;
            default: return Level.WARNING;
        }
    }
    
    /*
     * Cleanup: Delete the log file corresponding to exactly one month before today's date.
     */
    private static void cleanupOldLogFileOnce() {
        // Use today's date in dd-MMM-yyyy format to ensure cleanup runs only once per day.
        String currentDate = new SimpleDateFormat("dd-MMM-yyyy").format(new Date());
        if (!currentDate.equals(lastCleanupDate)) {
            cleanupOldLogFile();
            lastCleanupDate = currentDate;
        }
    }
    
    private static void cleanupOldLogFile() {
        // Compute the date exactly one month ago using Calendar arithmetic.
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, -1);
        String oldYearMonth = new SimpleDateFormat("yyyy-MM").format(cal.getTime());
        String oldDate = new SimpleDateFormat("dd-MMM-yyyy").format(cal.getTime());
        String oldLogFilePath = LOG_DIR + oldYearMonth + "/CKYC-" + oldDate + ".log";
        
        File oldLogFile = new File(oldLogFilePath);
        if (oldLogFile.exists() && oldLogFile.isFile()) {
            if (oldLogFile.delete()) {
                logger.info("Deleted old log file: " + oldLogFilePath);
            } else {
                logger.warning("Failed to delete old log file: " + oldLogFilePath);
            }
        }
    }
}
