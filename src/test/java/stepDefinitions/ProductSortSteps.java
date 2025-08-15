package stepDefinitions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

public class ProductSortSteps  {

    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    // Constructor to initialize driver and page objects
    public ProductSortSteps() {
        this.driver = DriverFactory.getDriver();
        this.loginPage = new LoginPage(driver);
        this.productsPage = new ProductsPage(driver);
    }

    @Given("I am logged in as {string} with password {string}")
    public void i_am_logged_in_as_with_password(String username, String password) throws IOException {
        driver.get(ConfigReader.getData("url"));
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginBtn();
        Assert.assertTrue(productsPage.isPageDisplayed(), "Products page is not displayed after login");
    }

    @When("I sort products by {string}")
    public void i_sort_products_by(String sortOption) {
        productsPage.selectSortOptions(sortOption);
    }

    @Then("Products should be displayed in ascending order of price")
    public void products_should_be_displayed_in_ascending_order_of_price() {
        List<Double> prices = productsPage.getAllProductPrices();
        List<Double> sortedPrices = new ArrayList<>(prices);
        Collections.sort(sortedPrices);
        Assert.assertEquals(prices, sortedPrices, "Prices are not sorted in ascending order!");
    }

    @Then("Products should be displayed in descending order of price")
    public void products_should_be_displayed_in_descending_order_of_price() {
        List<Double> prices = productsPage.getAllProductPrices();
        List<Double> sortedPrices = new ArrayList<>(prices);
        sortedPrices.sort(Collections.reverseOrder());
        Assert.assertEquals(prices, sortedPrices, "Prices are not sorted in descending order!");
    }

    @Then("Products should be displayed in alphabetical order")
    public void products_should_be_displayed_in_alphabetical_order() {
        List<String> names = productsPage.getAllProductNames();
        List<String> sortedNames = new ArrayList<>(names);
        Collections.sort(sortedNames);
        Assert.assertEquals(names, sortedNames, "Products are not sorted alphabetically!");
    }
}
