package pages;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutInformationPage {
	
	WebDriver driver;
	
	@FindBy(css=".title")
	private WebElement pageTitle;
	
	@FindBy(id="first-name")
	private WebElement firstnameField;
	
	@FindBy(id="last-name")
	private WebElement lastnameField;
	
	@FindBy(id="postal-code")
	private WebElement postalCodeField;	
	
	@FindBy(id="continue")
	private WebElement continueBtn;
	
	 @FindBy(css = "h3[data-test='error']")
	    private WebElement errorMessage;

	
	
	
	public CheckoutInformationPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	public String getPageTitle() {
		return pageTitle.getText();
	}
	
	public void clickContinue() {
		continueBtn.click();
	}
	
	public void enterFirstname(String firstname) {
		firstnameField.sendKeys(firstname);
	}
	
	public void enterLastname(String lastname) {
		lastnameField.sendKeys(lastname);
	}
	
	public void enterPostalCode(String postalcode) {
		postalCodeField.sendKeys(postalcode);
	}

	public boolean isPageDisplayed() {
		return pageTitle.isDisplayed();
	}
	
	 public String getErrorMessage() {
	        return errorMessage.getText();
	    }
}
