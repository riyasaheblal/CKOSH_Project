package com.kyc.serviceimpl;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiFunction;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import org.apache.commons.compress.archivers.ArchiveException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.DownloadReportRepo;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.DownloadReport;
import com.kyc.model.DownloadReportResponse;
import com.kyc.service.FileDownloadService;

@Service
public class FileDownloadServiceImpl implements FileDownloadService {

	@Value("${destination.folder}")
	private String filePath;

	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;

	@Autowired
	private DownloadReportRepo query;

	@Autowired
	private CsvCombinerService csvCombinerService;

	private static final Map<Integer, AtomicBoolean> downloadLocks = new ConcurrentHashMap<>();

	@Override
	public DownloadReportResponse fileDownload(DownloadReport request) {
	    DownloadReportResponse response = new DownloadReportResponse();

	    if (!tokenvalidation.validateToken(request.getToken())) {
	        response.setErrorCode(2);
	        response.setMessage("Kindly Re-login");
	        return response;
	    }

	    String userId = jwt.extractuserId(request.getToken());
	    String bankCode = jwt.extractBankCode(request.getToken());
	    UserMaster user = userRepo.findbyUserName(userId);
	    String branchId = formatBranchId(user.getBranch(), query.getBranch_Id(bankCode));

	    LocalDateTime now = LocalDateTime.now();
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	    Date date = java.sql.Date.valueOf(LocalDate.parse(now.format(formatter), formatter));
	    System.out.println("===============" + date + "===============");

	    String type = request.getType();

	    switch (type) {
	        case "1":
	            downloadAminReport(type, user, response, bankCode, "PendencyReport", date, branchId);
	            break;
	        case "2":
	            downloadAminReport(type, user, response, bankCode, "FailedReport", date, branchId);
	            break;
	        case "3":
	            downloadAminReport(type, user, response, bankCode, "DeletedReport", date, branchId);
	            break;
	        case "4":
	            downloadAminReport(type, user, response, bankCode, "RestoredReport", date, branchId);
	            break;
	        case "5":
	            downloadAminReport(type, user, response, bankCode, "BranchSummaryReport", date, branchId);
	            break;
	        case "6":
	            downloadAminReport(type, user, response, bankCode, "ProgressiveSummaryReport", date, branchId);
	            break;
	        case "7":
	            downloadAminReport(type, user, response, bankCode, "CkycAssigned", date, branchId);
	            break;
	        case "8":
	            downloadAminReport(type, user, response, bankCode, "LegalPendencyReport", date, branchId);
	            break;
	        case "9":
	            downloadAminReport(type, user, response, bankCode, "LegalFailedReport", date, branchId);
	            break;
	        case "10":
	            downloadAminReport(type, user, response, bankCode, "LegalDeletedReport", date, branchId);
	            break;
	        case "11":
	            downloadAminReport(type, user, response, bankCode, "LegalRestoredReport", date, branchId);
	            break;
	        case "12":
	            downloadAminReport(type, user, response, bankCode, "LegalBranchSummaryReport", date, branchId);
	            break;
	        case "13":
	            downloadAminReport(type, user, response, bankCode, "LegalProgressiveSummaryReport", date, branchId);
	            break;
	        case "14":
	            downloadAminReport(type, user, response, bankCode, "ProbableMatchReport", date, branchId);
	            break;
	        case "15":
	            downloadAminReport(type, user, response, bankCode, "LapsedRecordReport", date, branchId);
	            break;
	        case "16":
	            downloadAminReport(type, user, response, bankCode, "PendingCkycReport", date, branchId);
	            break;
	        case "17":
	            downloadAminReport(type, user, response, bankCode, "PendingApprovalReport", date, branchId);
	            break;
	        case "18":
	            downloadAminReport(type, user, response, bankCode, "LegalPendingApprovalReport", date, branchId);
	            break;
	        case "19":
	            downloadAminReport(type, user, response, bankCode, "ReadyForBatchReport", date, branchId);
	            break;
	        case "20":
	            downloadAminReport(type, user, response, bankCode, "LegalReadyForBatchReport", date, branchId);
	            break;
	        case "21":
	            downloadAminReport(type, user, response, bankCode, "User_List", date, branchId);
	            break;
	        case "22":
	            downloadAminReport(type, user, response, bankCode, "LegalPendingCkyc", date, branchId);
	            break;
	        case "23":
	            downloadAminReport(type, user, response, bankCode, "LegalLapsedRecord", date, branchId);
	            break;
	        case "24":
	            downloadAminReport(type, user, response, bankCode, "LegalProbableMatch", date, branchId);
	            break;
	        case "25":
	            downloadAminReport(type, user, response, bankCode, "LegalCkycAssigned", date, branchId);
	            break;
	        default:
	            response.setErrorCode(1);
	            response.setMessage("Invalid report type");
	            break;
	    }

	    return response;
	}


