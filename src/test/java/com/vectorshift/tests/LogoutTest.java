package com.vectorshift.tests;
import com.vectorshift.pages.LogoutPage;
import org.testng.annotations.Test;
public class LogoutTest extends BaseTest {
    @Test(priority = 3)
    public void verifyLogout() {
        LogoutPage logout = new LogoutPage(driver);
        logout.logout();
        assert driver.getCurrentUrl().contains("login");
    }
}