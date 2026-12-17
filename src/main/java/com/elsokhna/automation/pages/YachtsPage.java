package com.elsokhna.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class YachtsPage extends BasePage {

    private final String pageUrl = "http://elsokhnayakht.runasp.net/Yacht";

    private final By keywordInput = By.id("Keyword");
    private final By locationInput = By.id("Location");
    private final By capacityInput = By.id("Capacity");
    private final By searchSubmitButton = By.cssSelector("form[action='/Yacht'] button[type='submit']");

    private final By resultsCountText = By.xpath("//p[contains(text(),'تم العثور على')]");
    private final By yachtCardsList = By.cssSelector(".yacht-card");
    private final By yachtTitlesList = By.cssSelector(".yacht-card .card-title");
    private final By firstYachtDetailsButton = By.xpath("(//div[contains(@class,'yacht-card')]//a[contains(@href,'/Yacht/Details/')])[1]");

    public YachtsPage(WebDriver driver) {
        super(driver);
    }

    public YachtsPage open() {
        driver.get(pageUrl);
        return this;
    }

    public YachtsPage filterYachts(String keyword, String location, String capacity) {
        if (keyword != null && !keyword.isEmpty()) {
            typeText(keywordInput, keyword);
        }
        if (location != null && !location.isEmpty()) {
            typeText(locationInput, location);
        }
        if (capacity != null && !capacity.isEmpty()) {
            typeText(capacityInput, capacity);
        }
        clickElement(searchSubmitButton);
        return this;
    }

    public String getResultsCountText() {
        return getElementText(resultsCountText);
    }

    public int getDisplayedYachtsCount() {
        return driver.findElements(yachtCardsList).size();
    }

    public YachtDetailsPage openFirstYachtDetails() {
        clickElement(firstYachtDetailsButton);
        return new YachtDetailsPage(driver);
    }

    public YachtDetailsPage openYachtDetailsById(int yachtId) {
        clickElement(By.cssSelector("a[href='/Yacht/Details/" + yachtId + "']"));
        return new YachtDetailsPage(driver);
    }
}