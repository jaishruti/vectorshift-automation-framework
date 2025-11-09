package com.vectorshift.tests;
import com.vectorshift.pages.DashboardPage;
import com.vectorshift.pages.PipelinePage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class PipelineWorkflowTest extends BaseTest {
    @Test(priority = 2)
    public void verifyPipelineFlow() {
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.openPipelines();
        PipelinePage pipeline = new PipelinePage(driver);
        pipeline.createPipeline();
        Assert.assertTrue(driver.getPageSource().contains("Configuration"), "Pipeline flow not triggered correctly!");
    }
}