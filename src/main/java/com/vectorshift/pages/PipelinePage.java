package com.vectorshift.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class PipelinePage extends BasePage {
    private By newPipelineBtn = By.xpath("//button[contains(text(),'New Pipeline')]");
    private By inputNode = By.id("input-node");
    private By outputNode = By.id("output-node");
    private By runBtn = By.xpath("//button[contains(text(),'Run')]");
    public PipelinePage(WebDriver driver) {
        super(driver);
    }
    public void createPipeline() {
        driver.findElement(newPipelineBtn).click();
        driver.findElement(runBtn).click();
    }
}