package com.elsokhna.automation.listeners;

import com.elsokhna.automation.driver.DriverFactory;
import com.elsokhna.automation.utils.ScreenshotUtil;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TestListener implements ITestListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);
    private static final String LOG_FILE_PATH = "logs/elsokhna-automation.log";

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("================ STARTING TEST: {} ================", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("================ PASSED TEST: {} ================", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        logger.error("================ FAILED TEST: {} ================", testName, result.getThrowable());


    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("================ SKIPPED TEST: {} ================", result.getMethod().getMethodName());
    }

    private void attachLogs(String testName) {
        Path logPath = Path.of(LOG_FILE_PATH);
        if (Files.exists(logPath)) {
            try {
                String logContent = Files.readString(logPath);
                Allure.addAttachment(testName + " - Execution Log", "text/plain", logContent, ".log");
            } catch (IOException e) {
                logger.error("Failed to attach log file to Allure", e);
            }
        }
    }
}