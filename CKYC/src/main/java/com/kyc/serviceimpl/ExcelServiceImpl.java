package com.kyc.serviceimpl;

import java.io.ByteArrayOutputStream;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kyc.BankRepository.ExcelRepo;
import com.kyc.BankRepository.UserLoginRepo;
import com.kyc.Bankentity.UserMaster;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.BranchSummaryReportModel;
import com.kyc.model.CkycAssignedDownload;
import com.kyc.model.DeleteReportModel;
import com.kyc.model.ExcelRequestStructure;
import com.kyc.model.FailedReportDownload;
import com.kyc.model.LapsedRecordExccel;
import com.kyc.model.LegalBranchSummaryModel;
import com.kyc.model.LegalCkycAssignedDownload;
import com.kyc.model.LegalFailedReport;
import com.kyc.model.LegalPendencyReport;
import com.kyc.model.PendencyReportDownload;
import com.kyc.model.PendingCkycAssignedDownload;
import com.kyc.model.PendingCkycModel;
import com.kyc.model.ProbableMatchModel;
import com.kyc.model.ProgressiveSummaryModel;
import com.kyc.model.UserManagementModel;
import com.kyc.service.ExcelService;

@Service
public class ExcelServiceImpl implements ExcelService {

	@Autowired
	private jwtutil jwt;
	@Autowired
	private UserLoginRepo userRepo;
	@Autowired
	private tokenValidator tokenvalidation;
	@Autowired
	private errorcodeutility errorcode;
	@Autowired
	private ExcelRepo excelRepository;

