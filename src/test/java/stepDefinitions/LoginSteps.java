	package stepDefinitions;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import base.DriverFactory;
import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;

public class LoginSteps  {

    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    public LoginSteps() {
        this.driver = DriverFactory.getDriver();
        this.loginPage = new LoginPage(driver);
        this.productsPage = new ProductsPage(driver);
    }

    @Given("I am on the SauceDemo login page")
    public void i_am_on_the_sauce_demo_login_page() throws IOException {
        driver.get(ConfigReader.getData("url"));
    }

    @When("I enter {string} and {string}")
    public void i_enter_and(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I click on the login button")
    public void i_click_on_the_login_button() {
        loginPage.clickLoginBtn();
    }

    @Then("I should be redirected to the products page")
    public void i_should_be_redirected_to_the_products_page() {
        Assert.assertTrue(productsPage.isPageDisplayed(), "Products page is not displayed!");
    }

    @Then("I should see the error message {string}")
    public void i_should_see_the_error_message(String errorMessage) {
        String actualError = loginPage.getErrorMsg();
        Assert.assertEquals(actualError.trim(), errorMessage.trim());
    }
}
