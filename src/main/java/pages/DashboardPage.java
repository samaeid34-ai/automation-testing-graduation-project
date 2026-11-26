package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;

public class DashboardPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By dashboardHeader = By.cssSelector(".oxd-topbar-header-breadcrumb-module");
    private final By sidebarItems = By.cssSelector(".oxd-main-menu-item-wrapper .oxd-main-menu-item span");
    private final By pimMenuLink = By.cssSelector("a[href*='viewPimModule']");
    private final By adminMenuLink = By.cssSelector("a[href*='viewAdminModule']");
    private final By footerContainer = By.cssSelector(".orangehrm-copyright-wrapper");
    private final By footerBrandingLink = By.cssSelector(".orangehrm-copyright-wrapper a");

    public DashboardPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String getHeaderText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader)).getText().trim();
    }

    public List<String> getSidebarMenuLabels() {
        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(sidebarItems));
        return elements.stream().map(e -> e.getText().trim()).collect(Collectors.toList());
    }

    @Step("Navigate to PIM module")
    public void goToPim() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenuLink)).click();
    }

    @Step("Navigate to Admin module")
    public void goToAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(adminMenuLink)).click();
    }

    @Step("Scroll to page footer")
    public String scrollToFooterAndGetText() {
        WebElement footer = wait.until(ExpectedConditions.presenceOfElementLocated(footerContainer));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", footer);
        return wait.until(ExpectedConditions.visibilityOf(footer)).getText().trim();
    }

    @Step("Click OrangeHRM footer link")
    public void clickFooterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(footerBrandingLink)).click();
    }
}
