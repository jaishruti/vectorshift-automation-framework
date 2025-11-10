package com.vectorshift.tests;

import com.vectorshift.pages.DashboardPage;
import com.vectorshift.pages.PipelinePage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PipelineWorkflowTest extends BaseTest {
    @Test(priority = 2)
    public void verifyPipelineFlow() {
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openPipelines();
        PipelinePage pipeline = new PipelinePage(driver);
        pipeline.createPipeline();
        pipeline.connectNode();
        // run click
        pipeline.clickRun();

        // check modal opens
        Assert.assertTrue(pipeline.openModal(), "Configuration modal did not open or input field not visible!");
        System.out.println("Configuration modal opened successfully!");

        // enter text and verify
        String inputText = "Hello";
        String enteredText = pipeline.verifyInput(inputText);
        Assert.assertEquals(inputText, enteredText, "Input text not eneterd correctly");

        // run pipeline
        WebElement modalRun = driver.findElement(By.xpath("// button[text()='Run']"));
        modalRun.click();

        // verify output appears
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement output = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("(//div[@id='pipeline-sidebar-run-output_text']//p)[1]")));

        Assert.assertEquals(output.getText(), inputText, "Output text does not match input!");

    }
}