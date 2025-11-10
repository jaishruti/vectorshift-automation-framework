package com.vectorshift.tests;

import com.vectorshift.pages.LogoutPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {
    @Test(priority = 3)
    public void verifyLogout() {
        
        LogoutPage logout = new LogoutPage(driver);
        logout.logout();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"),"Redirect after login failed!");
    }
}