package com.framework.listeners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.framework.base.BaseTest;
import com.framework.utils.ExtentReportManager;
import com.framework.utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {

        ExtentReportManager.setupReport();
    }

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getName();

        if (result.getParameters().length > 0) {
            testName += " - " + result.getParameters()[0];
        }

        ExtentReportManager.test =
                ExtentReportManager.extent.createTest(testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentReportManager.test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentReportManager.test.fail(result.getThrowable());

        if (BaseTest.driver != null) {

            try {
                String path = ScreenshotUtil.captureScreenshot(
                        BaseTest.driver,
                        result.getName() + "_" + System.currentTimeMillis()
                );

                ExtentReportManager.test.addScreenCaptureFromPath(path);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentReportManager.test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentReportManager.extent.flush();
    }
}