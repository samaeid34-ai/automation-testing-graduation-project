package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PimPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By addEmployeeTopNav = By.xpath("//a[contains(@class,'oxd-topbar-body-nav-tab-item') and normalize-space()='Add Employee']");
    private final By employeeListTopNav = By.xpath("//a[contains(@class,'oxd-topbar-body-nav-tab-item') and normalize-space()='Employee List']");

    private final By firstNameInput = By.name("firstName");
    private final By lastNameInput = By.name("lastName");
    private final By saveButton = By.cssSelector("button[type='submit']");
    private final By firstNameRequiredError = By.xpath("//input[@name='firstName']/ancestor::div[contains(@class,'oxd-input-group')]//span[contains(@class,'oxd-input-field-error-message')]");
    private final By personalDetailsHeading = By.xpath("//h6[normalize-space()='Personal Details']");

    private final By searchEmployeeNameInput = By.xpath("//label[normalize-space()='Employee Name']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By noRecordsFoundText = By.xpath("//span[normalize-space()='No Records Found']");
    private final By tableBody = By.cssSelector(".oxd-table-body");

    public PimPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    @Step("Open Add Employee page")
    public void openAddEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeTopNav)).click();
    }

    @Step("Open Employee List page")
    public void openEmployeeList() {
        wait.until(ExpectedConditions.elementToBeClickable(employeeListTopNav)).click();
    }

    public boolean isFirstNameDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).isDisplayed();
    }

    public boolean isLastNameDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput)).isDisplayed();
    }

    @Step("Enter First Name: {0} and Last Name: {1}")
    public void fillEmployeeName(String firstName, String lastName) {
        if (firstName != null) {
            var fn = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
            fn.clear();
            fn.sendKeys(firstName);
        }
        if (lastName != null) {
            var ln = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput));
            ln.clear();
            ln.sendKeys(lastName);
        }
    }

    @Step("Click Save employee")
    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public String getFirstNameRequiredMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameRequiredError)).getText().trim();
    }

    public boolean isPersonalDetailsLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(personalDetailsHeading)).isDisplayed();
    }

    @Step("Search employee by name: {0}")
    public void searchEmployeeByName(String name) {
        var input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchEmployeeNameInput));
        input.clear();
        input.sendKeys(name);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public String getNoRecordsFoundMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(noRecordsFoundText)).getText().trim();
    }

    public String getResultsTableText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tableBody)).getText();
    }
}
