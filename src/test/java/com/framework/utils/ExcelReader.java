package com.framework.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ExcelReader {

    public static void readExcel() throws IOException {

        FileInputStream fis = new FileInputStream(
            "src/test/resources/testdata/TestData.xlsx"
        );

        Workbook workbook = new XSSFWorkbook(fis);

        Sheet sheet = workbook.getSheet("Sheet1");

        int rows = sheet.getPhysicalNumberOfRows();

        for (int i = 1; i < rows; i++) {

            Row row = sheet.getRow(i);

            String username = row.getCell(0).getStringCellValue();
            String password = row.getCell(1).getStringCellValue();

            System.out.println("Username: " + username);
            System.out.println("Password: " + password);
        }

        workbook.close();
        fis.close();
    }
    @DataProvider(name = "loginData")
public static Object[][] getExcelData() throws IOException {

    FileInputStream fis = new FileInputStream(
        "src/test/resources/testdata/TestData.xlsx"
    );

    Workbook workbook = new XSSFWorkbook(fis);

    Sheet sheet = workbook.getSheet("Sheet1");

    int rows = sheet.getPhysicalNumberOfRows();

    Object[][] data = new Object[rows - 1][2];

    for (int i = 1; i < rows; i++) {

        data[i - 1][0] = sheet.getRow(i).getCell(0).getStringCellValue();

        data[i - 1][1] = sheet.getRow(i).getCell(1).getStringCellValue();
    }

    workbook.close();
    fis.close();

    return data;
}
}