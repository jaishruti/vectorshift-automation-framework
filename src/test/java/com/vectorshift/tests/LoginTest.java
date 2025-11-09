package com.vectorshift.tests;
import com.vectorshift.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class LoginTest extends BaseTest {
    @Test(priority = 1)
    public void verifyLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();
        loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
        Assert.assertTrue(driver.getCurrentUrl().contains("app.vectorshift.ai"), "Login failed!");
    }
}