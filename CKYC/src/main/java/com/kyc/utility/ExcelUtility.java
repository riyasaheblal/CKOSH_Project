package com.kyc.utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.annotation.Configuration;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFSheet;

@Configuration
public class ExcelUtility {

    // Method to create a new Excel Workbook with a sheet and header row
    public static Workbook createWorkbookWithHeader(String sheetName, String[] columns) {
        // Create a new workbook
        Workbook workbook = new XSSFWorkbook();
        
        // Create a sheet with the provided sheet name
        Sheet sheet = workbook.createSheet(sheetName);

        // Set header row style
        CellStyle titleStyle = workbook.createCellStyle();
        Font titleFont = workbook.createFont();
        titleFont.setBold(true); // Make the font bold
        titleFont.setFontHeightInPoints((short) 12); // Set font size to 12
        titleFont.setColor(IndexedColors.WHITE.getIndex()); // Set font color to white
        titleStyle.setFont(titleFont);
        titleStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex()); // Set background color to light blue
        titleStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Create header row
        Row headerRow = sheet.createRow(0);
        headerRow.setHeightInPoints(20);

        // Loop through the columns and create the header cells
        for (int i = 0; i < columns.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columns[i]);
            cell.setCellStyle(titleStyle);
        }

        // Return the workbook with the sheet and header row
        return workbook;
    }
}
