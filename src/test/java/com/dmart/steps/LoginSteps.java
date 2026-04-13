package com.dmart.steps;

import com.dmart.base.DriverFactory;
import com.dmart.base.TestContext;
import com.dmart.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

    @Given("user opens the DMart login page")
    public void userOpensTheDMartLoginPage() {
        loginPage.open(TestContext.get("base.url"));
    }

    @When("user enters username and password")
    public void userEntersUsernameAndPassword() {
        loginPage.enterUsername(TestContext.get("valid.username"));
        loginPage.enterPassword(TestContext.get("valid.password"));
    }

    @And("user clicks the login button")
    public void userClicksTheLoginButton() {
        loginPage.clickLogin();
    }

    @Then("user should see login result page or account area")
    public void userShouldSeeLoginResultPageOrAccountArea() {
        Assertions.assertTrue(
                loginPage.isPostLoginPageLikelyVisible(),
                "Expected navigation to a post-login page."
        );
    }
}
