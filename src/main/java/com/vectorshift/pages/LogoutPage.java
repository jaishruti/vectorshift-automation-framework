package com.vectorshift.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage extends BasePage {
    private By profile = By.xpath("//div[@id='radix-:r5:']");
    private By logoutBtn = By.xpath("//div[text()='Sign Out']/parent::div");

    public LogoutPage(WebDriver driver) {
        super(driver);
    }

    public void logout() {
        driver.findElement(profile).click();
        driver.findElement(logoutBtn).click();
    }
}