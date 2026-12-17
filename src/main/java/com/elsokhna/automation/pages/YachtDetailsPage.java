package com.elsokhna.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class YachtDetailsPage extends BasePage {

    private final String baseUrl = "http://elsokhnayakht.runasp.net/Yachts/Details/";

    private final By yachtGalleryContainer = By.id("yachtGallery");
    private final By yachtGalleryImage = By.cssSelector(".yacht-gallery-img");
    private final By yachtVideo = By.cssSelector("video source");
    private final By yachtTitle = By.cssSelector("section.container h3.fw-bold");
    private final By locationAndOwnerInfo = By.cssSelector("section.container p.text-muted.mb-3");
    private final By yachtDescription = By.cssSelector("section.container p.mb-4");
    private final By capacityValue = By.xpath("//i[contains(@class,'fa-users')]/following-sibling::div[@class='fw-bold']");
    private final By lengthValue = By.xpath("//i[contains(@class,'fa-ruler')]/following-sibling::div[@class='fw-bold']");
    private final By bedroomsValue = By.xpath("//i[contains(@class,'fa-bed')]/following-sibling::div[@class='fw-bold']");
    private final By bathroomsValue = By.xpath("//i[contains(@class,'fa-bath')]/following-sibling::div[@class='fw-bold']");

    private final By reviewsHeading = By.xpath("//h5[contains(text(),'التقييمات')]");
    private final By bookNowButton = By.cssSelector(".yacht-details-price-card a[href*='/Booking/Create']");

    public YachtDetailsPage(WebDriver driver) {
        super(driver);
    }

    public YachtDetailsPage open(int yachtId) {
        driver.get(baseUrl + yachtId);
        return this;
    }

    public String getYachtTitle() {
        return getElementText(yachtTitle);
    }

    public String getLocationAndOwner() {
        return getElementText(locationAndOwnerInfo);
    }

    public String getDescription() {
        return getElementText(yachtDescription);
    }

    public String getCapacity() {
        return getElementText(capacityValue);
    }

    public String getLength() {
        return getElementText(lengthValue);
    }

    public String getBedrooms() {
        return getElementText(bedroomsValue);
    }

    public String getBathrooms() {
        return getElementText(bathroomsValue);
    }

    public boolean isGalleryDisplayed() {
        return isElementDisplayed(yachtGalleryContainer);
    }

    public boolean isVideoPresent() {
        return !driver.findElements(yachtVideo).isEmpty();
    }

    public String getReviewsHeading() {
        return getElementText(reviewsHeading);
    }

    public void clickBookNow() {
        clickElement(bookNowButton);
    }
}