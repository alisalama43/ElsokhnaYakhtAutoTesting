package com.elsokhna.automation.utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    private static final String SCREENSHOT_DIR = "screenshots";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    private ScreenshotUtil() {
    }

    public static void captureAndAttach(WebDriver driver, String testName) {
        if (driver == null) {
            LogUtil.warn("WebDriver is null, skipping screenshot for: {}", testName);
            return;
        }

        byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

        saveToFile(screenshotBytes, testName);
        Allure.addAttachment(testName + " - Failure Screenshot", "image/png", new ByteArrayInputStream(screenshotBytes), ".png");
        LogUtil.info("Captured and attached screenshot for test: {}", testName);
    }

    private static void saveToFile(byte[] bytes, String testName) {
        try {
            Path dirPath = Path.of(SCREENSHOT_DIR);
            if (!Files.exists(dirPath)) {
                Files.createDirectories(dirPath);
            }

            String timestamp = LocalDateTime.now().format(FORMATTER);
            Path filePath = dirPath.resolve(testName + "_" + timestamp + ".png");
            Files.write(filePath, bytes);
            LogUtil.debug("Saved screenshot to file: {}", filePath);
        } catch (IOException e) {
            LogUtil.error("Failed to save screenshot file for: " + testName, e);
        }
    }
}