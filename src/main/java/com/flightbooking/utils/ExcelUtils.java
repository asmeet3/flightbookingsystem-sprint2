package com.flightbooking.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for Excel operations
 */
public class ExcelUtils {
    
    private Workbook workbook;
    private Sheet sheet;
    
    public ExcelUtils(String filePath) {
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fileInputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load Excel file: " + filePath, e);
        }
    }
    
    public void setSheet(String sheetName) {
        sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            throw new RuntimeException("Sheet '" + sheetName + "' not found in the Excel file");
        }
    }
    
    public int getRowCount() {
        return sheet.getLastRowNum();
    }
    
    public int getColumnCount() {
        return sheet.getRow(0).getLastCellNum();
    }
    
    public String getCellData(int rowNum, int colNum) {
        Cell cell = sheet.getRow(rowNum).getCell(colNum);
        return getCellValueAsString(cell);
    }
    
    public String getCellData(int rowNum, String columnName) {
        int colNum = getColumnNumber(columnName);
        return getCellData(rowNum, colNum);
    }
    
    private int getColumnNumber(String columnName) {
        Row headerRow = sheet.getRow(0);
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            if (getCellValueAsString(headerRow.getCell(i)).equals(columnName)) {
                return i;
            }
        }
        throw new RuntimeException("Column '" + columnName + "' not found");
    }
    
    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
    
    public List<Map<String, String>> getTestData(String sheetName) {
        setSheet(sheetName);
        List<Map<String, String>> testData = new ArrayList<>();
        
        Row headerRow = sheet.getRow(0);
        int columnCount = headerRow.getLastCellNum();
        
        // Get column headers
        String[] headers = new String[columnCount];
        for (int i = 0; i < columnCount; i++) {
            headers[i] = getCellValueAsString(headerRow.getCell(i));
        }
        
        // Get data rows
        for (int rowNum = 1; rowNum <= getRowCount(); rowNum++) {
            Map<String, String> rowData = new HashMap<>();
            for (int colNum = 0; colNum < columnCount; colNum++) {
                String value = getCellData(rowNum, colNum);
                rowData.put(headers[colNum], value);
            }
            testData.add(rowData);
        }
        
        return testData;
    }
    
    public void closeWorkbook() {
        try {
            if (workbook != null) {
                workbook.close();
            }
        } catch (IOException e) {
            LogUtils.error("Failed to close Excel workbook", e);
        }
    }
}