	private void downloadAminReport(String type, UserMaster user, DownloadReportResponse response, String bankCode,
			String reportType, Date date, String branchId) {
		String zipFileNameBranch = null;

		try {
			downloadLocks.putIfAbsent(user.getIdUserMaster(), new AtomicBoolean(false));

			if (!downloadLocks.get(user.getIdUserMaster()).compareAndSet(false, true)) {
				response.setErrorCode(1);
				response.setMessage("Just wait file is under downloading process.");
				return;
			}

			try {
				// Thread.sleep(10000);

				if (user.getRole() == 1 || user.getRole() == 3 || user.getRole() == 4) {
					boolean canDownload = false;

					switch (type) {
					case "1":  zipFileNameBranch = "consolidated_pendency_report.zip"; break;
					case "2":  zipFileNameBranch = "consolidated_failed_report.zip"; break;
					case "3":  zipFileNameBranch = "consolidated_delete_report.zip"; break;
					case "4":  zipFileNameBranch = "consolidated_resotre_report.zip"; break;
					case "5":  zipFileNameBranch = "branch_summary.zip"; break;
					case "6":  zipFileNameBranch = "progressive_summary.zip"; break;
					case "7":  zipFileNameBranch = "consolidated_ckyc_assigned_report.zip"; break;
					case "8":  zipFileNameBranch = "consolidated_legal_pendency_report.zip"; break;
					case "9":  zipFileNameBranch = "consolidated_legal_failed_report.zip"; break;
					case "10": zipFileNameBranch = "consolidated_legal_delete_report.zip"; break;
					case "11": zipFileNameBranch = "consolidated_legal_restore_report.zip"; break;
					case "12": zipFileNameBranch = "legal_branch_summary.zip"; break;
					case "13": zipFileNameBranch = "legal_progressive_summary.zip"; break;
					case "14": zipFileNameBranch = "probablematch_report.zip"; break;
					case "15": zipFileNameBranch = "lapsedrecord_report.zip"; break;
					case "16": zipFileNameBranch = "pendingckyc_report.zip"; break;
					case "17": zipFileNameBranch = "pending_approval_report.zip"; break;
					case "18": zipFileNameBranch = "legal_pending_approval_report.zip"; break;
					case "19": zipFileNameBranch = "ready_for_batch_report.zip"; break;
					case "20": zipFileNameBranch = "legal_ready_for_batch_report.zip"; break;
					case "21": zipFileNameBranch = "user_list.zip"; break;
					case "22": zipFileNameBranch = "legal_pendingckyc.zip"; break;
					case "23": zipFileNameBranch = "legal_lapsedrecord.zip"; break;
					case "24": zipFileNameBranch = "legal_probablematch.zip"; break;
					case "25": zipFileNameBranch = "consolidated_legal_ckyc_assigned_report.zip"; break;
					default:
						response.setErrorCode(1);
						response.setMessage("Invalid Type");
						return;
				}
					
					
					int idUserMaster = user.getIdUserMaster();

					switch (type) {
					    case "1":
					        if (user.getPendencyReportDownload() == null || !user.getPendencyReportDownload().equals(date)) {
					            userRepo.updatePendencyReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "2":
					        if (user.getFailedReportDownload() == null || !user.getFailedReportDownload().equals(date)) {
					            userRepo.updateFailedReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "3":
					        if (user.getDeleteReportDownload() == null || !user.getDeleteReportDownload().equals(date)) {
					            userRepo.updateDeleteReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "4":
					        if (user.getRestoreReportDownload() == null || !user.getRestoreReportDownload().equals(date)) {
					            userRepo.updateRestoreReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "5":
					        if (user.getBranchSummaryReportDownload() == null || !user.getBranchSummaryReportDownload().equals(date)) {
					            userRepo.updateBranchSummaryReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "6":
					        if (user.getProgressiveSummaryReportDownload() == null || !user.getProgressiveSummaryReportDownload().equals(date)) {
					            userRepo.updateProgressiveSummaryReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "7":
					        if (user.getCkycAssignedReportDownload() == null || !user.getCkycAssignedReportDownload().equals(date)) {
					            userRepo.updateCkycAssignedReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "8":
					        if (user.getPendencyReportDownloadLegal() == null || !user.getPendencyReportDownloadLegal().equals(date)) {
					            userRepo.updateLegalPendencyReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "9":
					        if (user.getFailedReportDownloadLegal() == null || !user.getFailedReportDownloadLegal().equals(date)) {
					            userRepo.updateLegalFailedReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "10":
					        if (user.getDeleteReportDownloadLegal() == null || !user.getDeleteReportDownloadLegal().equals(date)) {
					            userRepo.updateLegalDeleteReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "11":
					        if (user.getRestpredReportDownloadLegal() == null || !user.getRestpredReportDownloadLegal().equals(date)) {
					            userRepo.updateLegalRestoredReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "12":
					        if (user.getLegalBranchSummaryReportDownloadLegal() == null || !user.getLegalBranchSummaryReportDownloadLegal().equals(date)) {
					            userRepo.updateLegalBranchSummaryReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "13":
					        if (user.getLegalProgressiveSummaryReportDownload() == null || !user.getLegalProgressiveSummaryReportDownload().equals(date)) {
					            userRepo.updateLegalProgessiveSummaryReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "14":
					        if (user.getProbableMatch() == null || !user.getProbableMatch().equals(date)) {
					            userRepo.updateProbaleMatchReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "15":
					        if (user.getLapsedReportDownload() == null || !user.getLapsedReportDownload().equals(date)) {
					            userRepo.updateLapsedReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "16":
					        if (user.getPendingCkycReport() == null || !user.getPendingCkycReport().equals(date)) {
					            userRepo.updatePendingCkycReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "17":
					        if (user.getPendingApprovalReport() == null || !user.getPendingApprovalReport().equals(date)) {
					            userRepo.updatePendingApprovalReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "18":
					        if (user.getLegalPendingApprovalReport() == null || !user.getLegalPendingApprovalReport().equals(date)) {
					            userRepo.updateLegalPendingApprovalReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "19":
					        if (user.getReadyForBatchReport() == null || !user.getReadyForBatchReport().equals(date)) {
					            userRepo.updateReadyForBatchReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "20":
					        if (user.getLegalReadyForBatchReport() == null || !user.getLegalReadyForBatchReport().equals(date)) {
					            userRepo.updateLegalReadyForBatchReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "21":
					        if (user.getUserListReport() == null || !user.getUserListReport().equals(date)) {
					            userRepo.updateUserListDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "22":
					        if (user.getLegalPendingCkycReport() == null || !user.getLegalPendingCkycReport().equals(date)) {
					            userRepo.updatelegalPendingCkyc(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "23":
					        if (user.getLegalLapsedRecord() == null || !user.getLegalLapsedRecord().equals(date)) {
					            userRepo.updatelegalLapsedRecord(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "24":
					        if (user.getLegalProbableMatch() == null || !user.getLegalProbableMatch().equals(date)) {
					            userRepo.updateLegalProbableMatch(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    case "25":
					        if (user.getLegalCkycAssignedReportDownloadLegal() == null || !user.getLegalCkycAssignedReportDownloadLegal().equals(date)) {
					            userRepo.updateLegalCkycAssignedReportDownload(idUserMaster, date);
					            canDownload = true;
					        }
					        break;
					    default:
					        canDownload = false;
					        break;
					}

                    // File handling logic
					String fullFilePathBranch = Paths.get(filePath, bankCode, reportType, zipFileNameBranch).toString();
					System.out.println("File path ==> " + fullFilePathBranch);

					File file = new File(fullFilePathBranch);
					if (!file.exists() || file.length() == 0) {
						response.setErrorCode(1);
						response.setMessage("No data found to generate report...!");
						return;
					}

					if (!canDownload) {
						response.setMessage("Admin users can download the report only once per day.");
						response.setErrorCode(1);
						return;
					}

					try (ZipFile zipFile = new ZipFile(file)) {
						Enumeration<? extends ZipEntry> entries = zipFile.entries();
						boolean validDataFound = false;

						while (entries.hasMoreElements()) {
							ZipEntry entry = entries.nextElement();
							if (!entry.isDirectory() && entry.getName().endsWith(".csv")) {
								try (BufferedReader reader = new BufferedReader(
										new InputStreamReader(zipFile.getInputStream(entry), StandardCharsets.UTF_8))) {
									String header = reader.readLine(); // Read header row
									String dataRow = reader.readLine(); // Read next row

									if (dataRow != null) { // If there's at least one data row, allow download
										validDataFound = true;
										break;
									}
								}
							}
						}

						if (!validDataFound) {
							response.setErrorCode(1);
							response.setMessage("No data found to generate report...!");
							return;
						}

						byte[] fileContent = Files.readAllBytes(file.toPath());
						response.setMessage("File downloaded successfully.");
						response.setFileContent(fileContent);
						response.setFileName(zipFileNameBranch);
						response.setErrorCode(0);
					} catch (IOException e) {
						response.setErrorCode(1);
						response.setMessage("Error reading the file.");
						e.printStackTrace();
					}
				} else if (user.getRole() == 40 || user.getRole() == 50) {
                       downloadBranchReport(type, response, bankCode, branchId, reportType);

				} else {
					response.setMessage("Admin users can download the report only once per day.");
					response.setErrorCode(1);
				}
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				downloadLocks.get(user.getIdUserMaster()).set(false); // Release lock after execution
			}

		} catch (

		Exception e) {
			e.printStackTrace();
		}

	}

	private String formatBranchId(String branchId, List<String> listOfBranch) {
		int maxLength = listOfBranch.stream().mapToInt(String::length).max().orElse(0);
		if (branchId.length() < maxLength) {
			try {
				branchId = String.format("%0" + maxLength + "d", Integer.parseInt(branchId));
			} catch (NumberFormatException e) {
				branchId = String.format("%-" + maxLength + "s", branchId).replace(' ', '0');
			}
		}
		return branchId;
	}

	private void processReportDownload(String type, DownloadReportResponse response, UserMaster user, String bankCode,
			String branchId, Date date, String reportType, Date lastDownloadDate,
			BiFunction<Integer, Date, Integer> updateDownloadDate) {

		if (user.getRole() == 1 || user.getRole() == 3 || user.getRole() == 4) {
			String zipDirectoryPath = Paths.get(filePath, bankCode, reportType).toString();

			try {
				downloadLocks.putIfAbsent(user.getIdUserMaster(), new AtomicBoolean(false));

				if (!downloadLocks.get(user.getIdUserMaster()).compareAndSet(false, true)) {
					response.setErrorCode(1);
					response.setMessage("Just wait file is under downloading process.");
					return;
				}

				try {
					// lastDownloadDate = getLastDownloadDateFromDB(user.getIdUserMaster());

					if (lastDownloadDate == null || !lastDownloadDate.equals(date)) {
						// **Update DB first to prevent duplicate requests**
						int count = updateDownloadDate.apply(user.getIdUserMaster(), date);
						System.out.println("Updated download date in DB: " + count);

						ByteArrayOutputStream combinedCsvStream = csvCombinerService.combineCsvFiles(zipDirectoryPath);
						System.out.println("Enter inside loop");

						if (combinedCsvStream == null) {
							response.setErrorCode(1);
							response.setMessage("No data found to generate report...!");
						} else {
							ByteArrayOutputStream zipStream = csvCombinerService
									.createZipFileWithType(combinedCsvStream, type);

							handleFileDownload(type, zipStream, response);
						}
					} else {
						response.setErrorCode(1);
						response.setMessage("Admin users can download the report only once per day.");
					}
				} finally {
					downloadLocks.get(user.getIdUserMaster()).set(false); // Release lock after execution
				}

			} catch (IOException | ArchiveException e) {
				response.setErrorCode(1);
				response.setMessage("Error combining files.");
				e.printStackTrace();
			}
		} else if (user.getRole() == 40 || user.getRole() == 50) {
			downloadBranchReport(type, response, bankCode, branchId, reportType);
		} else {
			response.setErrorCode(errorcode.fileNotFound);
			response.setMessage("File not found.");
		}
	}

	private void downloadBranchReport(String type, DownloadReportResponse response, String bankCode, String branchId,
			String reportType) {
		
       String zipFileNameBranch = null;

		switch (type) {
		    case "1":
		        zipFileNameBranch = "pendency_report.zip";
		        break;
		    case "2":
		        zipFileNameBranch = "failed_report.zip";
		        break;
		    case "3":
		        zipFileNameBranch = "delete_report.zip";
		        break;
		    case "4":
		        zipFileNameBranch = "restored_report.zip";
		        break;
		    case "8":
		        zipFileNameBranch = "legal_pendency_report.zip";
		        break;
		    case "9":
		        zipFileNameBranch = "legal_failed_report.zip";
		        break;
		    case "10":
		        zipFileNameBranch = "legal_deleted_report.zip";
		        break;
		    case "11":
		        zipFileNameBranch = "legal_restored_report.zip";
		        break;
		    default:
		        response.setErrorCode(1);
		        response.setMessage("Invalid Type");
		        break;
		}

		String fullFilePathBranch = Paths.get(filePath, bankCode, reportType, branchId, zipFileNameBranch).toString();
		System.out.println("File path ==> " + fullFilePathBranch);

		File file = new File(fullFilePathBranch);
		if (!file.exists() || file.length() == 0) {
			response.setErrorCode(1);
			response.setMessage("No data found to generate report...!");
		} else {
			try (ZipFile zipFile = new ZipFile(file)) {
				Enumeration<? extends ZipEntry> entries = zipFile.entries();
				boolean validDataFound = false;

				while (entries.hasMoreElements()) {
					ZipEntry entry = entries.nextElement();
					if (!entry.isDirectory() && entry.getName().endsWith(".csv")) {
						try (BufferedReader reader = new BufferedReader(
								new InputStreamReader(zipFile.getInputStream(entry), StandardCharsets.UTF_8))) {
							String header = reader.readLine(); // Read header row
							String dataRow = reader.readLine(); // Read next row

							if (dataRow != null) { // If there's at least one data row, allow download
								validDataFound = true;
								break;
							}
						}
					}
				}

				if (!validDataFound) {
					response.setErrorCode(1);
					response.setMessage("No data found to generate report...!");
					return;
				}

				byte[] fileContent = Files.readAllBytes(file.toPath());
				response.setMessage("File downloaded successfully.");
				response.setFileContent(fileContent);
				response.setFileName(zipFileNameBranch);
				response.setErrorCode(0);
			} catch (IOException e) {
				response.setErrorCode(1);
				response.setMessage("Error reading the file.");
				e.printStackTrace();
			}
		}

	}

	private void handleFileDownload(String type, ByteArrayOutputStream zipStream, DownloadReportResponse response) {
		if (zipStream == null || zipStream.size() == 0) {
			response.setErrorCode(1);
			response.setMessage("File not found or empty.");
			return;
		}

		try {
			byte[] fileContent = zipStream.toByteArray();

			// Validate file content by checking if it has more than one line
			try (BufferedReader reader = new BufferedReader(
					new InputStreamReader(new ByteArrayInputStream(fileContent)))) {
				int lineCount = 0;
				while (reader.readLine() != null) {
					lineCount++;
					if (lineCount > 1) { // Stop counting if more than one line is found
						break;
					}
				}

				if (lineCount <= 1) {
					response.setErrorCode(1);
					response.setMessage("No record found in the file.");
					return;
				}
			}

			// If validation passes, set response details
			response.setMessage("File downloaded successfully.");

			response.setFileContent(fileContent);
			switch (type) {
		    case "1":
		        response.setFileName("Consolidated_Pendency_Report.zip");
		        break;
		    case "2":
		        response.setFileName("Consolidated_Failed_Report.zip");
		        break;
		    case "3":
		        response.setFileName("Consolidated_Deleted_Report.zip");
		        break;
		    case "4":
		        response.setFileName("Consolidated_Restored_Report.zip");
		        break;
		    case "8":
		        response.setFileName("Consolidated_LegalPendency_Report.zip");
		        break;
		    case "9":
		        response.setFileName("Consolidated_LegalFailed_Report.zip");
		        break;
		    case "10":
		        response.setFileName("Consolidated_LegalDeleted_Report.zip");
		        break;
		    case "11":
		        response.setFileName("Consolidated_LegalRestored_Report.zip");
		        break;
		    default:
		        response.setFileName("Unknown_Report_Type.zip"); // Optional fallback
		        break;
		}

		response.setErrorCode(0); // Success


		} catch (IOException e) {
			response.setErrorCode(1);
			response.setMessage("Error reading the file.");
			System.err.println("Error reading file from stream.");
			e.printStackTrace();
		}
	}

}
