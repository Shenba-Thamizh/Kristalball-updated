package apTests.base;

import apTests.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseTest {
    protected WebDriver driver;
    protected static ConfigReader config;

    // Logging
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    // Reporting
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeClass
    public void globalSetup() throws IOException {
        logger.info("Global setup started...");
        if (config == null) {
            config = new ConfigReader("src/main/resources/config.properties");
            logger.info("Config loaded successfully.");
        }
        WebDriverManager.chromedriver().clearResolutionCache();
        WebDriverManager.chromedriver().setup();
        logger.info("WebDriverManager setup completed.");

        // Extent Report setup
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        logger.info("Extent Reports initialized.");
    }

    @BeforeMethod
    public void setUp(Method method) {
        logger.info("Starting WebDriver setup for test: {}", method.getName());
        test = extent.createTest(method.getName());

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--headless=new");

        driver = new ChromeDriver(options);
        logger.info("ChromeDriver initialized.");

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get(config.getProperty("baseUrl"));
        logger.info("Navigated to baseUrl: {}", config.getProperty("baseUrl"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (driver != null) {
            if (result.getStatus() == ITestResult.FAILURE) {
                logger.error("Test failed: {}", result.getName());
                test.fail("Test failed: " + result.getThrowable());

                // Screenshot capture
                try {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    String screenshotPath = "test-output/screenshots/" + result.getName() + ".png";
                    FileUtils.copyFile(screenshot, new File(screenshotPath));
                    logger.error("Screenshot saved at: {}", screenshotPath);
                    test.addScreenCaptureFromPath(screenshotPath);
                } catch (Exception e) {
                    logger.error("Failed to capture screenshot: {}", e.getMessage());
                }
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                logger.info("Test passed: {}", result.getName());
                test.pass("Test passed");
            } else if (result.getStatus() == ITestResult.SKIP) {
                logger.warn("Test skipped: {}", result.getName());
                test.skip("Test skipped");
            }

            driver.quit();
            logger.info("WebDriver closed for test: {}", result.getName());
        }
    }

    @AfterClass
    public void tearDownReport() {
        extent.flush();
        logger.info("Extent Reports flushed.");
    }
}
