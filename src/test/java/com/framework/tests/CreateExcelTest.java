package com.framework.tests;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class CreateExcelTest {

    @Test
    public void createExcelFile() throws IOException {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Sheet1");

        // Header row
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("username");
        header.createCell(1).setCellValue("password");

        // First user
        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("standard_user");
        row1.createCell(1).setCellValue("secret_sauce");

        // Second user
        Row row2 = sheet.createRow(2);
        row2.createCell(0).setCellValue("problem_user");
        row2.createCell(1).setCellValue("secret_sauce");

        // Create folder
        java.io.File folder =
            new java.io.File("src/test/resources/testdata");

        folder.mkdirs();

        // Save Excel file
        FileOutputStream fos = new FileOutputStream(
            "src/test/resources/testdata/TestData.xlsx"
        );

        workbook.write(fos);

        fos.close();
        workbook.close();

        System.out.println("Excel file created successfully!");
    }
}