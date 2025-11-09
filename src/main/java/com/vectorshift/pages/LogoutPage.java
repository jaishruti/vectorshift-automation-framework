package com.vectorshift.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class LogoutPage extends BasePage {
    private By profileIcon = By.xpath("//div[@class='profile-icon']");
    private By logoutBtn = By.xpath("//a[contains(text(),'Logout')]");
    public LogoutPage(WebDriver driver) {
        super(driver);
    }
    public void logout() {
        driver.findElement(profileIcon).click();
        driver.findElement(logoutBtn).click();
    }
}