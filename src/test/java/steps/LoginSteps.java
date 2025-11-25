package steps;

import config.DriverFactory;
import flows.LoginFlow;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private LoginFlow loginFlow;

    @Given("I am on the SauceDemo login page")
    public void i_am_on_the_saucedemo_login_page() throws InterruptedException {
        // El driver ya está inicializado en Hooks
        loginFlow = new LoginFlow();
        loginFlow.openOnly(); // abre y loguea de una
    }

    @When("I try to login with empty fields")
    public void i_try_to_login_with_empty_fields() throws InterruptedException {
        loginFlow.loginEmpty();
    }

    @Then("I should see the error message {string}")
    public void i_should_see_the_error_message(String expectedMessage) {
        String actual = loginFlow.getErrorMessage();
        Assert.assertEquals(actual, expectedMessage,
                "Error message is incorrect!");
    }

    @When("I login with standard user credentials")
    public void i_login_with_standard_user_credentials() throws InterruptedException {
        loginFlow.loginWithValidUser();
    }

    @Then("I should see the products page")
    public void i_should_see_the_products_page() {
        String currentUrl = loginFlow.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"),
                "Expected URL to contain 'inventory' but was: " + currentUrl);
    }
}
