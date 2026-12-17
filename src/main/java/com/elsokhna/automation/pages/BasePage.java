package com.elsokhna.automation.pages;

import com.elsokhna.automation.listeners.TestListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;

import java.time.Duration;
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected final Logger log = LogManager.getLogger(this.getClass());

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement waitForVisible(By locator) {
        log.debug("Waiting for element to be visible: {}", locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        log.debug("Waiting for element to be clickable: {}", locator);
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void clickElement(By locator) {
        log.info("Clicking element: {}", locator);
        waitForClickable(locator).click();
    }

    protected void typeText(By locator, String text) {
        log.info("Typing '{}' into element: {}", text, locator);
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected void typePassword(By locator, String password) {
        log.info("Typing password [********] into element: {}", locator);
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(password);
    }

    protected String getElementText(By locator) {
        String text = waitForVisible(locator).getText().trim();
        log.info("Retrieved text '{}' from element: {}", text, locator);
        return text;
    }

    protected boolean isElementDisplayed(By locator) {
        try {
            boolean displayed = waitForVisible(locator).isDisplayed();
            log.debug("Element {} is displayed: {}", locator, displayed);
            return displayed;
        } catch (Exception e) {
            log.debug("Element {} is NOT displayed (or timed out).", locator);
            return false;
        }
    }
}