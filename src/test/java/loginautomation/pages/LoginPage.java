package loginautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Login page: locators and actions. Reports what's on the page; no assertions. */
public class LoginPage {
    private static final String URL = "https://practicetestautomation.com/practice-test-login/";

    private static final By USERNAME_FIELD = By.id("username");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By SUBMIT_BUTTON  = By.id("submit");
    private static final By ERROR_MESSAGE  = By.id("error");

    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(URL);
    }

    public void enterUsername(String username) {
        driver.findElement(USERNAME_FIELD).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(PASSWORD_FIELD).sendKeys(password);
    }

    public void clickSubmit() {
        driver.findElement(SUBMIT_BUTTON).click();
    }

    public boolean isErrorMessagePresent() {
        return !driver.findElements(ERROR_MESSAGE).isEmpty();
    }

    public void waitForErrorMessage() {
        // The page reveals the error with JavaScript a moment after Submit, so wait for it.
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .withMessage("Error message exists but never became visible")
            .until(ExpectedConditions.visibilityOfElementLocated(ERROR_MESSAGE));
    }


    public String getErrorMessageText() {
        return driver.findElement(ERROR_MESSAGE).getText();
    }
}
