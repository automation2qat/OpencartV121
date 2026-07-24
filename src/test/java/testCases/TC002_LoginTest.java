package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	
	
	@Test
	public void logintest() {
		
		try {
		logger.info("*****  Login Page Starting  ******");
		
		
		logger.info("*****  Home Page elements clicked   ******");
		HomePage hp =new HomePage(driver);
		hp.clickmyAcccount();
		hp.clickLogin();
		
		logger.info("*****  Login Page details entering   ******");
		LoginPage lp =new LoginPage(driver);
//		System.out.println("Email = " + p.getProperty("email"));
//		System.out.println("Password = " + p.getProperty("password"));
		lp.setEmail(p.getProperty("email"));
		logger.info("*****  email details entered   ******");
		lp.setPassword(p.getProperty("password"));
		logger.info("*****  password details entered  ******");
		
		lp.clickLogin();
		
		
		logger.info("*****  MyAccount Page Started   ******");
		MyAccountPage ap=new MyAccountPage(driver) ;
			boolean acstatus=ap.isMyAccountExists();
			Assert.assertTrue(acstatus);
		
			logger.info("*****  Login Page Finished   ******");
		}
		catch(Exception e) {
			Assert.fail();
		}
		
		
	}
}
