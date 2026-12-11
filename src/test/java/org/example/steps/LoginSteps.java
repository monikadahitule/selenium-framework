package org.example.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.utils.ConfigReader;
import org.testng.Assert;

public class LoginSteps {
    private final TestContext context;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("the user is on the login page")
    public void theUserIsOnLoginPage() {
        context.loginPage.open();
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        context.loginPage.login(ConfigReader.get("username"),ConfigReader.get("password"));
    }

    @Then("the products page is shown")
    public void theProductsPageIsShown() {
        Assert.assertEquals(context.driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Then("the error message contains {string}")
    public void theErrorMessageContains(String expectedText) {
        String errorText = context.loginPage.getErrorMessage();
        Assert.assertTrue(errorText.contains(expectedText), "The error message should contain " + expectedText + " but it was:" + errorText);
    }


    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWithUsernameAndPassword(String username, String password) {
        context.loginPage.login(username,password);
    }
}
