package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class MyAccountPage extends BasePage {

	
	
	//Constructor
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	//Locators

	@FindBy(xpath="//h1[normalize-space()='My Account']") 
	WebElement MyAccount;
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement Logout;
	
	//Action methods
	
	public boolean isMyAccountExists() {
		
		try {
			return(MyAccount.isDisplayed());		}
		catch(Exception e) {
			return false;
		}
	}
	
	public void clickLogout() {
		Logout.click();
	}
}
