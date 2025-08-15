package utils;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;



public class ActionUtils {

	public void dropDown( WebElement ele, String value) {
		
		Select select = new Select(ele);
		select.selectByValue(value);
		
	}
	
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();;
			
	}
	
	public void dismissAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
		
	}
	
	
	
	
}
