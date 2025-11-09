package com.vectorshift.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {
    private By loginBtn = By.xpath("//a[contains(text(),'Login')]");
    private By emailField = By.xpath("//input[@type='email' and @name='email']");
    private By passwordField = By.xpath("//input[@id='radix-:r1:']");
    private By submitBtn = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public void login(String email, String password) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(submitBtn).click();

        // explicit wait for email to be visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));

        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(submitBtn).click();
    }
}