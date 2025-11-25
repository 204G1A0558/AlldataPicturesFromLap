package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.inkarto.pages.HomePage;

import hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefination {

    WebDriver driver;
    HomePage hmp;

    @Given("the user is on the Inkarto account logo")
    public void the_user_is_on_the_inkarto_account_logo() {
        driver = Hooks.driver;
        if (driver == null) {
            throw new RuntimeException("Driver is not initialized. Check Hooks setup.");
        }
        hmp = new HomePage(driver);
        hmp.clickAccountLogo();
    }

    @When("user scroll upto Register button")
    public void user_scroll_upto_register_button() {
        hmp.scrollToRegBtn();
    }

    @When("click on register")
    public void click_on_register() {
        hmp.clickOnRegBtn();
    }

    @When("user enters valid credentails from {string}")
    public void user_enters_valid_credentails(String source) {
        hmp.enterCredentials();
    }

    @When("click on register button")
    public void click_on_register_button() {
        hmp.clickRegsterBtn();
    }

    @Then("home page should be display")
    public void home_page_should_be_display() {
        // Replace with a reliable element check
        String actualTitle = driver.getTitle();
        System.out.println("Page title after registration: " + actualTitle);
        Assert.assertTrue(actualTitle.contains("Inkarto") || actualTitle.contains("Welcome"), 
            "Expected home page title but got: " + actualTitle);
    }

    @Then("user already Exist")
    public void user_already_exist() {
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.toLowerCase().contains("register"), 
            "Expected to stay on registration page but got: " + actualTitle);
    }

    @Then("user get the error message")
    public void user_get_the_error_message() {
        String errorMsg = hmp.getErrorMessage();
        System.out.println("Error message: " + errorMsg);
        Assert.assertTrue(errorMsg.length() > 0, "Expected error message but found none.");
    }
}
