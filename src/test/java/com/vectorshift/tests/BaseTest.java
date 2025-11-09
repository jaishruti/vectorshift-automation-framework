package com.vectorshift.tests;
import io.github.bonigarcia.wdm.WebDriverManager;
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
    @BeforeClass
    public void setup() throws IOException {
        prop = new Properties();
        prop.load(new FileInputStream("src/test/resources/config.properties"));
        String browser = prop.getProperty("browser");
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(prop.getProperty("baseURL"));
    }
    @AfterClass
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }
}