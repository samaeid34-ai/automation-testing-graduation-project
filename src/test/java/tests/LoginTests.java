package tests;

import base.BaseTest;
import com.fasterxml.jackson.databind.JsonNode;
import io.qameta.allure.Description;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.JsonDataReader;
import utils.RetryAnalyzer;

public class LoginTests extends BaseTest {

    @DataProvider(name = "validLoginProvider")
    public Object[][] validLoginProvider() {
        JsonNode node = JsonDataReader.getSection("validLogin");
        return new Object[][] {
                { node.get("username").asText(), node.get("password").asText() }
        };
    }

    @DataProvider(name = "invalidLoginProvider")
    public Object[][] invalidLoginProvider() {
        JsonNode node = JsonDataReader.getSection("invalidLogin");
        return new Object[][] {
                { node.get("username").asText(), node.get("password").asText() }
        };
    }

    @Test(dataProvider = "validLoginProvider", retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #1: Login with valid credentials")
    public void testLoginWithValidCredentials(String username, String password) {
        try {
            LoginPage loginPage = new LoginPage(getDriver(), getWait());
            loginPage.loginAs(username, password);

            getWait().until(ExpectedConditions.urlContains("/dashboard/index"));
            Assert.assertTrue(getDriver().getCurrentUrl().contains("/dashboard/index"),
                    "Expected URL to contain /dashboard/index");

            DashboardPage dashboardPage = new DashboardPage(getDriver(), getWait());
            Assert.assertEquals(dashboardPage.getHeaderText(), "Dashboard",
                    "Dashboard header should be displayed");
            logger.info("TC #1 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #1 failed: {}", e.getMessage());
            throw e;
        }
    }

    @Test(dataProvider = "invalidLoginProvider", retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #2: Login with invalid credentials")
    public void testLoginWithInvalidCredentials(String username, String password) {
        try {
            LoginPage loginPage = new LoginPage(getDriver(), getWait());
            loginPage.loginAs(username, password);

            Assert.assertEquals(loginPage.getInvalidCredentialsMessage(), "Invalid credentials",
                    "Expected 'Invalid credentials' error message");
            logger.info("TC #2 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #2 failed: {}", e.getMessage());
            throw e;
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #3: Login with empty fields")
    public void testLoginWithEmptyFields() {
        try {
            LoginPage loginPage = new LoginPage(getDriver(), getWait());
            loginPage.clickLogin();

            Assert.assertTrue(loginPage.getRequiredErrorCount() >= 2,
                    "Expected 'Required' validation messages under both username and password");
            logger.info("TC #3 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #3 failed: {}", e.getMessage());
            throw e;
        }
    }
}