	@Override
	public ResponseBean generateExcel(ExcelRequestStructure request) {
		ResponseBean response = new ResponseBean();
		String startDate = request.getFromDate();
		String toDate = request.getToDate();
		String branchId = request.getBranchId();
		String allData = request.getAll();

		List<?> data = null; // Using List<?> to store any type of data dynamically

		// Validate token
		if (tokenvalidation.validateToken(request.getToken())) {
			String userid = jwt.extractuserId(request.getToken());
			System.out.println("userid : " + userid);
			UserMaster user = userRepo.findbyUserName(userid); // Assuming you might use the user data later

			String branchIdFromUser = user.getBranch();
			System.out.println("branchId ==> " + branchIdFromUser);
			// if (user.getRole() == 1 || user.getRole() == 3 || user.getRole() == 4) {
			if (request.getType() != null && !request.getType().equals("")) {
				switch (request.getType()) {

				case "A":
					System.out.println("user management excel");
					if (user.getRole() == 1 || user.getRole() == 4) {
						data = excelRepository.useManagement();

						if (data.isEmpty()) { // Using isEmpty() for better readability
							response.setMessage("Excel does not contain any records");
							response.setErrorCode(1);
							return response;
						}

					} else if (user.getRole() == 40 || user.getRole() == 50) {
						response.setMessage("Only admin users can download the report");
						response.setErrorCode(1);
						return response;
					}
					break;
				case "B":
					System.out.println("Probable Match Excel");
					if (user.getRole() == 1 || user.getRole() == 4) {
						data = excelRepository.probableMatchExcel();

						if (data.size() == 0) {
							response.setMessage("Excel not contain record");
							response.setErrorCode(1);
							return response;
						}
					}
					break;

				case "C":
					System.out.println("Lapsed report");
					if (user.getRole() == 1 || user.getRole() == 4) {
						//if (request.getAll().equals("ALL")) {
							data = excelRepository.lapsedRecordExcel();

//						} else if (request.getBranchId() != null && !request.getBranchId().equals("")) {
//							String branchId1 = request.getBranchId();
//							data = excelRepository.lapsedRecordExcelByBranchId(branchId1);
//						}
						if (data.size() == 0) {
							response.setMessage("Excel not contain record");
							response.setErrorCode(1);
							return response;
						}

					} else if (user.getRole() == 40 || user.getRole() == 50) {
						String userBranchId = user.getBranch();
						data = excelRepository.lapsedRecordExcelByBranchId(userBranchId);
					}
					break;

				case "D":
					System.out.println("Pending CKYC");
					if (user.getRole() == 1 || user.getRole() == 4) {

						if (request.getType().equals("ALL")) {
							data = excelRepository.pendingCkyc();
						} else if (request.getBranchId() != null && !request.getBranchId().equals("")) {
							String branchId1 = request.getBranchId();
							data = excelRepository.pendingCkycByBranchId(branchId1);
						} else if (request.getFromDate() != null && request.getToDate() != null
								&& !request.getFromDate().equals("") && !request.getToDate().equals("")) {
							String fromDate = request.getFromDate();
							String toDate1 = request.getToDate();
							data = excelRepository.pendingCkycByDateWise(fromDate, toDate1);
						}

						System.out.println("data => " + data.size());

						if (data.size() == 0) {
							response.setMessage("Excel not contain record");
							response.setErrorCode(1);
							return response;
						}

					}
					break;
				case "E":
					System.out.println("Ckyc Assigned");
					if (user.getRole() == 40 || user.getRole() == 50) {

						if (request.getType().equals("ALL")) {
							data = excelRepository.pendingCkyc();
						} else if (request.getBranchId() != null && !request.getBranchId().equals("")) {
							String branchId1 = request.getBranchId();
							data = excelRepository.pendingCkycByBranchId(branchId1);
						} else if (request.getFromDate() != null && request.getToDate() != null
								&& !request.getFromDate().equals("") && !request.getToDate().equals("")) {
							String fromDate = request.getFromDate();
							String toDate1 = request.getToDate();
							//String branchId = 
							data = excelRepository.ckycAssignedDownloadForBranch(branchIdFromUser, fromDate, toDate1);
						}

						System.out.println("data => " + data.size());

						if (data.size() == 0) {
							response.setMessage("Excel not contain record");
							response.setErrorCode(1);
							return response;
						}

					}
					break;
				case "F":
					System.out.println("Legal Ckyc Assigned");
					if (user.getRole() == 40 || user.getRole() == 50) {

						if (request.getType().equals("ALL")) {
							data = excelRepository.pendingCkyc();
						} else if (request.getBranchId() != null && !request.getBranchId().equals("")) {
							String branchId1 = request.getBranchId();
							data = excelRepository.pendingCkycByBranchId(branchId1);
						} else if (request.getFromDate() != null && request.getToDate() != null
								&& !request.getFromDate().equals("") && !request.getToDate().equals("")) {
							String fromDate = request.getFromDate();
							String toDate1 = request.getToDate();
							//String branchId = 
							data = excelRepository.legalCkycAssignedDownloadByDateWiseAndBranchId(fromDate, toDate1, branchIdFromUser);
						}

						System.out.println("data => " + data.size());

						if (data.size() == 0) {
							response.setMessage("Excel not contain record");
							response.setErrorCode(1);
							return response;
						}

					}
					break;
					
					
					
					
					
					
				default:
					response.setErrorCode(2); // Invalid type error code
					response.setMessage("Invalid request type");
					return response;
				}
			}
//			} else if (user.getRole() == 40 || user.getRole() == 50) {
//				response.setErrorCode(1); // Missing type error code
//				response.setMessage("Only admin user can download the report");
//				return response;
//
//			} 
			else {
				response.setErrorCode(2); // Missing type error code
				response.setMessage("Request type is required");
				return response;
			}

			// Generate Excel from fetched data
			try {
				byte[] excelData = generateExcelFile(data, request.getType());
				response.setResponse(excelData);
				response.setMessage("Excel file generated successfully");
				response.setErrorCode(0); // Success
			} catch (Exception e) {
				response.setErrorCode(3); // Error generating Excel
				response.setMessage("Error generating Excel file");
				e.printStackTrace();
			}

		} else {
			// If token is invalid
			response.setErrorCode(1); // Invalid token error code
			response.setMessage("Invalid Token");
		}

		return response;
	}

