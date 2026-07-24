package pageObjects;

import java.time.Duration;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class AccountRegistrationPage extends BasePage {

	// Constructor
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}

	// locators
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement First_Name;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement Last_Name;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement EMail;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement Password;
	
//	@FindBy(xpath="//input[@name='agree']")
//	WebElement Privacy_checkbox;
	@FindBy(name="agree")
	WebElement Privacy_checkbox;
	
	@FindBy(xpath="//button[normalize-space()='Continue']")
	WebElement Continuebtn;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement Confirmation_message;
	
	
	

	// Actions

	public void firstName(String fName) {
		First_Name.sendKeys(fName);
	}
	
	public void lastName(String lName) {
		Last_Name.sendKeys(lName);
	}
	
	public void email(String email) {
		EMail.sendKeys(email);
	}
	public void password(String pwd) {
		Password.sendKeys(pwd);
	}
	//sol 2 not working for firefox
//	public void privacybox() {
//		Actions act = new Actions(driver);
//		act.moveToElement(Privacy_checkbox).click().perform();
//
//		   
//	}
	public void privacybox() {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", Privacy_checkbox);
	}
	
	//sol 2 not working for firefox
//	public void continuebtn() {
//		Actions act = new Actions(driver);
//		act.moveToElement(Continuebtn).click().perform();
//	    
//	}
	
	public void continuebtn() {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", Continuebtn);
	}
	
	
	public String getConfirmationMsg() {
		try {
			return(Confirmation_message.getText());
			
		} catch (Exception e) {
			// TODO: handle exception
			return(e.getMessage());
		}
	}
	}
	
	
	
	
	
	
	
	
	
	

