package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	
	@FindBy(id="user-name")
	private WebElement usernameField;
	
	@FindBy(id="password")
	private WebElement passwordField;

	@FindBy(id="login-button")
	private WebElement loginBtn;
	
	@FindBy(xpath="//*[@id=\"login_button_container\"]/div/form/div[3]/h3")
	private WebElement errormsg;
	
	
	public LoginPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
//		this.driver = driver;
	}
	
	
	
	public void enterUsername(String username) {
		usernameField.sendKeys(username);
	}
	
	public void enterPassword(String password) {
		passwordField.sendKeys(password);
	}
	

	public void clickLoginBtn() {
		loginBtn.click();
	}
	
	public String getErrorMsg() {
		return errormsg.getText();
	}
	
	
}
