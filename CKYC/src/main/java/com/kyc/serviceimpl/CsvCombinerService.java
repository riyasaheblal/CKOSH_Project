package com.kyc.serviceimpl;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.zip.*;
import org.apache.commons.compress.archivers.ArchiveException;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;

import com.kyc.model.FileProcessingResult;

@Service
public class CsvCombinerService {


     public ByteArrayOutputStream combineCsvFiles(String rootDirectoryPath) throws IOException, ArchiveException {
	    String[] headers = null;
	    List<CSVRecord> allRecords = new ArrayList<>();
	    File rootDirectory = new File(rootDirectoryPath);

	    if (!rootDirectory.exists() || !rootDirectory.isDirectory() || !rootDirectory.canRead()) {
	        return null;
	    }

	    File[] branchDirectories = rootDirectory.listFiles();
	    if (branchDirectories == null) {
	        return null;
	    }

	    ExecutorService executorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
	    List<Future<FileProcessingResult>> futures = new ArrayList<>();

	    for (File branchDir : branchDirectories) {
	        if (branchDir.isDirectory()) {
	            File[] zipFiles = branchDir.listFiles();
	            if (zipFiles != null) {
	                for (File zipFile : zipFiles) {
	                    if (zipFile.getName().endsWith(".zip")) {
	                        futures.add(executorService.submit(() -> processZipFile(zipFile)));
	                    }
	                }
	            }
	        }
	    }

	    executorService.shutdown();

	    try {
	        for (Future<FileProcessingResult> future : futures) {
	            FileProcessingResult result = future.get();

	            if (headers == null && result.getHeaders() != null) {
	                headers = result.getHeaders();
	            }

	            allRecords.addAll(result.getRecords());
	        }
	    } catch (InterruptedException | ExecutionException e) {
	        e.printStackTrace();
	    }

	    // Write the combined CSV into memory
	    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
	    try (CSVPrinter csvPrinter = new CSVPrinter(new OutputStreamWriter(byteArrayOutputStream), CSVFormat.DEFAULT.withHeader(headers))) {
	        for (CSVRecord record : allRecords) {
	            csvPrinter.printRecord(record);
	        }
	    }	

	    return byteArrayOutputStream;
	}



	private FileProcessingResult processZipFile(File zipFile) {
	    String[] headers = null;
	    List<CSVRecord> allRecords = new ArrayList<>();

	    if (!zipFile.exists() || !zipFile.canRead()) {
	        return new FileProcessingResult(allRecords, headers);
	    }

	    try (ZipFile zip = new ZipFile(zipFile)) {
	        Enumeration<ZipArchiveEntry> entries = zip.getEntries();
	        while (entries.hasMoreElements()) {
	            ZipArchiveEntry entry = entries.nextElement();
	            if (entry.getName().endsWith(".csv")) {
	                try (InputStream stream = zip.getInputStream(entry);
	                     Reader reader = new InputStreamReader(stream);
	                     BufferedReader bufferedReader = new BufferedReader(reader)) {

	                    Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(bufferedReader);
	                    boolean isHeaderOnly = true;

	                    for (CSVRecord record : records) {
	                        if (isHeaderOnly) {
	                            if (headers == null) {
	                                headers = record.toMap().keySet().toArray(new String[0]);
	                            }
	                            isHeaderOnly = false;
	                        }
	                        allRecords.add(record);
	                    }
	                }
	            }
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    return new FileProcessingResult(allRecords, headers);
	}

	
	
    public File createZipFile(String combinedCsvFilePath, String zipFilePath) throws IOException {
		File zipFile = new File(zipFilePath);
		try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFile));
				FileInputStream fis = new FileInputStream(combinedCsvFilePath)) {
			ZipEntry zipEntry = new ZipEntry("Consolidated_Report.csv");
			zos.putNextEntry(zipEntry);
			byte[] buffer = new byte[1024];
			int len;
			while ((len = fis.read(buffer)) > 0) {
				zos.write(buffer, 0, len);
			}
			zos.closeEntry();
		}
		return zipFile;
	}


    public ByteArrayOutputStream createZipFileWithType(ByteArrayOutputStream combinedCsvStream, String type) throws IOException {
        ByteArrayOutputStream zipOutputStream = new ByteArrayOutputStream();
        try (ZipOutputStream zos = new ZipOutputStream(zipOutputStream)) {
            String entryName;
            switch (type) {
                case "1":
                    entryName = "Consolidated_Pendency_Report.csv";
                    break;
                case "2":
                    entryName = "Consolidated_Failed_Report.csv";
                    break;
                case "3":
                    entryName = "Consolidated_Deleted_Report.csv";
                    break;
                case "4":
                    entryName = "Consolidated_Restored_Report.csv";
                    break;
                case "8":
                    entryName = "Consolidated_LegalPendency_Report.csv";
                    break;
                case "9":
                    entryName = "Consolidated_LegalFailed_Report.csv";
                    break;
                case "10":
                    entryName = "Consolidated_LegalDeleted_Report.csv";
                    break;
                case "11":
                    entryName = "Consolidated_LegalRestored_Report.csv";
                    break;
                case "12":
                    entryName = "Consolidated_LegalBranchSummary_Report.csv";
                    break;
               
                default:
                    throw new IllegalArgumentException("Invalid report type: " + type);
            }

            ZipEntry zipEntry = new ZipEntry(entryName);
            zos.putNextEntry(zipEntry);
            zos.write(combinedCsvStream.toByteArray());
            zos.closeEntry();
        }

        return zipOutputStream;
    }


}
