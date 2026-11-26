package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

import java.time.Duration;

public class BaseTest {
    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();
    protected Logger logger = LogManager.getLogger(this.getClass());

    protected WebDriver getDriver() {
        return driverThread.get();
    }

    protected WebDriverWait getWait() {
        int timeout = ConfigReader.getInt("explicit.wait");
        return new WebDriverWait(getDriver(), Duration.ofSeconds(timeout));
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigReader.get("browser").trim().toLowerCase();
        String baseUrl = ConfigReader.get("base.url").trim();

        WebDriver webDriver;
        switch (browser) {
            case "firefox":
                webDriver = new FirefoxDriver();
                break;
            case "edge":
                webDriver = new EdgeDriver();
                break;
            case "chrome":
            default:
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                webDriver = new ChromeDriver(options);
                break;
        }

        driverThread.set(webDriver);
        logger.info("Navigating to base URL: {}", baseUrl);
        getDriver().get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (getDriver() != null) {
            logger.info("Closing WebDriver instance");
            getDriver().quit();
            driverThread.remove();
        }
    }
}
