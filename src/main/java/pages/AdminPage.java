package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By addUserButton = By.xpath("//button[normalize-space()='Add']");
    private final By userRoleLabel = By.xpath("//label[normalize-space()='User Role']");
    private final By employeeNameLabel = By.xpath("//label[normalize-space()='Employee Name']");
    private final By usernameLabel = By.xpath("//label[normalize-space()='Username']");
    private final By passwordLabel = By.xpath("//label[normalize-space()='Password']");

    public AdminPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    @Step("Click Add User button")
    public void clickAddUser() {
        wait.until(ExpectedConditions.elementToBeClickable(addUserButton)).click();
    }

    public boolean areAddUserFieldsDisplayed() {
        boolean role = wait.until(ExpectedConditions.visibilityOfElementLocated(userRoleLabel)).isDisplayed();
        boolean empName = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameLabel)).isDisplayed();
        boolean user = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameLabel)).isDisplayed();
        boolean pass = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordLabel)).isDisplayed();
        return role && empName && user && pass;
    }
}
