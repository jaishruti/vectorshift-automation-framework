package com.vectorshift.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class DashboardPage extends BasePage {
    private By pipelineMenu = By.xpath("//a[contains(text(),'Pipelines')]");
    public DashboardPage(WebDriver driver) {
        super(driver);
    }
    public void openPipelines() {
        driver.findElement(pipelineMenu).click();
    }
}