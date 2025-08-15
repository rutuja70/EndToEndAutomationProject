package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutCompletePage {

    WebDriver driver;

    @FindBy(css=".title")
    private WebElement pageTitle;

    @FindBy(className = "complete-header")
    private WebElement completeHeader;

    @FindBy(className = "complete-text")
    private WebElement completeText;

    @FindBy(id = "back-to-products")
    private WebElement backHomeButton;

    // Constructor
    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions

    /** Get the page title text */
    public String getPageTitle() {
        return pageTitle.getText();
    }

    /** Get the complete header text (e.g., "THANK YOU FOR YOUR ORDER") */
    public String getCompleteHeader() {
        return completeHeader.getText();
    }

    /** Get the complete message text (e.g., "Your order has been dispatched") */
    public String getCompleteMessage() {
        return completeText.getText();
    }

    /** Click Back Home button to return to products page */
    public void clickBackHome() {
        backHomeButton.click();
    }

    /** Verify if checkout complete page is displayed */
    public boolean isPageDisplayed() {
        return completeHeader.isDisplayed() && completeText.isDisplayed();
    }

    /** Verify if the confirmation message matches expected */
    public boolean isConfirmationMessageDisplayed(String expectedMessage) {
        return getCompleteHeader().equalsIgnoreCase(expectedMessage);
    }
}
