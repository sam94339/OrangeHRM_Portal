package TestPackage;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import BasePackage.BaseClass;
import Pages.DashBoard;
import Pages.LoginPage;

public class LoginTest extends BaseClass {

    private static final String VALID_USERNAME = "Admin";
    private static final String VALID_PASSWORD = "admin123";
    private static final String INVALID_USERNAME = "wronguser";
    private static final String INVALID_PASSWORD = "wrongpass";
    private static final String INVALID_CREDENTIALS_MESSAGE = "Invalid credentials";
    DashBoard dashboard;

    @Test
    public void negativeTest_invalidUsernameAndPassword() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(INVALID_USERNAME, INVALID_PASSWORD);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Expected invalid credential error message to be displayed");
        Assert.assertEquals(loginPage.getInvalidCredentialsText(), INVALID_CREDENTIALS_MESSAGE,
                "Expected the invalid credentials message to match exactly");
    }

    @Test
    public void negativeTest_invalidUsernameValidPassword() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(INVALID_USERNAME, VALID_PASSWORD);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Expected invalid credential error message to be displayed");
        Assert.assertEquals(loginPage.getInvalidCredentialsText(), INVALID_CREDENTIALS_MESSAGE,
                "Expected the invalid credentials message to match exactly");
    }

    @Test
    public void negativeTest_validUsernameInvalidPassword() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(VALID_USERNAME, INVALID_PASSWORD);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Expected invalid credential error message to be displayed");
        Assert.assertEquals(loginPage.getInvalidCredentialsText(), INVALID_CREDENTIALS_MESSAGE,
                "Expected the invalid credentials message to match exactly");
    }

    @Test
    public void positiveTest_validUsernameAndPassword() {
        LoginPage loginPage = new LoginPage(getDriver());
        dashboard = new DashBoard(getDriver());
        dashboard = loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        Assert.assertEquals(dashboard.heading(), "Dashboard");

        getWait().until(ExpectedConditions.urlContains("dashboard"));
        Assert.assertTrue(getCurrentURL().contains("dashboard"), "Expected user to be redirected to the dashboard after successful login");
    }
}
