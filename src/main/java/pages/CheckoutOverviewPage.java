package pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage {
	
	WebDriver driver;
	
	@FindBy(css=".title")
	private WebElement pageTitle;
	
	 @FindBy(className = "summary_subtotal_label")
	 private WebElement itemTotal;

	 @FindBy(className = "summary_tax_label")
	 private WebElement taxAmount;

	 @FindBy(className = "summary_total_label")
	 private WebElement totalAmount;
	 
	 @FindBy(css = ".cart_item .inventory_item_name")
	    private List<WebElement> productNames;

	    @FindBy(css = ".cart_item .inventory_item_price")
	    private List<WebElement> productPrices;

	 @FindBy(id = "finish")
	 private WebElement finishButton;
	 
	 public CheckoutOverviewPage(WebDriver driver) {
		 PageFactory.initElements(driver, this);
		 this.driver = driver;
	 }

	 
	 public String getPageTitle() {
			return pageTitle.getText();
		}
	 
	 public double getItemTotal() {
		    return Double.parseDouble(itemTotal.getText().replace("Item total: $", ""));
		}
	 
	 public String getTaxAmount() {
		 return taxAmount.getText();
	 }
	 
	 public String getTotalAmount() {
		 return totalAmount.getText();
	 }
	 
	 public void clickFinish() {
		 finishButton.click();
	 }
	 
	 public boolean isPageDisplayed() {
		return pageTitle.isDisplayed();
	}
	 
	 
	 /** Get all product names listed on the overview page */
	    public List<String> getAllProductNames() {
	        return productNames.stream()
	                .map(WebElement::getText)
	                .collect(Collectors.toList());
	    }

	    /** Get all product prices as doubles */
	    public List<Double> getAllProductPrices() {
	        return productPrices.stream()
	                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
	                .collect(Collectors.toList());
	    }
	    
	    /** Calculate total from all product prices */
	    public double calculateTotalFromProducts() {
	        return getAllProductPrices().stream()
	                .mapToDouble(Double::doubleValue)
	                .sum();
	    }

	    /** Get displayed total price on the page */
	    public double getTotalPrice() {
	        String totalText = totalAmount.getText(); // e.g., "Total: $43.18"
	        return Double.parseDouble(totalText.replace("Total: $", ""));
	    }
}
