package loginautomation.steps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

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
    public void the_page_url_should_contain(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("the page should contain the text {string} or {string}")
    public void the_page_should_contain_the_text_or(String string, String string2) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("the {string} button should be displayed")
    public void the_button_should_be_displayed(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("an error message should be displayed")
    public void an_error_message_should_be_displayed() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("the error message should be {string}")
    public void the_error_message_should_be(String string) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

}
