package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	//constructor
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	
	//Locators
	
	@FindBy(xpath="//input[@id='input-email']") 
	WebElement Email;
	
	@FindBy(xpath="//input[@id='input-password']") 
	WebElement Password;
	
	@FindBy(xpath="//button[normalize-space()='Login']") 
	WebElement Loginbtn ;
	
	
	//Action methods
	
	public void setEmail(String email) {
		Email.sendKeys(email);
	}
	
	public void setPassword(String pwd) {
		Password.sendKeys(pwd);
		
	}
	public void clickLogin() {
		Loginbtn.click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
