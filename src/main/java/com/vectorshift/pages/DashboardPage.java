package com.vectorshift.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    private By pipelineMenu = By.xpath("//span[text()='Pipelines']/parent::button");
    private By selectPipeline = By.xpath("//p[text()='Untitled Pipeline']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void openPipelines() {
        driver.findElement(pipelineMenu).click();
        driver.findElement(selectPipeline).click();

    }
}