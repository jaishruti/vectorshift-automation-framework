package com.vectorshift.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PipelinePage extends BasePage {
    private By newPipelineBtn = By.xpath("//button[contains(text(),'New Pipeline')]");
    private By inputNode = By.xpath("//div[@id='pipeline-header-node-Input']");
    private By outputNode = By.xpath("div[@id='pipeline-header-node-Output']");
    private By inputConnector = By
            .xpath("//div[contains(@class,'react-flow__handle-right') and contains(@class,'source')]");
    private By outputConnector = By.xpath("//div[contains(@class,'react-flow__handle-left')]");
    private By runBtn = By.xpath("//button[@id='pipeline-top-header-run']");

    public PipelinePage(WebDriver driver) {
        super(driver);
    }

    public void createPipeline() {
        driver.findElement(inputNode).click();
        driver.findElement(outputNode).click();
        driver.findElement(runBtn).click();
    }

    public void connectNode() {
        Actions actions = new Actions(driver);
        WebElement ic = driver.findElement(inputConnector);
        WebElement oc = driver.findElement(outputConnector);
        actions.clickAndHold(ic).moveToElement(oc).release().perform();
    }

    public void clickRun() {
        driver.findElement(runBtn).click();
    }

    public boolean openModal() {
        By configuration = By.xpath("//div[text()='Configuration']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(configuration));
        return driver.findElement(configuration).isDisplayed();
    }

    public String verifyInput(String inputText){
        WebElement textAreaElement = driver.findElement(By.xpath("(//textarea)[1]"));
        String textValue = textAreaElement.getAttribute("value");
        return textValue;
    }
    
}