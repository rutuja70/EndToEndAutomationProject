package stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import pages.ProductsPage;
import base.DriverFactory;
import hooks.Hooks;
import utils.ConfigReader;

import java.io.IOException;
import java.util.List;

public class AddToCartSteps {

    WebDriver driver;
    ProductsPage productsPage;
    LoginPage loginPage;

    // Constructor to initialize driver and page objects
    public AddToCartSteps() {
        this.driver = DriverFactory.getDriver();
        this.loginPage = new LoginPage(driver);
        this.productsPage = new ProductsPage(driver);
    }

    @Given("I am on the products page")
    public void i_am_on_the_products_page() throws IOException {
        driver.get(ConfigReader.getData("url"));
        loginPage.enterUsername(ConfigReader.getData("username"));
        loginPage.enterPassword(ConfigReader.getData("password"));
        loginPage.clickLoginBtn();
    }

    @When("I add product {string} to the cart")
    public void i_add_product_to_the_cart(String productName) {
        productsPage.addProductToCart(productName);
    }

    @Then("The cart badge should show {string}")
    public void the_cart_badge_should_show(String expectedCount) {
    	
        Assert.assertEquals(productsPage.getCartBadgeCount(), expectedCount, "Cart badge count mismatch!");
        
    }

    @When("I add the following products to the cart")
    public void i_add_the_following_products_to_the_cart(DataTable dataTable) {
        List<String> products = dataTable.asList(String.class);
        for (String product : products) {
            productsPage.addProductToCart(product);
        }
    }

//    @Given("I have added product {string} to the cart")
//    public void i_have_added_product_to_the_cart(String productName) throws IOException {
//        driver.get(ConfigReader.getData("url"));
//        loginPage.enterUsername(ConfigReader.getData("username"));
//        loginPage.enterPassword(ConfigReader.getData("password"));
//        loginPage.clickLoginBtn();
//        productsPage.addProductToCart(productName);
//    }
//
//    @When("I remove product {string} from the cart")
//    public void i_remove_product_from_the_cart(String productName) {
//        productsPage.removeProductFromCart(productName);
//    }
//
//    @Then("The cart badge should not be visible")
//    public void the_cart_badge_should_not_be_visible() {
//        Assert.assertFalse(productsPage.isCartBadgeVisible(), "Cart badge is still visible!");
//    }
}
