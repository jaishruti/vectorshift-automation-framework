package com.vectorshift.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {
    // private By loginBtn = By.xpath("//a[contains(text(),'Login')]");
    private By emailField = By.xpath("//input[@type='email' and @name='email']");
    private By passwordField = By.xpath("//input[@type='password']");
    private By submitBtn = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void clickLogin() {
        driver.findElement(submitBtn).click();
    }

    public void login(String email, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));

        driver.findElement(emailField).sendKeys(email);
        driver.findElement(submitBtn).click();

        // explicit wait for email to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));

        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(submitBtn).click();

        // wait.until(ExpectedConditions.urlContains("app.vectorshift.ai"));
        System.out.println("Waiting for Welcome back header...");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        // WebDriverWait homeWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // homeWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Welcome
        // back']")));

    }
}