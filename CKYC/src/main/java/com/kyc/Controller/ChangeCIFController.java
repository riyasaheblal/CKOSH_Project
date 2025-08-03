package com.kyc.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kyc.BankRepository.Ckyc_customerRepository;
import com.kyc.BankRepository.Ckyc_customer_legal_Repository;
import com.kyc.Bankentity.CKYC_Customer;
import com.kyc.Bankentity.CKYC_Customer_legal;
import com.kyc.beans.ResponseBean;
import com.kyc.constant.errorcodeutility;
import com.kyc.model.CIFchangeReq;
import com.kyc.model.CIFchangeRes;
import com.kyc.model.ChangeCIF;
import com.kyc.serviceimpl.tokenValidator;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@CrossOrigin
@RestController
@RequestMapping("/")
public class ChangeCIFController {

	@Autowired
	private Ckyc_customerRepository repo;

	@Autowired
	private Ckyc_customer_legal_Repository repof;

	@Autowired
	private tokenValidator tokenValidator;

	@Autowired
	private errorcodeutility errorCodeUtility;

	private static final Logger logger = LoggerFactory.getLogger(ChangeCIFController.class);

	@PostMapping("/changeCif")
	public ResponseEntity<ResponseBean> changeCif(@RequestParam(value = "file", required = false) MultipartFile file,
			@RequestParam(value = "token", required = false) String token,
			@RequestParam(value = "type", required = false) String type,
			@RequestParam(value = "customerId", required = false) String customerId,
			@RequestParam(value = "oldBranch", required = false) String oldBranch,
			@RequestParam(value = "newBranch", required = false) String newBranch,
			@RequestParam(value = "role", required = false) String role) {

		CIFchangeReq req = null;

		ResponseBean response = new ResponseBean();
		try {
			req = new CIFchangeReq(token, type, customerId, oldBranch, newBranch, role);
		} catch (Exception e) {
			e.printStackTrace();
			return errorResponse(response, "Invalid request data", 1);
		}

		if (req == null)
			return errorResponse(response, "Token not Found", 1);

		if (req.getRole() == null)
			return errorResponse(response, "User's role not found", 1);
		if (!req.getRole().equals("1"))
			return errorResponse(response, "Only Admin are allowed to perform this operation", 1);

		if (req.getToken() == null)
			return errorResponse(response, "Invalid or No token Found", 1);
		if (!tokenValidator.validateToken(req.getToken())) {
			logger.warn("Token validation failed. User not authenticated.");
			return errorResponse(response, errorCodeUtility.tokenMisMatch, errorCodeUtility.unAuthenticated);
		}

		CIFchangeRes result = new CIFchangeRes();
		if (req.getType() == null)
			return errorResponse(response, "Invalid Type", 1);
		if (req.getType().equals("1")) {
			ChangeCIF changeCIF = null;
			try {
				changeCIF = new ChangeCIF(Long.parseLong(req.getCustomerId()), Integer.parseInt(req.getOldBranch()),
						Integer.parseInt(req.getNewBranch()));
			} catch (Exception e) {
				return errorResponse(response, "Invalid data type or Missing Values", 1);
			}

			if (updateval(changeCIF)) {
				result.setSuccess(Collections.singletonList(changeCIF));
				response.setMessage("Customer Updated Successfully");
			} else {
				result.setFailed(Collections.singletonList(changeCIF));
				response.setMessage("Failed to Update Customer");
			}

			response.setErrorCode(result.getFailed().isEmpty() ? 0 : 1);
			response.setResponse(result);
			return ResponseEntity.ok(response);
		}

		if (file == null || file.isEmpty()) {
			return errorResponse(response, "File not Found or Empty File found", 1);
		}

		if (!file.getOriginalFilename().endsWith(".xlsx")) {
			return errorResponse(response, errorCodeUtility.fileMissMatchErr, 1);
		}

		try (XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream())) {
			XSSFSheet sheet = workbook.getSheetAt(0);
			int total = sheet.getPhysicalNumberOfRows()-1;
			if (total > 1001)
				return errorResponse(response, "Please ensure the file has less than 1000 rows", 0);
			Iterator<Row> rowIterator = sheet.iterator();

			if (!rowIterator.hasNext()) {
				return errorResponse(response, "Excel file is empty", 1);
			}

			Map<String, Integer> headerMap = mapExcelHeaders(rowIterator.next());

			if (!headerMap.keySet().containsAll(List.of("CustomerID", "OldBranch", "NewBranch"))) {
				return errorResponse(response, "Missing required headers in Excel file.", 1);
			}

			List<ChangeCIF> validatedData = new ArrayList<>();

			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();

				try {
					long custId = getLongCellValue(row.getCell(headerMap.get("CustomerID")));
					int oBranch = getIntCellValue(row.getCell(headerMap.get("OldBranch")));
					int nBranch = getIntCellValue(row.getCell(headerMap.get("NewBranch")));

					if (custId == 0 || oBranch == 0 || nBranch == 0) {
						return errorResponse(response, "Invalid or missing data in row: " + row.getRowNum(), 1);
					}

					validatedData.add(new ChangeCIF(custId, oBranch, nBranch));

				} catch (Exception e) {
					return errorResponse(response, "Invalid data format in row: " + row.getRowNum(), 1);
				}
			}

