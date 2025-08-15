package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import pages.CartPage;
import pages.CheckoutCompletePage;
import pages.CheckoutInformationPage;
import pages.CheckoutOverviewPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ConfigReader;
import base.DriverFactory;
import hooks.Hooks;

import java.io.IOException;
import java.util.List;

public class CheckoutOverviewSteps {

    WebDriver driver;
    ProductsPage productsPage;
    CheckoutInformationPage checkoutInfoPage;
    CheckoutOverviewPage overviewPage;
    CheckoutCompletePage completePage;
    CartPage cartPage;
    LoginPage loginPage ;


    // Constructor to initialize driver and page objects
    public CheckoutOverviewSteps() {
        this.driver = DriverFactory.getDriver();
        this.productsPage = new ProductsPage(driver);
        this.checkoutInfoPage = new CheckoutInformationPage(driver);
        this.overviewPage = new CheckoutOverviewPage(driver);
        this.completePage = new CheckoutCompletePage(driver);
        this.cartPage = new CartPage(driver);
        this.loginPage  = new LoginPage(driver);

    }

    @Given("I am on the order overview page")
    public void i_am_on_the_order_overview_page() throws IOException {
        driver.get(ConfigReader.getData("url"));
        
        loginPage.enterUsername(ConfigReader.getData("username"));
        loginPage.enterPassword(ConfigReader.getData("password"));
        loginPage.clickLoginBtn();
        // Add a product and complete checkout info to reach overview page
        productsPage.addProductToCart(ConfigReader.getData("productName"));
        productsPage.clickOnCart();
        cartPage.clickCheckout();

        checkoutInfoPage.enterFirstname(ConfigReader.getData("firstname"));
        checkoutInfoPage.enterLastname(ConfigReader.getData("lastname"));
        checkoutInfoPage.enterPostalCode(ConfigReader.getData("postalcode"));
        checkoutInfoPage.clickContinue();

        Assert.assertTrue(overviewPage.isPageDisplayed(), "Order Overview page is not displayed");
    }

    @Then("I should see all selected products listed")
    public void i_should_see_all_selected_products_listed() {
        List<String> products = overviewPage.getAllProductNames();
        Assert.assertTrue(products.contains("Sauce Labs Backpack"), "Product not listed in order overview");
    }

    @Then("The total price should be correct")
    public void the_total_price_should_be_correct() {
        double calculatedTotal = overviewPage.calculateTotalFromProducts();
        double displayedTotal = overviewPage.getItemTotal();
        Assert.assertEquals(displayedTotal, calculatedTotal, "Total price mismatch!");
    }

    @When("I click finish")
    public void i_click_finish() {
        overviewPage.clickFinish();
    }

    @Then("I should see the order confirmation page")
    public void i_should_see_the_order_confirmation_page() {
        Assert.assertTrue(completePage.isPageDisplayed(), "Order confirmation page is not displayed");
    }

    @Then("The message {string} should be displayed")
    public void the_message_should_be_displayed(String expectedMessage) {
        String actualMessage = completePage.getCompleteHeader();
        Assert.assertEquals(actualMessage, expectedMessage, "Confirmation message mismatch");
    }
}
