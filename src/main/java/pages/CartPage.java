package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	WebDriver driver;
	
	@FindBy(css=".title")
	private WebElement pageTitle;
	
	@FindBy(id="checkout")
	private WebElement checkoutBtn;
	
	
	public CartPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	public String getPageTitle() {
		return pageTitle.getText();
	}
	
	public void clickCheckout() {
		checkoutBtn.click();
	}
	
	
}
