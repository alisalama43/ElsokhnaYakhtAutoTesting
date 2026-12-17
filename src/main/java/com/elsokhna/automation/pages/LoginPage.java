package com.elsokhna.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final String pageUrl = "http://elsokhnayakht.runasp.net/Account/Login";

    private final By emailInput = By.id("Email");
    private final By passwordInput = By.id("Password");
    private final By rememberMeCheckbox = By.id("RememberMe");
    private final By loginSubmitButton = By.cssSelector("form[action='/Account/Login'] button[type='submit']");
    private final By registerLink = By.cssSelector(".auth-card a[href='/Account/Register']");

    private final By emailValidationError = By.cssSelector("span[data-valmsg-for='Email']");
    private final By passwordValidationError = By.cssSelector("span[data-valmsg-for='Password']");
    private final By generalValidationSummary = By.xpath(
            "//div[contains(@class,'text-danger') or contains(@class,'alert') or contains(@class,'validation-summary')]//li | //*[contains(text(),'البريد الإلكتروني أو كلمة المرور غير صحيحة')]"
    );

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(pageUrl);
        return this;
    }

    public void login(String email, String password, boolean rememberMe) {
        typeText(emailInput, email);
        typeText(passwordInput, password);
        if (rememberMe && !driver.findElement(rememberMeCheckbox).isSelected()) {
            clickElement(rememberMeCheckbox);
        }
        clickElement(loginSubmitButton);
    }

    public void login(String email, String password) {
        login(email, password, false);
    }

    public String getEmailValidationMessage() {
        return getElementText(emailValidationError);
    }

    public String getPasswordValidationMessage() {
        return getElementText(passwordValidationError);
    }

    public String getGeneralErrorMessage() {
        return getElementText(generalValidationSummary);
    }

    public void clickRegisterLink() {
        clickElement(registerLink);
    }
}