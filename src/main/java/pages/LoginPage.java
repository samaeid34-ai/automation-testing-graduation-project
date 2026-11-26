package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By invalidCredentialsAlert = By.cssSelector(".oxd-alert-content-text");
    private final By fieldRequiredErrors = By.cssSelector(".oxd-input-group .oxd-input-field-error-message");
    private final By footerBrandingLink = By.cssSelector(".orangehrm-copyright-wrapper a");
    private final By footerContainer = By.cssSelector(".orangehrm-copyright-wrapper");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    @Step("Enter username: {0}")
    public void enterUsername(String username) {
        var el = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        el.clear();
        el.sendKeys(username);
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        var el = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        el.clear();
        el.sendKeys(password);
    }

    @Step("Click Login button")
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Login with username: {0}")
    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getInvalidCredentialsMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(invalidCredentialsAlert)).getText().trim();
    }

    public int getRequiredErrorCount() {
        List<?> errors = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(fieldRequiredErrors, 0));
        return errors.size();
    }

    public String getFooterText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(footerContainer)).getText().trim();
    }

    public void clickFooterBrandingLink() {
        wait.until(ExpectedConditions.elementToBeClickable(footerBrandingLink)).click();
    }
}
