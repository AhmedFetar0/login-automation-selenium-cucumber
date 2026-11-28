package loginautomation.steps;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import loginautomation.pages.LoginPage;

public class LoginSteps {
    private WebDriver driver;
    private LoginPage loginPage;

    @Given("I open the login page")
    public void i_open_the_login_page() {
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @When("I type username {string} into the Username field")
    public void i_type_username_into_the_username_field(String username) {
        
        loginPage.enterUsername(username);
    }

    @When("I type password {string} into the Password field")
    public void i_type_password_into_the_password_field(String password) {
        loginPage.enterPassword(password);
    }

    @When("I push the Submit button")
    public void i_push_the_submit_button() {
        loginPage.clickSubmit();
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
        assertTrue(loginPage.isErrorMessagePresent(), "No error message found on the page");
        loginPage.waitForErrorMessage();
    }

    @Then("the error message should be {string}")
    public void the_error_message_should_be(String expectedErrorMessage) {
        assertEquals(expectedErrorMessage, loginPage.getErrorMessageText(), "Unexpected error message text");
    }

    // Add an @After hook to close the browser after each scenario
    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}