	private String getSheetNameForReportType(String reportType) {
		switch (reportType) {

		case "A":
			return "Users_List";
		case "B":
			return "Probable_Match";
		case "C":
			return "Lapsed_Report";
		case "D":
			return "PendingCkyc_Report";
		case "E":
			return "CkycAssigned_Report";
		case "F":
			return "LegalCkycAssigned_Report";
		default:
			return "Report"; // Default sheet name if no match is found
		}
	}

	// Method to generate Excel file
	private byte[] generateExcelFile(List<?> data, String reportType) throws Exception {
		Workbook workbook = new XSSFWorkbook(); // Create a new Excel workbook (XSSFWorkbook for .xlsx)
		// Sheet sheet = null;

		String sheetName = getSheetNameForReportType(reportType); // A helper method to determine the sheet name
		Sheet sheet = workbook.createSheet(sheetName);

		CellStyle headerStyle = workbook.createCellStyle();
		Font headerFont = workbook.createFont();
		headerFont.setBold(true);
		headerFont.setColor(IndexedColors.BLACK.getIndex()); // White text for visibility
		headerFont.setFontHeightInPoints((short) 12); // Font size 12
		headerStyle.setFont(headerFont);
		headerStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex()); // Red background
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND); // Solid fill
		headerStyle.setAlignment(HorizontalAlignment.CENTER); // Center alignment
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER); // Center vertically
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setBorderRight(BorderStyle.THIN);

		// Create data cell style
		CellStyle dataStyle = workbook.createCellStyle();
		dataStyle.setAlignment(HorizontalAlignment.CENTER);
		dataStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		dataStyle.setBorderTop(BorderStyle.THIN);
		dataStyle.setBorderBottom(BorderStyle.THIN);
		dataStyle.setBorderLeft(BorderStyle.THIN);
		dataStyle.setBorderRight(BorderStyle.THIN);
		dataStyle.setWrapText(true);

		// Add alternating row colors for better readability
		CellStyle evenRowStyle = workbook.createCellStyle();
		evenRowStyle.cloneStyleFrom(dataStyle); // Clone base data style
		evenRowStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
		evenRowStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		CellStyle oddRowStyle = workbook.createCellStyle();
		oddRowStyle.cloneStyleFrom(dataStyle); // Clone base data style
		oddRowStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
		oddRowStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		// Create headers based on report type
		Row headerRow = sheet.createRow(0);
		if ("A".equals(reportType)) {
			createHeaderCell(headerRow, 0, "Sr No", headerStyle);
			createHeaderCell(headerRow, 1, "User Id", headerStyle);
			createHeaderCell(headerRow, 2, "User Role", headerStyle);
			createHeaderCell(headerRow, 3, "User Branch Code", headerStyle);
			createHeaderCell(headerRow, 4, "User Name", headerStyle);
			createHeaderCell(headerRow, 5, "Status", headerStyle);
			setColumnWidths(sheet, "A");
			userManagement(sheet, data, dataStyle);
		} else if ("B".equals(reportType)) {
			createHeaderCell(headerRow, 0, "ID", headerStyle);
			createHeaderCell(headerRow, 1, "Customer ID", headerStyle);
			createHeaderCell(headerRow, 2, "Branch ID", headerStyle);
			createHeaderCell(headerRow, 3, "Customer Name", headerStyle);
			createHeaderCell(headerRow, 4, "Response Date", headerStyle);
			createHeaderCell(headerRow, 5, "Reference Number", headerStyle);
			setColumnWidths(sheet, "B");
			probableMatch(sheet, data, dataStyle);
		} else if ("C".equals(reportType)) {
			createHeaderCell(headerRow, 0, "Customer Id", headerStyle);
			createHeaderCell(headerRow, 1, "Branch Id", headerStyle);
			createHeaderCell(headerRow, 2, "Name", headerStyle);
			createHeaderCell(headerRow, 3, "Batch Id", headerStyle);
			setColumnWidths(sheet, "C");
			lapsedReordExcel(sheet, data, dataStyle);
		} else if ("D".equals(reportType)) {
			createHeaderCell(headerRow, 0, "Customer Id", headerStyle);
			createHeaderCell(headerRow, 1, "Branch Id", headerStyle);
			createHeaderCell(headerRow, 2, "Name", headerStyle);
			createHeaderCell(headerRow, 3, "Mobile No", headerStyle);
			createHeaderCell(headerRow, 4, "Reference Number", headerStyle);
			createHeaderCell(headerRow, 5, "Assigned On", headerStyle);
			setColumnWidths(sheet, "D");
			pendingCkycAssigned(sheet, data, dataStyle);
		}else if ("E".equals(reportType)) {
			createHeaderCell(headerRow, 0, "Customer Id", headerStyle);
			createHeaderCell(headerRow, 1, "Branch Id", headerStyle);
			createHeaderCell(headerRow, 2, "Name", headerStyle);
			createHeaderCell(headerRow, 3, "Mobile No", headerStyle);
			createHeaderCell(headerRow, 4, "Reference Number", headerStyle);
			createHeaderCell(headerRow, 5, "Ckyc Number", headerStyle);
			createHeaderCell(headerRow, 6, "Assigned On", headerStyle);
			setColumnWidths(sheet, "E");
			CkycAssigned(sheet, data, dataStyle);
		}else if ("F".equals(reportType)) {
			createHeaderCell(headerRow, 0, "Customer Id", headerStyle);
			createHeaderCell(headerRow, 1, "Branch Id", headerStyle);
			createHeaderCell(headerRow, 2, "Name", headerStyle);
			createHeaderCell(headerRow, 3, "Mobile No", headerStyle);
			createHeaderCell(headerRow, 4, "Reference Number", headerStyle);
			createHeaderCell(headerRow, 5, "Ckyc Number", headerStyle);
			createHeaderCell(headerRow, 6, "Assigned On", headerStyle);
			setColumnWidths(sheet, "E");
			LegalCkycAssigned(sheet, data, dataStyle);
		}



		// Convert workbook to byte array
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		workbook.write(byteArrayOutputStream);
		workbook.close();

		return byteArrayOutputStream.toByteArray(); // Return byte array for Excel
	}

	// width added code

	private void setColumnWidths(Sheet sheet, String reportType) {
		int defaultWidth = 25 * 256;

		switch (reportType) {

		case "A": // User Management Report
			sheet.setColumnWidth(0, defaultWidth); // Sr No
			sheet.setColumnWidth(1, defaultWidth); // User Id
			sheet.setColumnWidth(2, defaultWidth); // User Role
			sheet.setColumnWidth(3, defaultWidth); // User Branch Code
			sheet.setColumnWidth(4, defaultWidth); // User Name
			sheet.setColumnWidth(5, defaultWidth); // Status
			break;
		case "B": // Probable Match Report
			sheet.setColumnWidth(0, defaultWidth); // ID
			sheet.setColumnWidth(1, defaultWidth); // Customer ID
			sheet.setColumnWidth(2, defaultWidth); // Branch ID
			sheet.setColumnWidth(3, defaultWidth); // Customer Name
			sheet.setColumnWidth(4, defaultWidth); // Response Date
			sheet.setColumnWidth(5, defaultWidth); // Reference Number
			break;
		case "C": // Legal Branch Summary
			sheet.setColumnWidth(0, defaultWidth); // Branch Code
			sheet.setColumnWidth(1, defaultWidth); // Branch Name
			sheet.setColumnWidth(2, defaultWidth); // Pending New Records
			sheet.setColumnWidth(3, defaultWidth); // Deleted CIF

			break;
		case "D": // Legal Branch Summary
			sheet.setColumnWidth(0, defaultWidth); // Branch Code
			sheet.setColumnWidth(1, defaultWidth); // Branch Name
			sheet.setColumnWidth(2, defaultWidth); // Pending New Records
			sheet.setColumnWidth(3, defaultWidth); // Deleted CIF
			sheet.setColumnWidth(4, defaultWidth); // Pending New Records
			sheet.setColumnWidth(5, defaultWidth); // Deleted CIF

			break;
		case "E": // Legal Branch Summary
			sheet.setColumnWidth(0, defaultWidth); // Branch Code
			sheet.setColumnWidth(1, defaultWidth); // Branch Name
			sheet.setColumnWidth(2, defaultWidth); // Pending New Records
			sheet.setColumnWidth(3, defaultWidth); // Deleted CIF
			sheet.setColumnWidth(4, defaultWidth); // Pending New Records
			sheet.setColumnWidth(5, defaultWidth); // Deleted CIF
			sheet.setColumnWidth(6, defaultWidth); 
            break;
		case "F": // Legal Branch Summary
			sheet.setColumnWidth(0, defaultWidth); // Branch Code
			sheet.setColumnWidth(1, defaultWidth); // Branch Name
			sheet.setColumnWidth(2, defaultWidth); // Pending New Records
			sheet.setColumnWidth(3, defaultWidth); // Deleted CIF
			sheet.setColumnWidth(4, defaultWidth); // Pending New Records
			sheet.setColumnWidth(5, defaultWidth); // Deleted CIF
			sheet.setColumnWidth(6, defaultWidth); 
			break;
		default:

			for (int i = 0; i < sheet.getRow(0).getPhysicalNumberOfCells(); i++) {
				sheet.setColumnWidth(i, defaultWidth);
			}
			break;
		}
	}

	private void createHeaderCell(Row headerRow, int columnIndex, String value, CellStyle headerStyle) {
		Cell cell = headerRow.createCell(columnIndex);
		cell.setCellValue(value);
		cell.setCellStyle(headerStyle);
	}

	private void userManagement(Sheet sheet, List<?> data, CellStyle dataStyle) {
		int rowNum = 1; // Starting from row 1 (row 0 is the header)
		for (Object obj : data) {
			UserManagementModel progressiveSummary = (UserManagementModel) obj;
			Row row = sheet.createRow(rowNum++);
			createDataCell(row, 0, progressiveSummary.getSerialNumber(), dataStyle);
			createDataCell(row, 1, progressiveSummary.getUserMasterUserName(), dataStyle);
			createDataCell(row, 2, progressiveSummary.getUserRole(), dataStyle);
			createDataCell(row, 3, progressiveSummary.getUserMasterBranch(), dataStyle);
			createDataCell(row, 4, progressiveSummary.getFullName(), dataStyle);
			createDataCell(row, 5, progressiveSummary.getStatus(), dataStyle);
		}
	}

	private void probableMatch(Sheet sheet, List<?> data, CellStyle dataStyle) {
		int rowNum = 1; // Starting from row 1 (row 0 is the header)
		for (Object obj : data) {
			ProbableMatchModel progressiveSummary = (ProbableMatchModel) obj;
			Row row = sheet.createRow(rowNum++);
			createDataCell(row, 0, progressiveSummary.getId(), dataStyle);
			createDataCell(row, 1, progressiveSummary.getCustomerId(), dataStyle);
			createDataCell(row, 2, progressiveSummary.getBranchId(), dataStyle);
			createDataCell(row, 3, progressiveSummary.getFullName(), dataStyle);
			createDataCell(row, 4, progressiveSummary.getPeriodicResponseUploadDate(), dataStyle);
			createDataCell(row, 5, progressiveSummary.getSys_referenceNo(), dataStyle);

		}
	}

	private void lapsedReordExcel(Sheet sheet, List<?> data, CellStyle dataStyle) {
		int rowNum = 1; // Starting from row 1 (row 0 is the header)
		for (Object obj : data) {
			LapsedRecordExccel progressiveSummary = (LapsedRecordExccel) obj;
			Row row = sheet.createRow(rowNum++);
			createDataCell(row, 0, progressiveSummary.getCustomerId(), dataStyle);
			createDataCell(row, 1, progressiveSummary.getBranchId(), dataStyle);
			createDataCell(row, 2, progressiveSummary.getFullName(), dataStyle);
			createDataCell(row, 3, progressiveSummary.getCkyc_datacol1(), dataStyle);

		}
	}

	private void pendingCkycAssigned(Sheet sheet, List<?> data, CellStyle dataStyle) {
		int rowNum = 1; // Starting from row 1 (row 0 is the header)
		for (Object obj : data) {
			PendingCkycModel progressiveSummary = (PendingCkycModel) obj;
			Row row = sheet.createRow(rowNum++);
			createDataCell(row, 0, progressiveSummary.getCustomerId(), dataStyle);
			createDataCell(row, 1, progressiveSummary.getBranchId(), dataStyle);
			createDataCell(row, 2, progressiveSummary.getFullName(), dataStyle);
			createDataCell(row, 3, progressiveSummary.getMobileNo(), dataStyle);
			createDataCell(row, 4, progressiveSummary.getSys_referenceNo(), dataStyle);
			createDataCell(row, 5, progressiveSummary.getResponseOneTime(), dataStyle);

		}
	}
	
	private void CkycAssigned(Sheet sheet, List<?> data, CellStyle dataStyle) {
		int rowNum = 1; // Starting from row 1 (row 0 is the header)
		for (Object obj : data) {
			CkycAssignedDownload progressiveSummary = (CkycAssignedDownload) obj;
			Row row = sheet.createRow(rowNum++);
			createDataCell(row, 0, progressiveSummary.getCustomerId(), dataStyle);
			createDataCell(row, 1, progressiveSummary.getBranchId(), dataStyle);
			createDataCell(row, 2, progressiveSummary.getFullName(), dataStyle);
			createDataCell(row, 3, progressiveSummary.getMobileNo(), dataStyle);
			createDataCell(row, 4, progressiveSummary.getSys_referenceNo(), dataStyle);
			createDataCell(row, 5, progressiveSummary.getCkycNumber(), dataStyle);
			createDataCell(row, 6, progressiveSummary.getResponseTime(), dataStyle);

		}
	}
	
	private void LegalCkycAssigned(Sheet sheet, List<?> data, CellStyle dataStyle) {
		int rowNum = 1; // Starting from row 1 (row 0 is the header)
		for (Object obj : data) {
			LegalCkycAssignedDownload progressiveSummary = (LegalCkycAssignedDownload) obj;
			Row row = sheet.createRow(rowNum++);
			createDataCell(row, 0, progressiveSummary.getCustomerId(), dataStyle);
			createDataCell(row, 1, progressiveSummary.getBranchId(), dataStyle);
			createDataCell(row, 2, progressiveSummary.getFullName(), dataStyle);
			createDataCell(row, 3, progressiveSummary.getMobileNo(), dataStyle);
			createDataCell(row, 4, progressiveSummary.getSys_referenceNo(), dataStyle);
			createDataCell(row, 5, progressiveSummary.getCkycNumber(), dataStyle);
			createDataCell(row, 6, progressiveSummary.getResponseTime(), dataStyle);

		}
	}




	private void createDataCell(Row row, int columnIndex, Object value, CellStyle dataStyle) {
		Cell cell = row.createCell(columnIndex);
		if (value != null) {
			cell.setCellValue(value.toString());
		}
		cell.setCellStyle(dataStyle);
	}

}
