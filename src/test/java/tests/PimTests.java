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
import pages.PimPage;
import utils.JsonDataReader;
import utils.RetryAnalyzer;

public class PimTests extends BaseTest {

    private void loginAsAdmin() {
        JsonNode creds = JsonDataReader.getSection("validLogin");
        new LoginPage(getDriver(), getWait())
                .loginAs(creds.get("username").asText(), creds.get("password").asText());
        getWait().until(ExpectedConditions.urlContains("/dashboard/index"));
    }

    @DataProvider(name = "existingEmployeeProvider")
    public Object[][] existingEmployeeProvider() {
        JsonNode node = JsonDataReader.getSection("searchExistingEmployee");
        return new Object[][] { { node.get("name").asText() } };
    }

    @DataProvider(name = "nonExistingEmployeeProvider")
    public Object[][] nonExistingEmployeeProvider() {
        JsonNode node = JsonDataReader.getSection("searchNonExistingEmployee");
        return new Object[][] { { node.get("name").asText() } };
    }

    @DataProvider(name = "newEmployeeProvider")
    public Object[][] newEmployeeProvider() {
        JsonNode node = JsonDataReader.getSection("newEmployee");
        return new Object[][] {
                { node.get("firstName").asText(), node.get("lastName").asText() }
        };
    }

    @Test(dataProvider = "existingEmployeeProvider", retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #4: Search for an employee (PIM module)")
    public void testSearchExistingEmployee(String employeeName) {
        try {
            loginAsAdmin();
            DashboardPage dashboardPage = new DashboardPage(getDriver(), getWait());
            dashboardPage.goToPim();

            PimPage pimPage = new PimPage(getDriver(), getWait());
            pimPage.searchEmployeeByName(employeeName);

            Assert.assertTrue(pimPage.getResultsTableText().toLowerCase().contains(employeeName.toLowerCase()),
                    "Expected search results table to contain: " + employeeName);
            logger.info("TC #4 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #4 failed: {}", e.getMessage());
            throw e;
        }
    }

    @Test(dataProvider = "nonExistingEmployeeProvider", retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #5: Search for a non-existing employee")
    public void testSearchNonExistingEmployee(String employeeName) {
        try {
            loginAsAdmin();
            DashboardPage dashboardPage = new DashboardPage(getDriver(), getWait());
            dashboardPage.goToPim();

            PimPage pimPage = new PimPage(getDriver(), getWait());
            pimPage.searchEmployeeByName(employeeName);

            Assert.assertEquals(pimPage.getNoRecordsFoundMessage(), "No Records Found",
                    "Expected 'No Records Found' message");
            logger.info("TC #5 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #5 failed: {}", e.getMessage());
            throw e;
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #6: Open Add Employee page")
    public void testOpenAddEmployeePage() {
        try {
            loginAsAdmin();
            DashboardPage dashboardPage = new DashboardPage(getDriver(), getWait());
            dashboardPage.goToPim();

            PimPage pimPage = new PimPage(getDriver(), getWait());
            pimPage.openAddEmployee();

            getWait().until(ExpectedConditions.urlContains("/pim/addEmployee"));
            Assert.assertTrue(getDriver().getCurrentUrl().contains("/pim/addEmployee"),
                    "Expected URL to contain /pim/addEmployee");
            Assert.assertTrue(pimPage.isFirstNameDisplayed() && pimPage.isLastNameDisplayed(),
                    "First Name and Last Name fields should be displayed");
            logger.info("TC #6 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #6 failed: {}", e.getMessage());
            throw e;
        }
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #7: Add a new employee with an empty required field")
    public void testAddEmployeeEmptyFirstName() {
        try {
            loginAsAdmin();
            DashboardPage dashboardPage = new DashboardPage(getDriver(), getWait());
            dashboardPage.goToPim();

            PimPage pimPage = new PimPage(getDriver(), getWait());
            pimPage.openAddEmployee();
            pimPage.fillEmployeeName("", "Hassan");
            pimPage.clickSave();

            Assert.assertEquals(pimPage.getFirstNameRequiredMessage(), "Required",
                    "Expected 'Required' validation error under First Name");
            logger.info("TC #7 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #7 failed: {}", e.getMessage());
            throw e;
        }
    }

    @Test(dataProvider = "newEmployeeProvider", retryAnalyzer = RetryAnalyzer.class)
    @Description("TC #8: End-to-end Add a new employee successfully")
    public void testAddEmployeeEndToEnd(String firstName, String lastName) {
        try {
            loginAsAdmin();
            DashboardPage dashboardPage = new DashboardPage(getDriver(), getWait());
            dashboardPage.goToPim();

            PimPage pimPage = new PimPage(getDriver(), getWait());
            pimPage.openAddEmployee();
            pimPage.fillEmployeeName(firstName, lastName);
            pimPage.clickSave();

            Assert.assertTrue(pimPage.isPersonalDetailsLoaded(),
                    "Personal Details page should open after saving employee");

            pimPage.openEmployeeList();
            pimPage.searchEmployeeByName(firstName);

            Assert.assertTrue(pimPage.getResultsTableText().contains(firstName),
                    "Newly created employee should appear in Employee List results");
            logger.info("TC #8 passed");
        } catch (AssertionError | RuntimeException e) {
            logger.error("TC #8 failed: {}", e.getMessage());
            throw e;
        }
    }
}
