package com.vectorshift.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class LoginPage extends BasePage {
    private By loginBtn = By.xpath("//a[contains(text(),'Login')]");
    private By emailField = By.id("username");
    private By passwordField = By.id("password");
    private By submitBtn = By.xpath("//button[@type='submit']");
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }
    public void login(String email, String password) {
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(submitBtn).click();
    }
}