package com.elsokhna.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By brandLogoLink = By.cssSelector("a.navbar-brand");
    private final By homeNavLink = By.cssSelector("ul.navbar-nav a[href='/']");
    private final By yachtsNavLink = By.cssSelector("ul.navbar-nav a[href='/Yacht']");
    private final By aboutNavLink = By.cssSelector("ul.navbar-nav a[href='/Home/About']");
    private final By contactNavLink = By.cssSelector("ul.navbar-nav a[href='/Home/Contact']");
    private final By loginNavLink = By.cssSelector("ul.navbar-nav a[href='/Account/Login']");
    private final By registerNavLink = By.cssSelector("ul.navbar-nav a[href='/Account/Register']");

    private final By heroSearchButton = By.cssSelector(".search-card form[action='/Yacht'] button[type='submit']");

    private final By featuredYachtCards = By.cssSelector(".yacht-card");
    private final By firstYachtDetailsButton = By.xpath("(//div[contains(@class,'yacht-card')]//a[contains(@href,'/Yacht/Details/')])[1]");
    private final By viewAllYachtsButton = By.cssSelector("a.btn-navy[href='/Yacht']");

    private final By quickContactNameInput = By.cssSelector("#contact input[placeholder='الاسم']");
    private final By quickContactEmailInput = By.cssSelector("#contact input[placeholder='البريد الإلكتروني']");
    private final By quickContactMessageTextarea = By.cssSelector("#contact textarea[placeholder='رسالتك']");
    private final By quickContactSubmitButton = By.cssSelector("#contact button[type='submit']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openLoginPage() {
        clickElement(loginNavLink);
    }

    public void openRegisterPage() {
        clickElement(registerNavLink);
    }

    public void openYachtsPage() {
        clickElement(yachtsNavLink);
    }

    public void clickHeroSearch() {
        clickElement(heroSearchButton);
    }

    public void clickViewAllYachts() {
        clickElement(viewAllYachtsButton);
    }

    public void openFirstYachtDetails() {
        clickElement(firstYachtDetailsButton);
    }

    public int getFeaturedYachtsCount() {
        return driver.findElements(featuredYachtCards).size();
    }

    public void submitQuickContact(String name, String email, String message) {
        typeText(quickContactNameInput, name);
        typeText(quickContactEmailInput, email);
        typeText(quickContactMessageTextarea, message);
        clickElement(quickContactSubmitButton);
    }
}