			List<ChangeCIF> successList = new ArrayList<>();
			List<ChangeCIF> failedList = new ArrayList<>();

			for (ChangeCIF change : validatedData) {
				if (updateval(change)) {
					successList.add(change);
				} else {
					failedList.add(change);
				}
			}

			result.setSuccess(successList);
			result.setFailed(failedList);
			if(total == successList.size()) response.setMessage("All Customers Updated Successfully");
			else if(total == failedList.size()) response.setMessage("Failed to Update All Customers");
			else response.setMessage("Customers List was Partially Updated");
			response.setErrorCode(0);
			response.setResponse(result);
			return ResponseEntity.ok(response);

		} catch (IOException e) {
			return errorResponse(response, "Failed to read Excel file", 1);
		}
	}

	private ResponseEntity<ResponseBean> errorResponse(ResponseBean response, String message, int code) {
		response.setMessage(message);
		response.setErrorCode(code);
		return ResponseEntity.ok(response);
	}

	private Map<String, Integer> mapExcelHeaders(Row headerRow) {
		Map<String, Integer> map = new HashMap<>();
		for (Cell cell : headerRow) {
			map.put(cell.getStringCellValue().trim(), cell.getColumnIndex());
		}
		return map;
	}

	private long getLongCellValue(Cell cell) {
		if (cell == null || cell.getCellType() != CellType.NUMERIC)
			return 0;
		return (long) cell.getNumericCellValue();
	}

	private int getIntCellValue(Cell cell) {
		if (cell == null || cell.getCellType() != CellType.NUMERIC)
			return 0;
		return (int) cell.getNumericCellValue();
	}

// 🧪 validation
	boolean updateval(ChangeCIF cif) {
		List<CKYC_Customer> customers = repo.findByCustomerId(cif.getCustomerId());
		List<CKYC_Customer_legal> legalCustomers = repof.findByCustomerId(cif.getCustomerId());

		if (customers.isEmpty() && legalCustomers.isEmpty()) {
			return false;
		}

		CKYC_Customer customer = customers.isEmpty() ? null : customers.get(0);
		CKYC_Customer_legal legalCustomer = legalCustomers.isEmpty() ? null : legalCustomers.get(0);

		boolean isCustomerValid = customer != null && customer.getBranchId() == cif.getOldBranch();
		boolean isLegalCustomerValid = legalCustomer != null && legalCustomer.getBranchId() == cif.getOldBranch();

		if (isCustomerValid) {
			return repo.updateBranchByCustId(cif.getCustomerId(), cif.getNewBranch()) == 1;
		} else if (isLegalCustomerValid) {
			return repof.updateBranchByCustId(cif.getCustomerId(), cif.getNewBranch()) == 1;
		}

		return false;
	}

}
