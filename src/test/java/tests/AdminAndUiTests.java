package tests;

import base.BaseTest;
import com.fasterxml.jackson.databind.JsonNode;
import io.qameta.allure.Description;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.JsonDataReader;
import utils.RetryAnalyzer;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class AdminAndUiTests extends BaseTest {

    private void loginAsAdmin() {
        JsonNode creds = JsonDataReader.getSection("validLogin");
        new LoginPage(getDriver(), getWait())
                .loginAs(creds.get("username").asText(), creds.get("password").asText());
        getWait().until(ExpectedConditions.urlContains("/dashboard/index"));
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #9: Verify Admin > Add User page")
    public void testAdminAddUserPage() {
        try {
            loginAsAdmin();
            DashboardPage dashboardPage = new DashboardPage(getDriver(), getWait());
            dashboardPage.goToAdmin();

            AdminPage adminPage = new AdminPage(getDriver(), getWait());
            adminPage.clickAddUser();

            Assert.assertTrue(adminPage.areAddUserFieldsDisplayed(),
                    "Add User form should display User Role, Employee Name, Username, and Password");
            logger.info("TC #9 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #9 failed: {}", e.getMessage());
            throw e;
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #10: Verify the OrangeHRM footer/branding link")
    public void testFooterBrandingLink() {
        try {
            String originalWindow = getDriver().getWindowHandle();
            Set<String> oldWindows = getDriver().getWindowHandles();

            LoginPage loginPage = new LoginPage(getDriver(), getWait());
            String footerText = loginPage.getFooterText();
            Assert.assertTrue(footerText.contains("OrangeHRM, Inc"),
                    "Footer text should contain 'OrangeHRM, Inc'");

            loginPage.clickFooterBrandingLink();
            getWait().until(ExpectedConditions.numberOfWindowsToBe(oldWindows.size() + 1));

            for (String handle : getDriver().getWindowHandles()) {
                if (!handle.equals(originalWindow)) {
                    getDriver().switchTo().window(handle);
                    break;
                }
            }

            getWait().until(ExpectedConditions.urlContains("orangehrm.com"));
            Assert.assertTrue(getDriver().getCurrentUrl().contains("orangehrm.com"),
                    "New tab URL should contain orangehrm.com");
            logger.info("TC #10 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #10 failed: {}", e.getMessage());
            throw e;
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #11: Verify sidebar menu UI")
    public void testSidebarMenuItems() {
        try {
            loginAsAdmin();
            DashboardPage dashboardPage = new DashboardPage(getDriver(), getWait());
            List<String> actualMenus = dashboardPage.getSidebarMenuLabels();

            List<String> expectedMenus = Arrays.asList(
                    "Admin", "PIM", "Leave", "Time", "Recruitment",
                    "My Info", "Performance", "Dashboard", "Directory"
            );

            for (String item : expectedMenus) {
                Assert.assertTrue(actualMenus.contains(item),
                        "Sidebar menu is missing expected item: " + item);
            }
            logger.info("TC #11 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #11 failed: {}", e.getMessage());
            throw e;
        }
    }
}
