package com.elsokhna.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OwnerBookingsPage extends BasePage {

    private final String pageUrl = "http://elsokhnayakht.runasp.net/Owner/Bookings";

    private final By pageHeading = By.cssSelector("section.container h3.fw-bold");
    private final By ownerDashboardNavLink = By.cssSelector("ul.navbar-nav a[href='/Owner/Dashboard']");

    private final By bookingsTable = By.cssSelector("table.table");
    private final By bookingRows = By.cssSelector("table.table tbody tr");
    private final By firstRowYachtName = By.xpath("(//table/tbody/tr)[1]/td[1]");
    private final By firstRowCustomerName = By.xpath("(//table/tbody/tr)[1]/td[2]");
    private final By firstRowDate = By.xpath("(//table/tbody/tr)[1]/td[3]");
    private final By firstRowTime = By.xpath("(//table/tbody/tr)[1]/td[4]");
    private final By firstRowStatusBadge = By.xpath("(//table/tbody/tr)[1]/td[5]//span[contains(@class,'badge')]");

    private final By firstAcceptButton = By.xpath("(//form[contains(@action,'/Owner/ConfirmBooking/')]//button[@type='submit'])[1]");
    private final By firstRejectButton = By.xpath("(//form[contains(@action,'/Owner/RejectBooking/')]//button[@type='submit'])[1]");

    public OwnerBookingsPage(WebDriver driver) {
        super(driver);
    }

    public OwnerBookingsPage open() {
        driver.get(pageUrl);
        return this;
    }

    public void navigateToDashboard() {
        clickElement(ownerDashboardNavLink);
    }

    public String getPageHeading() {
        return getElementText(pageHeading);
    }

    public int getBookingsCount() {
        return driver.findElements(bookingRows).size();
    }

    public String getFirstBookingYachtName() {
        return getElementText(firstRowYachtName);
    }

    public String getFirstBookingCustomerName() {
        return getElementText(firstRowCustomerName);
    }

    public String getFirstBookingStatus() {
        return getElementText(firstRowStatusBadge);
    }

    public void acceptFirstBooking() {
        clickElement(firstAcceptButton);
    }

    public void rejectFirstBooking() {
        clickElement(firstRejectButton);
    }

    public void acceptBookingById(int bookingId) {
        clickElement(By.cssSelector("form[action='/Owner/ConfirmBooking/" + bookingId + "'] button[type='submit']"));
    }

    public void rejectBookingById(int bookingId) {
        clickElement(By.cssSelector("form[action='/Owner/RejectBooking/" + bookingId + "'] button[type='submit']"));
    }
}