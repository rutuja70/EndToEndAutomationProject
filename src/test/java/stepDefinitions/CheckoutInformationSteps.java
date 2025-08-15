package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import pages.CartPage;
import pages.CheckoutInformationPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;
import base.DriverFactory;
import hooks.Hooks;

import java.io.IOException;

public class CheckoutInformationSteps  {

    WebDriver driver;
    ProductsPage productsPage;
    CartPage cartPage;
    CheckoutInformationPage checkoutPage;
    LoginPage loginPage ;

    // Constructor to initialize driver and page objects
    public CheckoutInformationSteps() {
        this.driver = DriverFactory.getDriver();
        this.productsPage = new ProductsPage(driver);
        this.cartPage = new CartPage(driver);
        this.checkoutPage = new CheckoutInformationPage(driver);
        this.loginPage  = new LoginPage(driver);
    }

    @Given("I have products in the cart")
    public void i_have_products_in_the_cart() throws IOException {
        driver.get(ConfigReader.getData("url"));
        loginPage.enterUsername(ConfigReader.getData("username"));
        loginPage.enterPassword(ConfigReader.getData("password"));
        loginPage.clickLoginBtn();
        // Add a product if cart is empty
        productsPage.addProductToCart(ConfigReader.getData("productName"));
    }

    @Given("I am on the checkout information page")
    public void i_am_on_the_checkout_information_page() {
        productsPage.clickOnCart();
        cartPage.clickCheckout();
        Assert.assertTrue(checkoutPage.isPageDisplayed(), "Checkout Information page is not displayed");
    }

    @When("I enter first name {string}, last name {string}, and postal code {string}")
    public void i_enter_customer_details(String firstName, String lastName, String postalCode) {
        checkoutPage.enterFirstname(firstName);
        checkoutPage.enterLastname(lastName);  // Fixed: was calling enterFirstname twice
        checkoutPage.enterPostalCode(postalCode);
    }

    @When("I proceed to the next step")
    public void i_proceed_to_the_next_step() {
        checkoutPage.clickContinue();
    }

    @Then("I should be on the order overview page")
    public void i_should_be_on_the_order_overview_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two.html"),
                "Not redirected to Order Overview page");
    }

    @When("I click continue without filling in details")
    public void i_click_continue_without_filling_in_details() {
        checkoutPage.clickContinue();
    }

    @Then("I should see an error message {string}")
    public void i_should_see_an_error_message(String expectedError) {
        String actualError = checkoutPage.getErrorMessage();
        Assert.assertEquals(actualError, expectedError, "Error message mismatch!");
    }
}
