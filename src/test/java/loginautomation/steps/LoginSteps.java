package loginautomation.steps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.After;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import org.openqa.selenium.WebElement;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginSteps {
    private WebDriver driver;

    @Given("I open the login page")
    public void i_open_the_login_page() {
        driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @When("I type username {string} into the Username field")
    public void i_type_username_into_the_username_field(String username) {
        driver.findElement(By.id("username")).sendKeys(username);
    }

    @When("I type password {string} into the Password field")
    public void i_type_password_into_the_password_field(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("I push the Submit button")
    public void i_push_the_submit_button() {
        driver.findElement(By.id("submit")).click();
    }

    @Then("the page URL should contain {string}")
    public void the_page_url_should_contain(String expectedUrlPart) {
        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains(expectedUrlPart), "Expected URL to contain: " + expectedUrlPart + " but was: " + currentUrl);
    }

    @Then("the page should contain the text {string} or {string}")
    public void the_page_should_contain_the_text_or(String firstOption, String secondOption) {
        String pageText = driver.findElement(By.tagName("body")).getText();
        assertTrue(pageText.contains(firstOption) || pageText.contains(secondOption), "Expected '" + firstOption + "' or '" + secondOption + "' but page said: " + pageText);
    }

    @Then("the {string} button should be displayed")
    public void the_button_should_be_displayed(String buttonName) {
        // findElements returns an empty list instead of throwing, so we can report
        // "missing from the page" and "present but hidden" as separate failures.
        List<WebElement> buttons = driver.findElements(By.linkText(buttonName));

        assertFalse(buttons.isEmpty(), "No '" + buttonName + "' button found on the page");
        assertTrue(buttons.get(0).isDisplayed(), "'" + buttonName + "' button exists but is not visible");
    }

    @Then("an error message should be displayed")
    public void an_error_message_should_be_displayed() {
        // #error is always in the HTML and only becomes visible after a failed login.
        // The "not found" check still catches the element if it was renamed or removed.
        List<WebElement> errorMessages = driver.findElements(By.id("error"));

        assertFalse(errorMessages.isEmpty(), "No error message found on the page");
         
        // The page reveals the error with JavaScript a moment after Submit, so wait for it
        new WebDriverWait(driver, Duration.ofSeconds(10)).withMessage("Error message exists but never became visible").until(ExpectedConditions.visibilityOf(errorMessages.get(0)));
    }

    @Then("the error message should be {string}")
    public void the_error_message_should_be(String expectedErrorMessage) {
        String actualErrorMessage = driver.findElement(By.id("error")).getText();
        assertEquals(expectedErrorMessage, actualErrorMessage, "Expected error message to be: '" + expectedErrorMessage + "' but was: '" + actualErrorMessage + "'");
    }

    // Add an @After hook to close the browser after each scenario
    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}

