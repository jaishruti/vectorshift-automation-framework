package com.vectorshift.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    // private WebDriver driver;

    private By loginButton = By.xpath("//strong[@class='framer-text' and text()='Log in']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
}
