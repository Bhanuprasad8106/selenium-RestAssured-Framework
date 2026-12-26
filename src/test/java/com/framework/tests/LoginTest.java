package com.framework.tests;

import org.testng.annotations.Test;
import org.testng.annotations.Listeners;

import com.framework.base.BaseTest;
import com.framework.pages.LoginPage;
import com.framework.utils.ExcelReader;
import com.framework.listeners.TestListener;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = ExcelReader.class)
    public void verifyLogin(String username, String password) {

        LoginPage login = new LoginPage(driver);

        login.login(username, password);

        System.out.println("Login successful for: " + username);
    }
}