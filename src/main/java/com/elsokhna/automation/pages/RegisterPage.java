package com.elsokhna.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private final String pageUrl = "http://elsokhnayakht.runasp.net/Account/Register";

    private final By fullNameInput = By.id("FullName");
    private final By emailInput = By.id("Email");
    private final By phoneNumberInput = By.id("PhoneNumber");
    private final By passwordInput = By.id("Password");
    private final By confirmPasswordInput = By.id("ConfirmPassword");
    private final By registerAsOwnerSwitch = By.id("RegisterAsOwner");
    private final By registerSubmitButton = By.cssSelector("form[action='/Account/Register'] button[type='submit']");
    private final By loginRedirectLink = By.cssSelector(".auth-card a[href='/Account/Login']");

    private final By fullNameError = By.cssSelector("span[data-valmsg-for='FullName']");
    private final By emailError = By.cssSelector("span[data-valmsg-for='Email']");
    private final By phoneError = By.cssSelector("span[data-valmsg-for='PhoneNumber']");
    private final By passwordError = By.cssSelector("span[data-valmsg-for='Password']");
    private final By confirmPasswordError = By.cssSelector("span[data-valmsg-for='ConfirmPassword']");
    private final By generalValidationSummary = By.cssSelector(".validation-summary-errors");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage open() {
        driver.get(pageUrl);
        return this;
    }

    public void registerUser(String fullName, String email, String phone, String password, String confirmPassword, boolean isOwner) {
        typeText(fullNameInput, fullName);
        typeText(emailInput, email);
        typeText(phoneNumberInput, phone);
        typeText(passwordInput, password);
        typeText(confirmPasswordInput, confirmPassword);

        if (isOwner && !driver.findElement(registerAsOwnerSwitch).isSelected()) {
            clickElement(registerAsOwnerSwitch);
        }

        clickElement(registerSubmitButton);
    }

    public void clickLoginLink() {
        clickElement(loginRedirectLink);
    }

    public String getFullNameError() {
        return getElementText(fullNameError);
    }

    public String getEmailError() {
        return getElementText(emailError);
    }

    public String getPhoneError() {
        return getElementText(phoneError);
    }

    public String getPasswordError() {
        return getElementText(passwordError);
    }

    public String getConfirmPasswordError() {
        return getElementText(confirmPasswordError);
    }

    public String getGeneralErrorMessage() {
        return getElementText(generalValidationSummary);
    }
}