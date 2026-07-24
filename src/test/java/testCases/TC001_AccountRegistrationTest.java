package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;
import pageObjects.BasePage;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test
	public void verify_account_registration() {
		try {
			logger.info("#####  Account Registration Started  ####");
			HomePage hp = new HomePage(driver);

			logger.info("My Account link is clicked");
			hp.clickmyAcccount();
			logger.info("Register link is clicked");
			hp.clickRegister();

			AccountRegistrationPage accRegPage = new AccountRegistrationPage(driver);

			logger.info("Form details are filling");
			accRegPage.firstName(randomString().toUpperCase());
			accRegPage.lastName(randomString().toUpperCase());
			accRegPage.email(randomAlphaNumeric() + "@gmail.com");
			accRegPage.password(randomAlphaNumeric() + "@");
			
			logger.info("Form details are completed");
			
			accRegPage.privacybox();
			logger.info("privacy box clicked");
			accRegPage.continuebtn();
			String msg = accRegPage.getConfirmationMsg();

			logger.info("validating confirmation message");
			if (msg.equals("Your Account Has Been Created!")) {
				Assert.assertTrue(true);
			} else {
				logger.error("test case failed....");
				logger.debug("Debug logs....");
				Assert.assertTrue(false);
			}
		}

		// Assert.assertEquals(msg, "Your Account Has Been Created!");
		catch (Exception e) {
			Assert.fail();
		}
		logger.info("#####  Account Registration Finished  ####");
	}

}
