package com.inkarto.utilities;

import java.io.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.Assert;

public class ExcelUtils {
    String fileName;
    FileInputStream fis;
    FileOutputStream fos;
    Workbook wb;
    Sheet sheet;
    CellStyle style;

    public ExcelUtils(String excelName) {
        this.fileName = System.getProperty("user.dir") + "\\src\\test\\resources\\" + excelName;
        try {
            fis = new FileInputStream(new File(fileName));
            wb = new XSSFWorkbook(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getRowCount(String sheetName) {
        sheet = wb.getSheet(sheetName);
        return sheet.getPhysicalNumberOfRows();
    }

    public int getColumnCount(String sheetName) {
        sheet = wb.getSheet(sheetName);
        return sheet.getRow(0).getLastCellNum();
    }

    public String getCellData(String sheetName, int rownum, int columnum) {
        sheet = wb.getSheet(sheetName);
        Cell cell = sheet.getRow(rownum).getCell(columnum, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        try {
            return new DataFormatter().formatCellValue(cell);
        } catch (Exception e) {
            e.printStackTrace();
            return "Missing Data";
        }
    }
    public void setCellData(String sheetName, int rowIndex, int columnIndex, String data) throws IOException {
        sheet = wb.getSheet(sheetName);
        Row row = sheet.getRow(rowIndex);
        if (row == null) row = sheet.createRow(rowIndex);
        Cell cell = row.getCell(columnIndex);
        if (cell == null) cell = row.createCell(columnIndex);
        cell.setCellValue(data);
        // Create a cell style with center alignment and borders
        CellStyle cellStyle = wb.createCellStyle();
        cellStyle.setAlignment(HorizontalAlignment.CENTER);
        cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);
        cell.setCellStyle(cellStyle);
        sheet.autoSizeColumn(columnIndex);
        fis.close();
        fos = new FileOutputStream(fileName);
        wb.write(fos);
        fos.close();
    }
    public void fillGreenColor(String sheetName, int rownum, int columnIndex) throws IOException {
        fillColor(sheetName, rownum, columnIndex, IndexedColors.GREEN);
    }
    public void fillRedColor(String sheetName, int rownum, int columnIndex) throws IOException {
        fillColor(sheetName, rownum, columnIndex, IndexedColors.RED);
    }
    private void fillColor(String sheetName, int rownum, int columnIndex, IndexedColors color) throws IOException {
        sheet = wb.getSheet(sheetName);
        Row row = sheet.getRow(rownum);
        if (row == null) row = sheet.createRow(rownum);
        Cell cell = row.getCell(columnIndex);
        if (cell == null) cell = row.createCell(columnIndex);
        style = wb.createCellStyle();
        // Set fill color
        style.setFillForegroundColor(color.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        // Set borders
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        // Set alignment
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        cell.setCellStyle(style);
        fos = new FileOutputStream(fileName);
        wb.write(fos);
        fos.close();
    }



    public void validation(String sheetName, int rownum, int columnIndex, String actual, String expected) {
        try {
            Assert.assertEquals(actual, expected);
            setCellData(sheetName, rownum, columnIndex, "PASS");
            fillGreenColor(sheetName, rownum, columnIndex);
            
        } catch (Throwable e) {
            try { 
            	setCellData(sheetName, rownum, columnIndex, "FAIL");
            	fillRedColor(sheetName, rownum, columnIndex);
                
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
            throw new AssertionError("Validation failed: " + e.getMessage());
        }
    }


    public void closeFile() {
        try {
            if (fos != null) fos.close();
            if (wb != null) wb.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
