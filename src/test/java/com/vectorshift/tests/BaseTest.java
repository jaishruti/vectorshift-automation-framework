package com.vectorshift.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected Properties prop;

    @BeforeSuite
    public void setup() throws IOException {
        prop = new Properties();
        prop.load(new FileInputStream("src/test/resources/config.properties"));

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(prop.getProperty("baseURL"));
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }
}