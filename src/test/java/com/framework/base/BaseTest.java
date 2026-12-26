package com.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.framework.utils.ConfigReader;

import java.io.IOException;

public class BaseTest {

    public static WebDriver driver;

    @BeforeMethod
    public void setup() throws IOException {

        ConfigReader.loadProperties();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(ConfigReader.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}