package com.elsokhna.automation.tests;

import com.elsokhna.automation.driver.DriverFactory;
import com.elsokhna.automation.listeners.TestListener;
import com.elsokhna.automation.utils.FileCleaner;
import com.elsokhna.automation.utils.ScreenshotUtil;
import io.qameta.allure.Allure;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Listeners(TestListener.class)
public class BaseTest {

    protected WebDriver driver;

    @BeforeSuite
    public void cleanOldResults() {
        FileCleaner.cleanDirectory("target/allure-results");
        FileCleaner.cleanDirectory("logs");
        FileCleaner.cleanDirectory("screenshots");
    }

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        DriverFactory.initDriver(browser);
        driver = DriverFactory.getDriver();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String testName = result.getMethod().getMethodName();
            ScreenshotUtil.captureAndAttach(driver, testName);
            attachLogsToAllure(testName);
        }
        DriverFactory.quitDriver();
    }

    private void attachLogsToAllure(String testName) {
        Path logPath = Path.of("logs/elsokhna-automation.log");
        if (Files.exists(logPath)) {
            try {
                String logContent = Files.readString(logPath);
                Allure.addAttachment(testName + " - Execution Log", "text/plain", logContent, ".log");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}