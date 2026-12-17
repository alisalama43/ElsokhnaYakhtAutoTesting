package com.elsokhna.automation.tests;

import com.elsokhna.automation.models.LoginData;
import com.elsokhna.automation.pages.LoginPage;
import com.elsokhna.automation.utils.JsonDataReader;
import com.fasterxml.jackson.core.type.TypeReference;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return JsonDataReader.readAsDataProvider(
                "testdata/loginData.json",
                new TypeReference<List<LoginData>>() {}
        );
    }

    @Test(dataProvider = "loginData")
    public void testLoginScenarios(LoginData testData) {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open()
                .login(testData.email(), testData.password());

        switch (testData.expectedType()) {
            case "success" -> {
                String currentUrl = driver.getCurrentUrl();
                Assert.assertFalse(currentUrl.contains("/Account/Login"), "Expected successful login redirect for: " + testData.testName());
            }
            case "emailValidation" -> {
                String emailError = loginPage.getEmailValidationMessage();
                Assert.assertFalse(emailError.isEmpty(), "Expected email validation error for: " + testData.testName());
            }
            case "passwordValidation" -> {
                String passwordError = loginPage.getPasswordValidationMessage();
                Assert.assertFalse(passwordError.isEmpty(), "Expected password validation error for: " + testData.testName());
            }
            case null, default -> {
                String generalError = loginPage.getGeneralErrorMessage();
                Assert.assertFalse(generalError.isEmpty(), "Expected general login error for: " + testData.testName());
            }
        }
    }
}