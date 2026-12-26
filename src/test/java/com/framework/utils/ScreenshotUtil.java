package com.framework.utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver, String testName) throws IOException {

        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String path = "screenshots/" + testName + ".png";

        File destination = new File(path);

        destination.getParentFile().mkdirs();

        FileUtils.copyFile(source, destination);

        return destination.getAbsolutePath();
    }
}