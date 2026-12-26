package com.framework.tests;

import java.io.IOException;

import org.testng.annotations.Test;

import com.framework.utils.ExcelReader;

public class ReadExcelTest {

    @Test
    public void readExcelData() throws IOException {

        ExcelReader.readExcel();
    }
}