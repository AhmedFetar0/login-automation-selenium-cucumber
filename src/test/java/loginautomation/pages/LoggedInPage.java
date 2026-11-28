package loginautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page shown after a successful login: URL, page text and the Log out button. */
public class LoggedInPage {
    private static final By PAGE_BODY = By.tagName("body");

    private final WebDriver driver;

    public LoggedInPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageText() {
        return driver.findElement(PAGE_BODY).getText();
    }

    // "Log out" is an <a> link styled as a button, so it's located by its link text.
    public boolean isButtonPresent(String buttonName) {
        return !driver.findElements(By.linkText(buttonName)).isEmpty();
    }

    public boolean isButtonDisplayed(String buttonName) {
        return driver.findElement(By.linkText(buttonName)).isDisplayed();
    }
}
