	package pages;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ActionUtils;

public class ProductsPage {

	WebDriver driver;
	ActionUtils utils;
	
	// WebElements
	
	@FindBy(css=".title")
	private WebElement pageTitle;
	
	@FindBy(css=".shopping_cart_link")
	private WebElement shoppingCart;
	
	@FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")
	private WebElement sortBtn;

	
	//Constructor
	public ProductsPage(WebDriver driver) {
		PageFactory.initElements(driver , this);
		this.utils = new ActionUtils();
		this.driver = driver;
	}
	
	//Actions
	
	public String getPageTitle() {
		return  pageTitle.getText();
	}
	
	 // Check if page is displayed
    public boolean isPageDisplayed() {
        return pageTitle.isDisplayed();
    }
	
	
	/** Click on a specific product to go to its details page */
	public void clickOnProduct(String ProductName) {
		
		driver.findElement(By.xpath("//div[text()='"+ProductName+"']")).click();
		
	}
	
	
    /** Add a specific product to the cart directly from product list */
	public void addProductToCart(String ProductName) {
		
		driver.findElement(By.xpath("//div[contains(text(),'"+ProductName+"')]/ancestor::div[@class='inventory_item_description']/div[@class='pricebar']/button")).click();
//		//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item_description']/div[@class='pricebar']/button
	}
	
	  /** Get the number displayed on the cart badge */
    public String getCartBadgeCount() {
        return cartBadge.getText();
    }

    
    /** Click on the cart icon to go to the cart page */
    public void clickOnCart() {
    	shoppingCart.click();
    }
    
    
    // select the sort option 
    public void selectSortOptions(String value) {
    	utils.dropDown(sortBtn, value);
    }
    
    public List<String> getAllProductNames() {
        List<WebElement> productElements = driver.findElements(By.cssSelector(".inventory_item_name"));
        List<String> productNames = new ArrayList<>();
        for (WebElement element : productElements) {
            productNames.add(element.getText());
        }
        return productNames;
    }

    public List<Double> getAllProductPrices() {
        List<WebElement> priceElements = driver.findElements(By.cssSelector(".inventory_item_price"));
        List<Double> prices = new ArrayList<>();
        for (WebElement element : priceElements) {
            String priceText = element.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }


    
    /** Remove a specific product from the cart directly from product list */
    public void removeProductFromCart(String productName) {
		driver.findElement(By.xpath("//div[text()='"+productName+"']/ancestor::div[@class='inventory_item_description']/div[@class='pricebar']/button")).click();
    }

    /** Check if the cart badge is visible */
    public boolean isCartBadgeVisible() {
        return cartBadge.isDisplayed();
    }

    

}
