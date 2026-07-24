package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class HomePage extends BasePage {
	
	//Constructor
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	//locators
	
	
	@FindBy(xpath="//span[normalize-space()='My Account']") 
	WebElement My_Account;
	
	@FindBy(xpath="//a[@class='dropdown-item'][normalize-space()='Register']")
	WebElement Register;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement Login;
	
	//action elements

	public void clickmyAcccount() {
		My_Account.click();
	}
	
	public void clickRegister() {
		Register.click();
	}
	public void clickLogin() {
		Login.click();
	}
	
	
	
	
	
}
