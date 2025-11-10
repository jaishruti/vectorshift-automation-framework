package com.vectorshift.tests;

import com.vectorshift.pages.HomePage;
import com.vectorshift.pages.LoginPage;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test(priority = 1)
    public void verifyLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();

        // Handle new tab
        String originalWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        // swwitch to new tab
        for (String window : allWindows) {
            if (!window.equals(originalWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(prop.getProperty("username"), prop.getProperty("password"));

        WebElement heading = driver.findElement(By.xpath("//h1[text()='Welcome back']"));
        Assert.assertEquals(heading.getText(), "Welcome back", "Login failed!");
    }
}